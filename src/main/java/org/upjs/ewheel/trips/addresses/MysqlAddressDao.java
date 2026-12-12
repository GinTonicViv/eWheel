package org.upjs.ewheel.trips.addresses;

import org.springframework.jdbc.core.JdbcTemplate;
import org.upjs.ewheel.UuidUtil;
import org.upjs.ewheel.trips.Trip;

import java.util.List;
import java.util.UUID;

public class MysqlAddressDao implements AddressDao {
    private JdbcTemplate jdbc;

    public MysqlAddressDao(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public Address create(Address address) {
        String sql = "INSERT INTO Address (uuid, street, Number, City, zip) VALUES (?, ?, ?, ?, ?)";
        jdbc.update(sql, UuidUtil.toBytes(address.uuid()), address.street(), address.number(), address.city(), address.zip());
        return address;
    }

    @Override
    public Address update(Address address) {
        String sql = "UPDATE Address SET street = ?, Number = ?, City = ?, zip = ? WHERE uuid = ?";
        jdbc.update(sql, address.street(), address.number(), address.city(), address.zip(), UuidUtil.toBytes(address.uuid()));
        return address;
    }

    @Override
    public Address findById(UUID id) {
        String sql = "select * from address where uuid = ?";
        return jdbc.queryForObject(sql, new AddressRowMapper(), (Object) UuidUtil.toBytes(id));
    }

    @Override
    public List<Trip> findByRegion(Region region) {
        return List.of();
    }

    @Override
    public List<Trip> findByCity(String cityName) {
        return List.of();
    }

    @Override
    public List<Trip> findByZip(String zip) {
        return List.of();
    }

    @Override
    public List<Address> findAll() {
        String sql = "SELECT * FROM Address ORDER BY City, street, Number";
        List<Address> addresses = jdbc.query(sql, new AddressRowMapper());
        return addresses;
    }

    @Override
    public void deactivate(UUID id) {

    }

    @Override
    public Trip reactivate(UUID id) {
        return null;
    }

    @Override
    public int countAll() {
        String sql = "SELECT COUNT(*) FROM Business_Trip";
        int pocet = jdbc.queryForObject(sql, Integer.class);
        return pocet;
    }
}
