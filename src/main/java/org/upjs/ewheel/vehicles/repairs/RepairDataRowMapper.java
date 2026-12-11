package org.upjs.ewheel.vehicles.repairs;

import org.springframework.jdbc.core.RowMapper;
import org.upjs.ewheel.UuidUtil;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

public class RepairDataRowMapper implements RowMapper<RepairData> {

    @Override
    public RepairData mapRow(ResultSet rs, int rowNum) throws SQLException {
        return new RepairData(
                UuidUtil.toUuid(rs.getBytes("uuid")),
                Title.fromDatabase(rs.getString("title")),
                rs.getString("title_optional"),
                rs.getString("info"),
                rs.getObject("date", LocalDate.class)
        );
    }
}
