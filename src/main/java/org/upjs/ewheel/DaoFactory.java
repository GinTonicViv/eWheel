package org.upjs.ewheel;

import com.mysql.cj.jdbc.MysqlDataSource;
import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.jdbc.core.JdbcTemplate;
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

        String url = "jdbc:mysql://localhost:3307/eWheelDB";
        String admin = "admin";
        String admin_password = "yN7lL*KBcQ32";

        ds.setUrl(url);
        ds.setUser(admin);
        ds.setPassword(admin_password);

        jdbc = new JdbcTemplate(ds);
    }

    private TripsDao tripsDao;
    private VehiclesDao vehiclesDao;
    private UsersDao usersDao;
    private DrivingLicenceRightsDao drivingLicenseRightsDao;

    public TripsDao getTripsDao() {
        tripsDao = new MysqlTripsDao(jdbc);
        return tripsDao;
    }

    public VehiclesDao getVehiclesDao() {
        vehiclesDao = new MysqlVehiclesDao(jdbc);
        return vehiclesDao;
    }

    public UsersDao getUsersDao() {
        usersDao = new MysqlUsersDao(jdbc);
        return usersDao;
    }

    public DrivingLicenceRightsDao getDrivingLicenseRightsDao() {
        drivingLicenseRightsDao = new MysqlDrivingLicenceRightsDao(jdbc);
        return drivingLicenseRightsDao;
    }
}
