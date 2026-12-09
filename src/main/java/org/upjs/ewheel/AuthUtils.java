package org.upjs.ewheel;

import org.springframework.security.core.context.SecurityContextHolder;
import org.upjs.ewheel.controllers.login.auth.Principal;
import org.upjs.ewheel.users.Role;

import java.util.UUID;

public final class AuthUtils {

    private AuthUtils() {}

    public static Principal getPrincipal() {
        return (Principal) SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getPrincipal();
    }

    public static Role getRole() {
        return getPrincipal().role();
    }

    public static String getUsername() {
        return getPrincipal().getUsername();
    }

    public static UUID getUUID() {
        return getPrincipal().getUUID();
    }

    public static boolean hasRole(Role role) {
        return getRole() == role;
    }

    public static boolean isLoggedIn() {
        var auth = SecurityContextHolder.getContext().getAuthentication();
        return auth != null && auth.isAuthenticated();
    }
}
