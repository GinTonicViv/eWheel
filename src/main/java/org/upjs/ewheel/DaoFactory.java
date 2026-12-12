package org.upjs.ewheel;

import com.mysql.cj.jdbc.MysqlDataSource;
import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.Authentication;
import org.upjs.ewheel.trips.MysqlTripsDao;
import org.upjs.ewheel.trips.addresses.AddressDao;
import org.upjs.ewheel.trips.addresses.MysqlAddressDao;
import org.upjs.ewheel.trips.TripsDao;
import org.upjs.ewheel.users.MysqlUsersDao;
import org.upjs.ewheel.users.UsersDao;
import org.upjs.ewheel.users.activity.ActivityDao;
import org.upjs.ewheel.users.activity.MysqlActivityDao;
import org.upjs.ewheel.users.driving_licence_rights.DrivingLicenceRightsDao;
import org.upjs.ewheel.users.driving_licence_rights.MysqlDrivingLicenceRightsDao;
import org.upjs.ewheel.vehicles.MysqlVehiclesDao;
import org.upjs.ewheel.vehicles.VehiclesDao;
import org.upjs.ewheel.vehicles.contracts.ContractDao;
import org.upjs.ewheel.vehicles.contracts.MysqlContractsDao;
import org.upjs.ewheel.vehicles.repairs.MysqlRepairDao;
import org.upjs.ewheel.vehicles.repairs.RepairDao;

public enum DaoFactory {
    INSTANCE;
    private TripsDao tripsDao;
    private VehiclesDao vehiclesDao;
    private UsersDao usersDao;
    private DrivingLicenceRightsDao drivingLicenseRightsDao;
    private AuthenticationManager authenticationManager;
    private ActivityDao activityDao;
    private ContractDao contractDao;
    private RepairDao repairDao;
    private AddressDao addressDao;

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

    public AddressDao getAddressDao() {
        if (addressDao == null) {
            addressDao = new MysqlAddressDao(getJdbcOperations());
        }

        return addressDao;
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

    public ActivityDao getActivityDao() {
        if(activityDao == null) {
            activityDao = new MysqlActivityDao(getJdbcOperations());
        }
        return activityDao;
    };

    public DrivingLicenceRightsDao getDrivingLicenseRightsDao() {
        if (drivingLicenseRightsDao == null) {
            drivingLicenseRightsDao = new MysqlDrivingLicenceRightsDao(getJdbcOperations());
        }

        return drivingLicenseRightsDao;
    }

    public ContractDao getContractDao() {
        if (contractDao == null) {
            contractDao = new MysqlContractsDao(getJdbcOperations());
        }

        return contractDao;
    }

    public RepairDao getRepairDao() {
        if (repairDao == null) {
            repairDao = new MysqlRepairDao(getJdbcOperations());
        }

        return repairDao;
    }
}
