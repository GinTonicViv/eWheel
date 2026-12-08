package org.upjs.ewheel.controllers.tripApproval;

import java.util.Locale;

public enum TripAction {
    CREATE("create"),
    EDIT("edit"),
    READ("read");

    private final String description;

    TripAction(String description) {
        this.description = description;
    }

    public static TripAction fromDatabase(String value) {
        return valueOf(value.toUpperCase(Locale.ROOT));
    }

    @Override
    public String toString() {
        return description;
    }
}
