package org.upjs.ewheel;

import com.mysql.cj.jdbc.MysqlDataSource;
import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.Authentication;
import org.upjs.ewheel.trips.MysqlTripsDao;
import org.upjs.ewheel.trips.TripsDao;
import org.upjs.ewheel.users.MysqlUsersDao;
import org.upjs.ewheel.users.UsersDao;
import org.upjs.ewheel.users.driving_licence_rights.DrivingLicenceRightsDao;
import org.upjs.ewheel.users.driving_licence_rights.MysqlDrivingLicenceRightsDao;
import org.upjs.ewheel.vehicles.MysqlVehiclesDao;
import org.upjs.ewheel.vehicles.VehiclesDao;

public enum DaoFactory {
    INSTANCE;
    private static final JdbcTemplate jdbc;

    static {

        Dotenv dotenv = Dotenv.load();

        var ds = new MysqlDataSource();

        String url = dotenv.get("URL");
        String admin = dotenv.get("MYSQL_USER");
        String admin_password = dotenv.get("MYSQL_PASSWORD");

        ds.setUrl(url);
        ds.setUser(admin);
        ds.setPassword(admin_password);

        jdbc = new JdbcTemplate(ds);
    }

    private TripsDao tripsDao;
    private VehiclesDao vehiclesDao;
    private UsersDao usersDao;
    private DrivingLicenceRightsDao drivingLicenseRightsDao;
    private AuthenticationManager authenticationManager;

    private JdbcTemplate jdbcOperations;

    public JdbcTemplate getJdbcOperations() {
        if (this.jdbcOperations != null) {
            return this.jdbcOperations;
        }

        var dotenv = Dotenv.load();
        var dataSource = new MysqlDataSource();
        dataSource.setUrl(dotenv.get("URL"));
        dataSource.setUser(dotenv.get("MYSQL_USER"));
        dataSource.setPassword(dotenv.get("MYSQL_PASSWORD"));

        this.jdbcOperations = new JdbcTemplate(dataSource);
        return this.jdbcOperations;
    }

    public TripsDao getTripsDao() {
        if (tripsDao == null) {
            tripsDao = new MysqlTripsDao(getJdbcOperations());
        }

        return tripsDao;
    }

    public VehiclesDao getVehiclesDao() {
        if (vehiclesDao == null) {
            vehiclesDao = new MysqlVehiclesDao(getJdbcOperations());
        }

        return vehiclesDao;
    }

    public UsersDao getUsersDao() {
        if (usersDao == null) {
            usersDao = new MysqlUsersDao(getJdbcOperations());
        }

        return usersDao;
    }

    public DrivingLicenceRightsDao getDrivingLicenseRightsDao() {
        if (drivingLicenseRightsDao == null) {
            drivingLicenseRightsDao = new MysqlDrivingLicenceRightsDao(getJdbcOperations());
        }

        return drivingLicenseRightsDao;
    }
}
