package org.upjs.ewheel.controllers.login.auth;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.upjs.ewheel.DaoFactory;
import org.upjs.ewheel.UuidUtil;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.UUID;

/**
 * Creates an active database user for REST Basic Authentication.
 *
 * Run this class with the same DB_* system properties used by the application.
 */
public final class CreateAdminUserUtilityCLI {

    private CreateAdminUserUtilityCLI() {
    }

    public static void main(String[] args) throws IOException {
        var console = System.console();

        String username;
        String password;
        if (console != null) {
            username = console.readLine("Username (email): ");
            password = new String(console.readPassword("Password: "));
        } else {
            // No interactive terminal available (e.g. IDE console) — fall back to plain reads.
            var input = new BufferedReader(new InputStreamReader(System.in, StandardCharsets.UTF_8));
            System.out.print("Username (email): ");
            username = input.readLine();
            System.out.print("Password: ");
            password = input.readLine();
        }

        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("Username cannot be blank");
        }
        if (password == null || password.isBlank()) {
            throw new IllegalArgumentException("Password cannot be blank");
        }

        var passwordHash = new BCryptPasswordEncoder().encode(password);
        DaoFactory.INSTANCE.getJdbcOperations().update(
                "INSERT INTO `user` (uuid, email, name, last_name, role, password, is_active, birthdate, created_at) VALUES (?,?,?,?,?,?,?,?,?)",
                UuidUtil.toBytes(UUID.randomUUID()),
                username,
                "Jozko",
                "Mrkvicka",
                "ADMIN",
                passwordHash,
                true,
                "01.01.2000",
                "2026.12.5 12:30:00"
        );

        System.out.println("User created: " + username);
    }
}
