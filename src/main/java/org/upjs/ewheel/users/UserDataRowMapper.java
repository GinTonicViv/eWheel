package org.upjs.ewheel.users;

import org.springframework.jdbc.core.RowMapper;
import org.upjs.ewheel.UuidUtil;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;

public class UserDataRowMapper implements RowMapper<UserData> {
    @Override
    public UserData mapRow(ResultSet rs, int rowNum) throws SQLException {
        return new UserData(
                UuidUtil.toUuid(rs.getBytes("uuid")),
                rs.getString("email"),
                rs.getString("name"),
                rs.getString("last_name"),
                Role.fromDatabase(rs.getString("role")),
                rs.getString("password"),
                rs.getBoolean("is_active"),
                rs.getObject("birthdate", LocalDate.class),
                new ArrayList<>()
        );
    }
}
