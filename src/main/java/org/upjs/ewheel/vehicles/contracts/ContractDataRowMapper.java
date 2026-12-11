package org.upjs.ewheel.vehicles.contracts;

import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import org.upjs.ewheel.UuidUtil;

public class ContractDataRowMapper implements RowMapper<ContractData> {
    @Override
    public ContractData mapRow(ResultSet rs, int rowNum) throws SQLException {
        return new ContractData(
                UuidUtil.toUuid(rs.getBytes("contract_id")),
                rs.getString("contract_number"),
                ContractType.fromDatabase(rs.getString("contract_type")),
                rs.getString("provider"),
                rs.getObject("start_date", LocalDate.class),
                rs.getObject("end_date", LocalDate.class),
                rs.getBigDecimal("price"),
                rs.getBigDecimal("start_kilometers"),
                rs.getBigDecimal("end_kilometers")
        );
    }
}
