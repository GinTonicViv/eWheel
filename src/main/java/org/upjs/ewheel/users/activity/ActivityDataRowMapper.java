package org.upjs.ewheel.users.activity;

import org.springframework.jdbc.core.RowMapper;
import org.upjs.ewheel.UuidUtil;
import org.upjs.ewheel.users.Role;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;

public class ActivityDataRowMapper implements RowMapper<ActivityData> {

    @Override
    public ActivityData mapRow(ResultSet rs, int rowNum) throws SQLException {
        return new ActivityData(
                UuidUtil.toUuid(rs.getBytes("activity_id")),
                UuidUtil.toUuid(rs.getBytes("user_id")),
                rs.getString("user_full_name"),
                Role.fromDatabase(rs.getString("user_role")),
                rs.getObject("created_at", LocalDateTime.class),
                ActivityStatus.valueOf(rs.getString("status")),
                rs.getString("body")
        );
    }
}
