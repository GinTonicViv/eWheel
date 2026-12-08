package org.upjs.ewheel.trips;

import java.util.Locale;

public enum TripReason {
    BUSINESS_TRIP("Služobná cesta"),
    CLIENT_VISIT("Odvoz klienta"),
    ON_SITE_WORK("Využitie na pracovisku"),
    TRANSPORT_OF_GOODS("Doprava tovaru"),
    TRAINING("Školenie"),
    SERVICE_MAINTENANCE("Servisovanie vozidla"),
    OTHER("Iné...");

    private final String description;

    TripReason(String description) {
        this.description = description;
    }

    public static TripReason fromDatabase(String value) {
        return valueOf(value.toUpperCase(Locale.ROOT));
    }

    @Override
    public String toString() {
        return description;
    }
}
