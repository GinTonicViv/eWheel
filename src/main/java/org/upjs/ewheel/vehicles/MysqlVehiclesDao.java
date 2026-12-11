package org.upjs.ewheel.vehicles;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.transaction.support.TransactionTemplate;
import org.upjs.ewheel.UuidUtil;
import org.upjs.ewheel.vehicles.contracts.ContractType;
import org.upjs.ewheel.vehicles.repairs.MysqlRepairDao;
import org.upjs.ewheel.vehicles.repairs.Repair;
import org.upjs.ewheel.vehicles.repairs.Title;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class MysqlVehiclesDao implements VehiclesDao {

    private static final String SELECT_VEHICLE_DATA = """
            SELECT v.*,
                   (SELECT COUNT(*) FROM Business_Trip AS bt WHERE bt.vehicle_id = v.uuid) AS trips_count,
                   (SELECT MAX(vs.date) FROM Vehicle_Service AS vs
                    WHERE vs.vehicle_id = v.uuid AND vs.title = 'oil_change') AS last_oil_change
            FROM Vehicle AS v
            """;

    private final JdbcTemplate jdbc;

    public MysqlVehiclesDao(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public Vehicle create(Vehicle vehicle) {
        String sql = """
                INSERT INTO Vehicle (uuid, name, licence_plate, category, is_active, kilometers,
                                     last_stk, next_oil_change_kilometers, next_oil_change_date, in_terrain)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, FALSE)
                """;
        int rows = jdbc.update(sql, UuidUtil.toBytes(vehicle.uuid()), vehicle.name(), vehicle.licencePlate(),
                vehicle.category().name(), vehicle.active(), vehicle.kilometers(), vehicle.lastStk(),
                vehicle.nextOilChangeKilometers(), vehicle.nextOilChangeDate());
        return rows == 1 ? vehicle : null;
    }

    @Override
    public Vehicle create(Vehicle vehicle, LocalDate lastOilChange) {
        // ak last oil change je prazdne
        if (lastOilChange == null) {
            return create(vehicle);
        }

        // ak bol field s last oil change vyplnene
        // transakcia: dao vypocita novy due date a kilometre a vlozi do db s tymito vyratanymi hodnotami
        // ak sa transakciua nepodari ulozit (prejde limit na celkove kilometre decimal (7,1) alebo nejaky iny error nastane
        // meaning nepodarilo sa ulozit do tabulky repairs)
        // basically transaction in nutshell ked neprejde cela tak failne cela
        var transaction = new TransactionTemplate(new DataSourceTransactionManager(jdbc.getDataSource()));

        return transaction.execute(status -> {
            var schedule = OilChangeSchedule.fromService(lastOilChange, vehicle.kilometers());

            Vehicle saved = create(new Vehicle(vehicle.uuid(), vehicle.name(), vehicle.licencePlate(),
                    vehicle.category(), vehicle.active(), vehicle.kilometers(), vehicle.lastStk(),
                    schedule.dueOdometer(), schedule.dueDate()));

            // a taktiez vlozi entry do repair tabulky s vyemnou oleja s enternutym datumom
            if (saved == null || new MysqlRepairDao(jdbc).create(new Repair(
                    UUID.randomUUID(), vehicle.uuid(), Title.OIL_CHANGE, null,
                    "Posledná výmena oleja pri evidencii vozidla.", lastOilChange)) == null) {
                status.setRollbackOnly();
                return null;
            }
            return saved;
        });
    }

    @Override
    public Vehicle update(Vehicle vehicle) {
        String sql = """
                UPDATE Vehicle
                SET name = ?, licence_plate = ?, category = ?, kilometers = ?
                WHERE uuid = ? AND is_active = TRUE
                """;
        int rows = jdbc.update(sql, vehicle.name(), vehicle.licencePlate(), vehicle.category().name(),
                vehicle.kilometers(), UuidUtil.toBytes(vehicle.uuid()));
        return rows == 1 ? vehicle : null;
    }

    @Override
    public Vehicle findById(UUID id) {
        var vehicles = jdbc.query("SELECT * FROM Vehicle WHERE uuid = ?",
                new VehicleRowMapper(), UuidUtil.toBytes(id));
        return vehicles.isEmpty() ? null : vehicles.get(0);
    }

    @Override
    public VehicleData findByLicencePlate(String licencePlate) {
        return null;
    }

    @Override
    public List<VehicleData> findByName(String name) {
        return List.of();
    }

    @Override
    public List<VehicleData> findByCategory(VehicleCategory vehicleCategory) {
        String sql = SELECT_VEHICLE_DATA + "WHERE v.category = ?";
        List<VehicleData> vehicles = jdbc.query(sql, new VehicleDataRowMapper(), vehicleCategory.name());
        return new ArrayList<>(vehicles);
    }

    @Override
    public List<VehicleData> searchVehicle(String query) {
        String sql = SELECT_VEHICLE_DATA
                + "LEFT JOIN Vehicle_Contract AS vc ON vc.Vehicle_id = v.uuid "
                + "WHERE v.name LIKE ? OR v.licence_plate LIKE ?";
        query = "%" + query + "%";
        List<VehicleData> vehicleData = jdbc.query(sql, new VehicleDataRowMapper(), query, query);
        return new ArrayList<>(vehicleData);
    }

    @Override
    public List<VehicleData> findAll(Integer limit, Integer offset, VehicleCategory vehicleCategory, ContractType contractType, Sorting sort, String query) {
        StringBuilder sql = new StringBuilder(SELECT_VEHICLE_DATA)
                .append("LEFT JOIN Vehicle_Contract AS vc ON vc.Vehicle_id = v.uuid WHERE 1=1");
        List<Object> args = new ArrayList<>();

        if (vehicleCategory != null) {
            args.add(vehicleCategory.name());
            sql.append(" AND v.category = ? ");
        }

        if (contractType != null) {
            args.add(contractType.name());
            sql.append(" AND vc.contract_type = ? ");
        }

        if (query != null && !query.isEmpty()) {
            query = "%" + query + "%";
            args.add(query);
            args.add(query);
            sql.append(" AND (v.name LIKE ? OR v.licence_plate LIKE ?) ");
        }

        if (sort != null) {
            if (sort.equals(Sorting.DESC)) {
                sql.append(" ORDER BY v.name DESC");
            } else {
                sql.append(" ORDER BY v.name ASC");
            }
        }

        if (limit != null) {
            args.add(limit);
            sql.append(" LIMIT ? ");
        }
        if (offset != null) {
            args.add(offset);
            sql.append(" OFFSET ?");
        }

        List<VehicleData> vehicles = jdbc.query(sql.toString(), new VehicleDataRowMapper(), args.toArray());
        if (vehicles.isEmpty()) {
            return List.of();
        }
        return new ArrayList<>(vehicles);
    }

    @Override
    public void deactivate(UUID id) {
        jdbc.update("UPDATE Vehicle SET is_active = FALSE WHERE uuid = ? AND is_active = TRUE", UuidUtil.toBytes(id));
    }

    @Override
    public Vehicle reactivate(UUID id) {
        return null;
    }

    @Override
    public int countAll(VehicleCategory vehicleCategory, ContractType contractType, Sorting sort,  String query) {
        StringBuilder sql = new StringBuilder("SELECT COUNT(DISTINCT v.uuid) FROM Vehicle AS v LEFT JOIN Vehicle_Contract AS vc ON vc.Vehicle_id = v.uuid WHERE 1=1");
        List<Object> args = new ArrayList<>();

        if (vehicleCategory != null) {
            args.add(vehicleCategory.name());
            sql.append(" AND v.category = ? ");
        }

        if (contractType != null) {
            args.add(contractType.name());
            sql.append(" AND vc.contract_type = ? ");
        }

        if (query != null && !query.isEmpty()) {
            query = "%" + query + "%";
            args.add(query);
            args.add(query);
            sql.append(" AND (v.name LIKE ? OR v.licence_plate LIKE ?) ");
        }

        if (sort != null) {
            if (sort.equals(Sorting.DESC)) {
                sql.append(" ORDER BY v.name DESC");
            } else {
                sql.append(" ORDER BY v.name ASC");
            }
        }

        int countPage = jdbc.queryForObject(sql.toString(), Integer.class, args.toArray());
        return countPage != 0 ? countPage : 0;
    }
}
