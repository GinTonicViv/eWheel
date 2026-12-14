package org.upjs.ewheel.dao;

import org.junit.jupiter.api.DisplayNameGeneration;
import org.junit.jupiter.api.Test;
import org.upjs.ewheel.testing.Description;
import org.upjs.ewheel.users.driving_licence_rights.DrivingLicenceRightsDao;
import org.upjs.ewheel.users.driving_licence_rights.DrivingLicenseRights;
import org.upjs.ewheel.users.driving_licence_rights.LicenceCategory;
import org.upjs.ewheel.users.driving_licence_rights.MysqlDrivingLicenceRightsDao;

import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayNameGeneration(Description.Generator.class)
class MysqlDrivingLicenceRightsDaoIT {

    @Test
    @Description("lists only the licence categories belonging to the requested user")
    void listsRightsByUser() {
        // arrange
        DrivingLicenceRightsDao dao = new MysqlDrivingLicenceRightsDao(TestFactory.INSTANCE.getJdbcOperations());
        UUID userId = UUID.fromString("00000000-0000-0000-0000-000000000203");

        // act
        var categories = dao.findUsersRights(userId).stream()
                .map(DrivingLicenseRights::licenceCategory).collect(Collectors.toSet());

        // assert
        assertEquals(Set.of(LicenceCategory.C1, LicenceCategory.C1E, LicenceCategory.C, LicenceCategory.CE),
                categories);
    }

    @Test
    @Description("creates a licence right for a user with no licence records")
    void createsRight() {
        // arrange
        var jdbc = TestFactory.INSTANCE.getJdbcOperations();
        DrivingLicenceRightsDao dao = new MysqlDrivingLicenceRightsDao(jdbc);
        UUID userId = UUID.fromString("00000000-0000-0000-0000-000000000205");
        var right = new DrivingLicenseRights(UUID.randomUUID(), LicenceCategory.B, userId);

        // act
        var rights = DaoTestSupport.inRolledBackTransaction(jdbc, () -> {
            dao.create(right);
            return dao.findUsersRights(userId);
        });

        // assert
        assertEquals(1, rights.size());
        var stored = rights.get(0);
        assertNotNull(stored.uuid());
        assertEquals(LicenceCategory.B, stored.licenceCategory());
        assertEquals(userId, stored.user_id());
    }

    @Test
    @Description("removes one user's licence rights and preserves another user's rights")
    void removesOnlyRequestedUsersRights() {
        // arrange
        var jdbc = TestFactory.INSTANCE.getJdbcOperations();
        DrivingLicenceRightsDao dao = new MysqlDrivingLicenceRightsDao(jdbc);
        UUID userId = UUID.fromString("00000000-0000-0000-0000-000000000202");
        UUID otherUserId = UUID.fromString("00000000-0000-0000-0000-000000000203");

        // act
        var remaining = DaoTestSupport.inRolledBackTransaction(jdbc, () -> {
            dao.removeForUser(userId);
            return List.of(dao.findUsersRights(userId), dao.findUsersRights(otherUserId));
        });

        // assert
        assertTrue(remaining.get(0).isEmpty());
        assertEquals(4, remaining.get(1).size());
    }
}
