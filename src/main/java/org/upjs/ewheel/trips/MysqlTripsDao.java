package org.upjs.ewheel.trips;

import org.springframework.jdbc.core.JdbcTemplate;
import org.upjs.ewheel.UuidUtil;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class MysqlTripsDao implements TripsDao {

    private final JdbcTemplate jdbc;

    public MysqlTripsDao(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public Trip create(Trip trip) {
        return null;
    }

    @Override
    public Trip update(Trip trip) {
        return null;
    }

    @Override
    public Trip findById(UUID id) {
        return null;
    }

    @Override
    public List<Trip> findByUser(UUID userId, Integer limit, Integer offset) {
        return List.of();
    }

    @Override
    public List<Trip> findByDate(LocalDate from, LocalDate to, Integer limit, Integer offset) {
        return List.of();
    }

    @Override
    public List<Trip> findByStatus(TripStatus tripStatus, Integer limit, Integer offset) {
        return List.of();
    }

    @Override
    public List<TripData> findAll(Integer limit, Integer offset, UUID userId, UUID vehicleId, TripStatus status, LocalDate from, LocalDate to) {
        StringBuilder sql = new StringBuilder("SELECT bt.*, CONCAT(a1.street, ' ' ,a1.Number, ' ', a1.City) AS start_address_text, CONCAT(a2.street, ' ' ,a2.Number, ' ', a2.City) AS destination_address_text, CONCAT(u.name, ' ', u.last_name) AS user_full_name, v.name AS vehicle_name FROM Business_Trip AS bt JOIN User AS u ON u.uuid = bt.user_id JOIN Vehicle AS v ON v.uuid = bt.vehicle_id JOIN Address AS a1 ON a1.uuid = bt.start_address JOIN Address AS a2 ON a2.uuid = bt.destination_address WHERE 1=1");
        List<Object> args = new ArrayList<>();

        if (status != null) {
            sql.append(" AND bt.status = ? ");
            args.add(status.name());
        }

        if (userId != null) {
            sql.append(" AND bt.user_id = ? ");
            args.add(UuidUtil.toBytes(userId));
        }

        if (vehicleId != null) {
            sql.append(" AND bt.vehicle_id = ? ");
            args.add(UuidUtil.toBytes(vehicleId));
        }

        if (from != null) {
            sql.append(" AND bt.start_date >= ? ");
            args.add(from);
        }

        if (to != null) {
            sql.append(" AND bt.start_date <= ? ");
            args.add(to);
        }
        sql.append(" ORDER BY start_date DESC LIMIT ?,?");
        args.add(offset);
        args.add(limit);
        List<TripData> trips = jdbc.query(sql.toString(), new TripDataRowMapper(), args.toArray());

        if (trips.isEmpty()) {
            return List.of();
        }
        return new ArrayList<>(trips);
    }

    @Override
    public List<Trip> searchTrips(String query, Integer limit, Integer offset) {
        return List.of();
    }

    @Override
    public void deactivate(UUID id) {

    }

    @Override
    public Trip reactivate(UUID id) {
        return null;
    }

    @Override
    public List<TripData> listTripsOfVehicleAnalytics(UUID vehicleId, Integer limit) {
        String sql = "SELECT bt.*, CONCAT(a1.street, ' ' ,a1.Number, ' ', a1.City) AS start_address_text, CONCAT(a2.street, ' ' ,a2.Number, ' ', a2.City) AS destination_address_text, CONCAT(u.name, ' ', u.last_name) AS user_full_name, v.name AS vehicle_name FROM Business_Trip AS bt JOIN User AS u ON u.uuid = bt.user_id JOIN Vehicle AS v ON v.uuid = bt.vehicle_id JOIN Address AS a1 ON a1.uuid = bt.start_address JOIN Address AS a2 ON a2.uuid = bt.destination_address WHERE bt.status = 'approved' AND bt.vehicle_id = ? ORDER BY bt.start_date DESC LIMIT ?";
        return jdbc.query(sql, new TripDataRowMapper(), UuidUtil.toBytes(vehicleId), limit);
    }

    @Override
    public List<Trip> listCarTrips(Integer limit, UUID id) {
        String sql = "SELECT * FROM Business_Trip WHERE vehicle_id = ? ORDER BY start_date DESC LIMIT ?";
        List<Trip> trips = jdbc.query(sql, new TripRowMapper(), UuidUtil.toBytes(id), limit);
        if (trips.isEmpty()) {
            return List.of();
        }
        return new ArrayList<>(trips);
    }

    @Override
    public List<TripData> listTripRequests(Integer limit, Integer offset, UUID userID, UUID vehicleID, LocalDate from, LocalDate to) {
        StringBuilder sql = new StringBuilder("SELECT bt.*, CONCAT(a1.street, ' ' ,a1.Number, ' ', a1.City) AS start_address_text, CONCAT(a2.street, ' ' ,a2.Number, ' ', a2.City) AS destination_address_text, CONCAT(u.name, ' ', u.last_name) AS user_full_name, v.name AS vehicle_name FROM Business_Trip AS bt JOIN User AS u ON u.uuid = bt.user_id JOIN Vehicle AS v ON v.uuid = bt.vehicle_id JOIN Address AS a1 ON a1.uuid = bt.start_address JOIN Address AS a2 ON a2.uuid = bt.destination_address WHERE bt.status = 'pending'");
        List<Object> args = new ArrayList<>();
        if (userID != null) {
            sql.append(" AND bt.user_id = ? ");
            args.add(UuidUtil.toBytes(userID));
        }

        if (vehicleID != null) {
            sql.append(" AND bt.vehicle_id = ? ");
            args.add(UuidUtil.toBytes(vehicleID));
        }

        if (from != null) {
            sql.append(" AND bt.start_date >= ? ");
            args.add(from);
        }

        if (to != null) {
            sql.append(" AND bt.start_date <= ? ");
            args.add(to);
        }
        sql.append(" ORDER BY start_date DESC LIMIT ?,?");
        args.add(offset);
        args.add(limit);
        List<TripData> trips = jdbc.query(sql.toString(), new TripDataRowMapper(), args.toArray());

        if (trips.isEmpty()) {
            return List.of();
        }
        return new ArrayList<>(trips);
    }

    public int countAll(UUID userId, UUID vehicleId, TripStatus status, LocalDate from, LocalDate to) {
        StringBuilder sql = new StringBuilder("SELECT COUNT(*) FROM Business_Trip AS bt JOIN User AS u ON u.uuid = bt.user_id JOIN Vehicle AS v ON v.uuid = bt.vehicle_id WHERE bt.status = 'pending'");
        List<Object> args = new ArrayList<>();
        if (userId != null) {
            sql.append(" AND bt.user_id = ? ");
            args.add(UuidUtil.toBytes(userId));
        }

        if (vehicleId != null) {
            sql.append(" AND bt.vehicle_id = ? ");
            args.add(UuidUtil.toBytes(vehicleId));
        }

        if (from != null) {
            sql.append(" AND bt.start_date >= ? ");
            args.add(from);
        }

        if (to != null) {
            sql.append(" AND bt.start_date <= ? ");
            args.add(to);
        }
        int pocet = jdbc.queryForObject(sql.toString(), Integer.class, args.toArray());
        return pocet != 0 ? pocet : 0;
    }

    ;
}
