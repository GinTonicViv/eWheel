package org.upjs.ewheel.vehicles;

import java.util.Locale;

public enum VehicleCategory {
    OSO("Osobné"),
    NAK("Nákladné"),
    DOD("Dodávka");

    private final String description;

    VehicleCategory(String description) {
        this.description = description;
    }

    public static VehicleCategory fromDatabase(String value) {
        return valueOf(value.toUpperCase(Locale.ROOT));
    }

    @Override
    public String toString() {
        return description;
    }
}
