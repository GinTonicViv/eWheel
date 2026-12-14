package org.upjs.ewheel.dao;

import org.junit.jupiter.api.DisplayNameGeneration;
import org.junit.jupiter.api.Test;
import org.upjs.ewheel.testing.Description;
import org.upjs.ewheel.users.MysqlUsersDao;
import org.upjs.ewheel.users.Role;
import org.upjs.ewheel.users.UserData;
import org.upjs.ewheel.users.UsersDao;
import org.upjs.ewheel.users.driving_licence_rights.LicenceCategory;
import org.upjs.ewheel.vehicles.Sorting;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayNameGeneration(Description.Generator.class)
class MysqlUsersDaoIT {

    @Test
    @Description("finds the employee with the matching licence and name")
    void filtersUsersByLicenceAndName() {
        // arrange
        UsersDao dao = new MysqlUsersDao(TestFactory.INSTANCE.getJdbcOperations());
        UUID expectedId = UUID.fromString("00000000-0000-0000-0000-000000000202");

        // act
        var users = dao.findAll(10, 0, Role.EMPLOYEE, LicenceCategory.B, Sorting.ASC, "Jana");
        int count = dao.countAll(Role.EMPLOYEE, LicenceCategory.B, Sorting.ASC, "Jana");

        // assert
        assertEquals(1, count);
        assertEquals(List.of(expectedId), users.stream().map(UserData::uuid).toList());
        assertEquals(LocalDate.of(1990, 5, 21), users.get(0).birthdate());
        assertEquals(3, users.get(0).drivingLicenseRights().size());
    }

    @Test
    @Description("deactivates an existing user and preserves their email")
    void deactivatesUser() {
        // arrange
        var jdbc = TestFactory.INSTANCE.getJdbcOperations();
        UsersDao dao = new MysqlUsersDao(jdbc);
        String email = "nolicense@example.test";
        var original = dao.findByEmail(email);

        // act
        var updated = DaoTestSupport.inRolledBackTransaction(jdbc, () -> {
            dao.deactivate(original.uuid());
            return dao.findById(original.uuid());
        });

        // assert
        assertTrue(original.is_active());
        assertNotNull(updated);
        assertFalse(updated.is_active());
        assertEquals(email, updated.email());
    }
}
