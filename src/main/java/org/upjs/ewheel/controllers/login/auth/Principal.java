package org.upjs.ewheel.controllers.login.auth;

import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.upjs.ewheel.users.Role;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

/**
 * Authenticated principal loaded from the users table.
 */
public record Principal(boolean is_active, String email, @Nullable String passwordHash, Role role, UUID uuid) implements UserDetails {

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(
                new SimpleGrantedAuthority("ROLE_" + role().name())
        );

    }

    @Override
    public @Nullable String getPassword() {
        return this.passwordHash;
    }

    public UUID getUUID(){
        return uuid;
    }

    @Override
    public String getUsername() {
        return this.email;
    }

    @Override
    public boolean isEnabled() {
        return this.is_active;
    }
}
