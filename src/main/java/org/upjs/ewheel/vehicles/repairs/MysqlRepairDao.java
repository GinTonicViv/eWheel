package org.upjs.ewheel.vehicles.repairs;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.transaction.support.TransactionTemplate;
import org.upjs.ewheel.UuidUtil;
import org.upjs.ewheel.vehicles.OilChangeSchedule;
import org.upjs.ewheel.vehicles.Vehicle;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

public class MysqlRepairDao implements RepairDao {

    private final JdbcTemplate jdbc;

    public MysqlRepairDao(JdbcTemplate jdbc) {
        this.jdbc =  jdbc;
    }
    @Override
    public Repair create(Repair repair) {
        return save(repair, false);
    }

    @Override
    public Repair update(Repair repair) {
        return save(repair, true);
    }

    private Repair save(Repair repair, boolean update) {
        var transaction = new TransactionTemplate(new DataSourceTransactionManager(jdbc.getDataSource()));
        return transaction.execute(status -> {
            byte[] vehicleId = UuidUtil.toBytes(repair.vehicle_uuid());
            BigDecimal kilometers = jdbc.queryForObject(
                    "SELECT kilometers FROM Vehicle WHERE uuid = ? FOR UPDATE", BigDecimal.class, vehicleId);
            RepairData previous = latestOilChange(vehicleId);
            byte[] repairId = UuidUtil.toBytes(repair.uuid());
            String title = repair.title().name().toLowerCase(Locale.ROOT);
            int rows;
            if (update) {
                rows = jdbc.update("""
                        UPDATE Vehicle_Service
                        SET title = ?, title_optional = ?, info = ?, date = ?
                        WHERE uuid = ? AND vehicle_id = ?
                        """, title, repair.title_optional(), repair.repair_info(), repair.repair_date(),
                        repairId, vehicleId);
            } else {
                rows = jdbc.update("""
                        INSERT INTO Vehicle_Service (uuid, vehicle_id, title, title_optional, info, date)
                        VALUES (?, ?, ?, ?, ?, ?)
                        """, repairId, vehicleId, title, repair.title_optional(),
                        repair.repair_info(), repair.repair_date());
            }
            if (rows != 1) {
                return null;
            }

            RepairData latest = latestOilChange(vehicleId);
            UUID previousId = previous == null ? null : previous.uuid();
            UUID latestId = latest == null ? null : latest.uuid();
            boolean newOilChangeOnLatestDate = !update && repair.title() == Title.OIL_CHANGE
                    && latest != null && repair.repair_date().equals(latest.repair_date());
            if (!Objects.equals(previousId, latestId) || newOilChangeOnLatestDate) {
                var schedule = latest == null ? new OilChangeSchedule(null, null)
                        : OilChangeSchedule.fromService(latest.repair_date(), kilometers);
                jdbc.update("""
                        UPDATE Vehicle SET next_oil_change_date = ?, next_oil_change_kilometers = ?
                        WHERE uuid = ?
                        """, schedule.dueDate(), schedule.dueOdometer(), vehicleId);
            } else if (latest != null && !latest.repair_date().equals(previous.repair_date())) {
                jdbc.update("UPDATE Vehicle SET next_oil_change_date = ? WHERE uuid = ?",
                        latest.repair_date().plusYears(2), vehicleId);
            }
            return repair;
        });
    }

    private RepairData latestOilChange(byte[] vehicleId) {
        var results = jdbc.query("""
                SELECT uuid, title, title_optional, info, date
                FROM Vehicle_Service
                WHERE vehicle_id = ? AND title = 'oil_change'
                ORDER BY date DESC, uuid LIMIT 1
                """, new RepairDataRowMapper(), vehicleId);
        return results.isEmpty() ? null : results.get(0);
    }

    @Override
    public Repair findById(UUID id) {
        return null;
    }

    @Override
    public List<Repair> findByDate(LocalDate localDate) {
        return List.of();
    }

    @Override
    public List<Repair> findByVehicle(Vehicle vehicle) {
        return List.of();
    }

    @Override
    public List<Repair> findByTitle(Title title) {
        return List.of();
    }

    @Override
    public List<Repair> searchRepair(String query) {
        return List.of();
    }

    @Override
    public List<Repair> findAll() {
        return List.of();
    }

    @Override
    public List<RepairData> findAllById(UUID vehicleId) {
        String sql = """
                SELECT uuid, title, title_optional, info, date
                FROM Vehicle_Service
                WHERE vehicle_id = ?
                ORDER BY date DESC, uuid
                """;
        return jdbc.query(sql, new RepairDataRowMapper(), UuidUtil.toBytes(vehicleId));
    }

    @Override
    public void deactivate(UUID id) {

    }

    @Override
    public Repair reactivate(UUID id) {
        return null;
    }
}
