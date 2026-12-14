package org.upjs.ewheel.vehicles.repairs;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.transaction.support.TransactionTemplate;
import org.upjs.ewheel.UuidUtil;
import org.upjs.ewheel.vehicles.OilChangeSchedule;

import java.math.BigDecimal;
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
        return save(repair);
    }

    @Override
    public int update(Repair repair) {
        String query = """
                UPDATE vehicle_service
                SET title = ?, title_optional = ?, info = ?, date = ?
                WHERE uuid = ? AND vehicle_id = ?
                """;

        return jdbc.update(query,
                repair.title().name().toLowerCase(Locale.ROOT),
                repair.title_optional(),
                repair.repair_info(),
                repair.repair_date(),
                UuidUtil.toBytes(repair.uuid()),
                UuidUtil.toBytes(repair.vehicle_uuid()));
    }

    // save zmeni zaznam vo vehicle iba vtedy ak pridame repair pre oil_change alebo STK
    private Repair save(Repair repair) {
        Title repair_title = repair.title();

        if (repair_title != Title.OIL_CHANGE && repair_title != Title.TECHNICAL_INSPECTION_STK) {
            return insertRepair(repair) == 1 ? repair : null;
        }

        var transaction = new TransactionTemplate(new DataSourceTransactionManager(
                jdbc.getDataSource()
        ));

        return transaction.execute( status -> {
            byte[] vehicle_id = UuidUtil.toBytes(repair.vehicle_uuid());
            BigDecimal current_vehicle_odometer = jdbc.queryForObject(
                    "SELECT kilometers FROM vehicle WHERE uuid = ? FOR UPDATE",
                    BigDecimal.class, vehicle_id);

            //ak sa insert nepodaril rollbackneme celu transakciu
            if (insertRepair(repair) != 1) {
                status.setRollbackOnly();
                return null;
            }

            switch (repair_title) {
                case OIL_CHANGE -> {
                    var schedule = OilChangeSchedule.fromService(repair.repair_date(), current_vehicle_odometer);
                    jdbc.update("""
                                    UPDATE vehicle
                                    SET next_oil_change_date = ?, next_oil_change_kilometers = ?
                                    WHERE uuid = ?
                                    """, schedule.dueDate(), schedule.dueOdometer(), vehicle_id);
                }

                case TECHNICAL_INSPECTION_STK -> {
                    jdbc.update("""
                                    UPDATE vehicle
                                    SET last_stk = ?
                                    WHERE uuid = ?
                                    """, repair.repair_date(), vehicle_id);
                }
            }

            return repair;
        });
    }

    private int insertRepair(Repair repair) {
        String query = "INSERT INTO vehicle_service VALUES (?,?,?,?,?,?)";
        return jdbc.update(query,
                UuidUtil.toBytes(repair.uuid()),
                UuidUtil.toBytes(repair.vehicle_uuid()),
                repair.title().name().toLowerCase(Locale.ROOT),
                repair.title_optional(),
                repair.repair_info(),
                repair.repair_date());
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

}
