package org.upjs.ewheel.controllers.login.auth;

import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcOperations;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.upjs.ewheel.UuidUtil;
import org.upjs.ewheel.users.Role;

/**
 * Loads login credentials of a user from the database.
 */
public class EWheelUserSecurityService implements UserDetailsService {

    private static final String SELECT_BY_EMAIL =
            "SELECT uuid, is_active, email, password, role FROM user WHERE email = ?";

    private final JdbcOperations jdbcOperations;

    private final RowMapper<Principal> rowMapper = (rs, rowNum) -> new Principal(
            rs.getBoolean("is_active"),
            rs.getString("email"),
            rs.getString("password"),
            Role.fromDatabase(rs.getString("role")),
            UuidUtil.toUuid(rs.getBytes("uuid"))
    );

    public EWheelUserSecurityService(JdbcOperations jdbcOperations) {
        this.jdbcOperations = jdbcOperations;
    }

    /**
    * In our case username == email, since we use email for login
    */
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Principal principal;
        try {
            principal = this.jdbcOperations.queryForObject(SELECT_BY_EMAIL, this.rowMapper, username);
        } catch (EmptyResultDataAccessException e) {
            throw new UsernameNotFoundException("User " + username + " not found", e);
        }

        if (principal == null || principal.passwordHash() == null) {
            throw new UsernameNotFoundException("User " + username + " not found");
        }

        return principal;
    }
}
