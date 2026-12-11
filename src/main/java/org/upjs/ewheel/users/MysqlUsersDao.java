package org.upjs.ewheel.users;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.upjs.ewheel.UuidUtil;
import org.upjs.ewheel.users.driving_licence_rights.LicenceCategory;
import org.upjs.ewheel.users.driving_licence_rights.DrivingLicenceRightsRowMapper;
import org.upjs.ewheel.users.driving_licence_rights.DrivingLicenseRights;
import org.upjs.ewheel.vehicles.Sorting;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class MysqlUsersDao implements UsersDao {

    private JdbcTemplate jdbc;
    private final PasswordEncoder encoder = new BCryptPasswordEncoder();

    public MysqlUsersDao(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public User create(User user) {
        String sql = "INSERT INTO `user`(`uuid`, `email`, `name`, `last_name`, `role`, `password`, `is_active`, `birthdate`, `created_at`) VALUES (?, ?, ?, ?, ?, ?, ?, ?,?)";
        jdbc.update(sql, UuidUtil.toBytes(user.uuid()), user.email(), user.name(), user.last_name(), user.role().name(), encoder.encode(user.password()), true, user.birthdate(), new Timestamp(System.currentTimeMillis()));
        return null;
    }

    @Override
    public User update(User user) {
        String sql = "UPDATE user SET email = ?, name = ?, last_name = ?, role = ?, birthdate = ? WHERE uuid = ?";
        jdbc.update(sql, user.email(), user.name(), user.last_name(), user.role().name(), user.birthdate(), UuidUtil.toBytes(user.uuid()));
        return null;
    }

    @Override
    public void resetPassword(UUID user_id, String password){
        String sql = "UPDATE user SET password = ? WHERE uuid = ?";
        jdbc.update(sql, encoder.encode(password), UuidUtil.toBytes(user_id));
    }

    @Override
    public User findById(UUID id) {
        String sql = "SELECT * FROM User WHERE uuid = ?";
        List<User> users = jdbc.query(sql, new UserRowMapper(), id);

        if (users.isEmpty()) {
            return null;
        } else if (users.size() == 1) {
            return users.get(0);
        } else {
            throw new RuntimeException("More than one user found with id: " + id);
        }
    }

    @Override
    public User findByEmail(String email) {
        String sql = "SELECT * FROM User WHERE email = ?";
        List<User> users = jdbc.query(sql, new UserRowMapper(), email);
        if (users.size() > 1) {
            throw new RuntimeException("More than one user found with email: " + email);
        }
        return users.isEmpty() ? null : users.get(0);
    }

    @Override
    public List<User> findByFullName(String firstName, String lastName) {
        return List.of();
    }

    @Override
    public List<User> findByFirstName(String firstName) {
        return List.of();
    }

    @Override
    public List<User> findByLastName(String lastName) {
        return List.of();
    }

    @Override
    public List<User> findByRole(Role role) {
        return List.of();
    }

    @Override
    public List<UserData> searchUser(Integer limit, Integer offset, String query) {
        String sql = "SELECT * FROM User WHERE name LIKE ? OR last_name LIKE ?";
        String like = "%" + query + "%";
        List<UserData> users = jdbc.query(sql, new UserDataRowMapper(), like, like);
        return new ArrayList<>(users);
    }

    @Override
    public List<UserData> findAll(Integer limit, Integer offset, Role role, LicenceCategory licenceCategory, Sorting sort, String query) {
        StringBuilder sql = new StringBuilder("SELECT * FROM User WHERE 1=1");
        List<Object> params = new ArrayList<>();
        if(role != null) {
            sql.append(" AND role = ?");
            params.add(role.name());
        }
        if(licenceCategory != null) {
            sql.append(" AND uuid IN (SELECT user_id FROM driving_licence_rights WHERE licenceCategory = ?)");
            params.add(licenceCategory.name());
        }

        if(query != null && !query.isEmpty()){
            query = "%" + query + "%";
            params.add(query);
            params.add(query);
            sql.append(" AND name LIKE ? OR last_name LIKE ? ");
        }

        if (sort != null) {
            if (sort.equals(Sorting.DESC)) {
                sql.append(" ORDER BY last_name DESC, name DESC");
            } else {
                sql.append(" ORDER BY last_name ASC, name ASC");
            }
        }

        if (limit != null) {
            params.add(limit);
            sql.append(" LIMIT ? ");
        }
        if (offset != null) {
            params.add(offset);
            sql.append(" OFFSET ?");
        }

        List<UserData> users = jdbc.query(sql.toString(), new UserDataRowMapper(), params.toArray());

        if (users.isEmpty()) {
            return List.of();
        }

        // vodicske opravnenia pre vsetkych nacitanych pouzivatelov jednym dopytom
        Map<UUID, UserData> usersById = new HashMap<>();
        List<Object> userIds = new ArrayList<>();
        for (UserData user : users) {
            usersById.put(user.uuid(), user);
            userIds.add(UuidUtil.toBytes(user.uuid()));
        }

        String placeholders = String.join(", ", Collections.nCopies(userIds.size(), "?"));
        String rightsSql = "SELECT * FROM driving_licence_rights WHERE user_id IN (" + placeholders + ") ORDER BY licenceCategory";
        List<DrivingLicenseRights> drivingLicenseRights = jdbc.query(rightsSql, new DrivingLicenceRightsRowMapper(), userIds.toArray());

        // prepisanie prazdneho listu z UserDataRowMapper
        for (DrivingLicenseRights right : drivingLicenseRights) {
            UserData user = usersById.get(right.user_id());
            if (user != null) {
                user.drivingLicenseRights().add(right);
            }
        }

        return new ArrayList<UserData>(users);
    }

    @Override
    public void deactivate(UUID id) {
        jdbc.update("UPDATE User SET is_active = FALSE WHERE uuid = ? AND is_active = TRUE", UuidUtil.toBytes(id));
    }

    @Override
    public User reactivate(UUID id) {
        return null;
    }

    @Override
    public int countAll(Role role, LicenceCategory licenceCategory, Sorting sort, String query) {
        StringBuilder sql = new StringBuilder("SELECT COUNT(*) FROM User WHERE 1=1");
        List<Object> params = new ArrayList<>();

        if(role != null) {
            sql.append(" AND role = ?");
            params.add(role.name());
        }

        if(licenceCategory != null) {
            sql.append(" AND uuid IN (SELECT user_id FROM driving_licence_rights WHERE licenceCategory = ?)");
            params.add(licenceCategory.name());
        }

        if(!query.isEmpty()){
            query = "%" + query + "%";
            params.add(query);
            params.add(query);
            sql.append(" AND name LIKE ? OR last_name LIKE ? ");
        }

        int countOfUsers = jdbc.queryForObject(sql.toString(), Integer.class, params.toArray());

        return countOfUsers == 0 ? 0 : countOfUsers;
    }
}
