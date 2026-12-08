package org.upjs.ewheel.users;

import java.util.Locale;

public enum Role {
    ADMIN("administrátor"),
    EMPLOYEE("zamestnanec");

    private final String description;

    Role(String description) {
        this.description = description;
    }

    public static Role fromDatabase(String value) {
        return valueOf(value.toUpperCase(Locale.ROOT));
    }

    @Override
    public String toString() {
        return description;
    }
}
