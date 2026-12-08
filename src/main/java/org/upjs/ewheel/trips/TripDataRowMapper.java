package org.upjs.ewheel.trips;

import org.springframework.jdbc.core.RowMapper;
import org.upjs.ewheel.UuidUtil;
import org.upjs.ewheel.trips.addresses.Address;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;

public class TripDataRowMapper implements RowMapper<TripData> {
    @Override
    public TripData mapRow(ResultSet rs, int rowNum) throws SQLException {
        return new TripData(
                UuidUtil.toUuid(rs.getBytes("uuid")),
                TripReason.fromDatabase(rs.getString("reason")),
                rs.getString("note"),
                TripStatus.fromDatabase(rs.getString("status")),
                UuidUtil.toUuid(rs.getBytes("vehicle_id")),
                UuidUtil.toUuid(rs.getBytes("user_id")),
                rs.getObject("start_date", LocalDateTime.class),
                rs.getObject("end_date", LocalDateTime.class),
                readAddress(rs, "start"),
                readAddress(rs, "destination"),
                rs.getString("user_full_name"),
                rs.getString("vehicle_name"),
                rs.getTimestamp("request_time").toLocalDateTime()
        );
    }

    private Address readAddress(ResultSet rs, String prefix) throws SQLException {
        return new Address(
                UuidUtil.toUuid(rs.getBytes(prefix + "_address")),
                rs.getString(prefix + "_street"),
                rs.getString(prefix + "_number"),
                rs.getString(prefix + "_city"),
                rs.getString(prefix + "_zip"),
                null
        );
    }
}
