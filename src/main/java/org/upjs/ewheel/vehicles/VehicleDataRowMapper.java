package org.upjs.ewheel.vehicles;

import org.springframework.jdbc.core.RowMapper;
import org.upjs.ewheel.UuidUtil;
import org.upjs.ewheel.vehicles.contracts.ContractType;

import java.sql.ResultSet;
import java.sql.SQLException;

public class VehicleDataRowMapper implements RowMapper<VehicleData> {
    @Override
    public VehicleData mapRow(ResultSet rs, int rowNum) throws SQLException {
        return new VehicleData(
                UuidUtil.toUuid(rs.getBytes("uuid")),
                rs.getString("name"),
                rs.getString("licence_plate"),
                VehicleCategory.fromDatabase(rs.getString("category")),
                rs.getBoolean("is_active"),
                rs.getBigDecimal("kilometers"),
                rs.getDate("last_stk").toLocalDate(),
                rs.getBigDecimal("next_oil_change_kilometers"),
                rs.getDate("next_oil_change_date").toLocalDate(),
                rs.getInt("trips_count"),
                ContractType.fromDatabase(rs.getString("contract_type")),
                rs.getBoolean("in_terrain")
        );
    }
}
