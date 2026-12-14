package org.upjs.ewheel.dao;

import org.junit.jupiter.api.DisplayNameGeneration;
import org.junit.jupiter.api.Test;
import org.upjs.ewheel.testing.Description;
import org.upjs.ewheel.vehicles.MysqlVehiclesDao;
import org.upjs.ewheel.vehicles.VehiclesDao;
import org.upjs.ewheel.vehicles.repairs.MysqlRepairDao;
import org.upjs.ewheel.vehicles.repairs.Repair;
import org.upjs.ewheel.vehicles.repairs.RepairDao;
import org.upjs.ewheel.vehicles.repairs.RepairData;
import org.upjs.ewheel.vehicles.repairs.Title;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayNameGeneration(Description.Generator.class)
class MysqlRepairDaoIT {

    @Test
    @Description("reads a repair with its custom title for the requested vehicle")
    void readsCustomRepairTitle() {
        // arrange
        RepairDao dao = new MysqlRepairDao(TestFactory.INSTANCE.getJdbcOperations());
        UUID vehicleId = UUID.fromString("00000000-0000-0000-0000-000000000104");
        UUID repairId = UUID.fromString("00000000-0000-0000-0000-000000000511");
        var expected = new RepairData(repairId, Title.OTHER, "Výmena pneumatík", "Sezónne prezutie.",
                LocalDate.of(2025, 5, 2));

        // act
        var repairs = dao.findAllById(vehicleId);

        // assert
        assertEquals(2, repairs.size());
        assertEquals(expected, repairs.get(0));
    }

    @Test
    @Description("creates an oil change and updates both vehicle oil change deadlines")
    void createsOilChange() {
        // arrange
        var jdbc = TestFactory.INSTANCE.getJdbcOperations();
        RepairDao repairs = new MysqlRepairDao(jdbc);
        VehiclesDao vehicles = new MysqlVehiclesDao(jdbc);
        UUID vehicleId = UUID.fromString("00000000-0000-0000-0000-000000000102");
        UUID repairId = UUID.randomUUID();
        LocalDate date = LocalDate.of(2026, 2, 1);
        var repair = new Repair(repairId, vehicleId, Title.OIL_CHANGE, null, "Olej a filter", date);

        // act
        var vehicle = DaoTestSupport.inRolledBackTransaction(jdbc, () -> {
            repairs.create(repair);
            return vehicles.findById(vehicleId);
        });

        // assert
        assertEquals(LocalDate.of(2028, 2, 1), vehicle.nextOilChangeDate());
        assertEquals(new BigDecimal("60000.0"), vehicle.nextOilChangeKilometers());
        assertEquals(LocalDate.of(2024, 2, 29), vehicle.lastStk());
    }

    @Test
    @Description("creates an inspection and updates the vehicle inspection date")
    void createsInspection() {
        // arrange
        var jdbc = TestFactory.INSTANCE.getJdbcOperations();
        RepairDao repairs = new MysqlRepairDao(jdbc);
        VehiclesDao vehicles = new MysqlVehiclesDao(jdbc);
        UUID vehicleId = UUID.fromString("00000000-0000-0000-0000-000000000105");
        LocalDate date = LocalDate.of(2026, 2, 1);
        var repair = new Repair(UUID.randomUUID(), vehicleId, Title.TECHNICAL_INSPECTION_STK,
                null, "Kontrola bez závad", date);

        // act
        var inspectionDates = DaoTestSupport.inRolledBackTransaction(jdbc, () -> {
            repairs.create(repair);
            return List.of(vehicles.findById(vehicleId).lastStk(), repairs.findAllById(vehicleId).get(0).repair_date());
        });

        // assert
        assertEquals(List.of(date, date), inspectionDates);
    }
}
