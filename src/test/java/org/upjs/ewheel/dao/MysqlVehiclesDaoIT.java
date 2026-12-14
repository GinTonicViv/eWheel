package org.upjs.ewheel.dao;

import org.junit.jupiter.api.DisplayNameGeneration;
import org.junit.jupiter.api.Test;
import org.upjs.ewheel.testing.Description;
import org.upjs.ewheel.vehicles.MysqlVehiclesDao;
import org.upjs.ewheel.vehicles.Vehicle;
import org.upjs.ewheel.vehicles.VehicleCategory;
import org.upjs.ewheel.vehicles.VehiclesDao;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

@DisplayNameGeneration(Description.Generator.class)
class MysqlVehiclesDaoIT {

    @Test
    @Description("reads the latest oil change and preserves missing service history")
    void readsLatestOilChange() {
        // arrange
        VehiclesDao dao = new MysqlVehiclesDao(TestFactory.INSTANCE.getJdbcOperations());

        // act
        var serviced = dao.searchVehicle("BA101AA");
        var unserviced = dao.searchVehicle("NR105EE");

        // assert
        assertEquals(1, serviced.size());
        assertEquals(LocalDate.of(2025, 3, 1), serviced.get(0).lastOilChange());
        assertEquals(1, unserviced.size());
        assertNull(unserviced.get(0).lastOilChange());
    }

    @Test
    @Description("creates a vehicle with its next oil change date and odometer")
    void createsVehicleWithOilChangeSchedule() {
        // arrange
        var jdbc = TestFactory.INSTANCE.getJdbcOperations();
        VehiclesDao dao = new MysqlVehiclesDao(jdbc);
        LocalDate serviceDate = LocalDate.of(2024, 2, 29);
        var vehicle = new Vehicle(UUID.randomUUID(), "Test vehicle", "TE999ST", VehicleCategory.OSO,
                true, new BigDecimal("8000.0"), serviceDate, null, null);

        // act
        var stored = DaoTestSupport.inRolledBackTransaction(jdbc, () -> {
            dao.create(vehicle, serviceDate);
            return dao.findById(vehicle.uuid());
        });

        // assert
        assertEquals(vehicle.licencePlate(), stored.licencePlate());
        assertEquals(LocalDate.of(2026, 2, 28), stored.nextOilChangeDate());
        assertEquals(new BigDecimal("23000.0"), stored.nextOilChangeKilometers());
    }
}
