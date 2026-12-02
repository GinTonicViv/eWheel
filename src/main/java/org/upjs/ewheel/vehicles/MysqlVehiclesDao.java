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
        List<VehicleData> vehicles = jdbc.query(sql, new VehicleDataRowMapper(), vehicleCategory);
        return new ArrayList<>(vehicles);
    }

    @Override
    public List<VehicleData> searchVehicle(String query) {
        return List.of();
    }

    @Override
    public List<VehicleData> findAll(Integer limit, Integer offset, VehicleCategory vehicleCategory, ContractType contractType, String sort) {
        StringBuilder sql = new StringBuilder("SELECT v.*, (SELECT COUNT(*) FROM Business_Trip AS bt  WHERE bt.vehicle_id = v.uuid) AS trips_count, vc.contract_type AS contract_type FROM Vehicle AS v LEFT JOIN Vehicle_Contract AS vc ON vc.Vehicle_id = v.uuid WHERE 1=1");
        List<Object> args = new ArrayList<>();

        if(vehicleCategory != null) {
            args.add(vehicleCategory.name());
            sql.append(" AND v.category = ? ");
        }

        if(contractType != null) {
            args.add(contractType.name());
            sql.append(" AND v.contract_type = ? ");
        }

        if(sort != null) {
            args.add(sort);
            if(sort.equals("asc")) {
                sql.append(" ORDER BY vc.contract_type ASC");
            }else{
                sql.append(" ORDER BY vc.contract_type DESC");
            }
        }
        if(limit != null) {
            args.add(limit);
            sql.append(" LIMIT ? ");
        }
        if(offset != null) {
            args.add(offset);
            sql.append(" OFFSET ?");
        }

        List<VehicleData> vehicles = jdbc.query(sql.toString(),new VehicleDataRowMapper(), args.toArray());
        if(vehicles.isEmpty()) {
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
    public int countAll() {
        String sql = "SELECT COUNT(*) FROM Vehicle AS v";
        return 0;
    }
}
