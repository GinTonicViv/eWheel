package org.upjs.ewheel.trips;

import java.util.Locale;

public enum TripStatus {
    PENDING("Čakajúci na schválenie"),
    APPROVED("Schválený"),
    DENIED("Zrušený");

    private final String description;

    TripStatus(String description) {
        this.description = description;
    }
    public static TripStatus fromDatabase(String value) {
        return valueOf(value.toUpperCase(Locale.ROOT));
    }

    @Override
    public String toString() {
        return description;
    }
}
