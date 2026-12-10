package org.upjs.ewheel.vehicles;

import org.springframework.jdbc.core.JdbcTemplate;
import org.upjs.ewheel.vehicles.contracts.ContractType;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class MysqlVehiclesDao implements VehiclesDao {

    private final JdbcTemplate jdbc;

    public MysqlVehiclesDao(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public Vehicle create(Vehicle vehicle) {
        return null;
    }

    @Override
    public Vehicle update(Vehicle vehicle) {
        return null;
    }

    @Override
    public Vehicle findById(UUID id) {
        return null;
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
        String sql = "SELECT * FROM Vehicle WHERE category = ?";
        List<VehicleData> vehicles = jdbc.query(sql, new VehicleDataRowMapper(), vehicleCategory.name());
        return new ArrayList<>(vehicles);
    }

    @Override
    public List<VehicleData> searchVehicle(String query) {
        String sql = "SELECT v.*, (SELECT COUNT(*) FROM Business_Trip AS bt  WHERE bt.vehicle_id = v.uuid) AS trips_count, vc.contract_type AS contract_type FROM Vehicle AS v LEFT JOIN Vehicle_Contract AS vc ON vc.Vehicle_id = v.uuid WHERE v.name LIKE ? OR v.licence_plate LIKE ?";
        query = "%" + query + "%";
        List<VehicleData> vehicleData = jdbc.query(sql, new VehicleDataRowMapper(), query, query);
        return new ArrayList<>(vehicleData);
    }

    @Override
    public List<VehicleData> findAll(Integer limit, Integer offset, VehicleCategory vehicleCategory, ContractType contractType, Sorting sort, String query) {
        StringBuilder sql = new StringBuilder("SELECT v.*, (SELECT COUNT(*) FROM Business_Trip AS bt  WHERE bt.vehicle_id = v.uuid) AS trips_count, vc.contract_type AS contract_type FROM Vehicle AS v LEFT JOIN Vehicle_Contract AS vc ON vc.Vehicle_id = v.uuid WHERE 1=1");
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
