package org.upjs.ewheel.vehicles.repairs;

import java.util.Locale;

public enum Title {
    OIL_CHANGE("Výmena oleja"),
    TECHNICAL_INSPECTION_STK("Servisno-Technická Kontrola (STK)"),
    EMISSIONS_TEST("Emisná kontrola"),
    BRAKE_REPLACEMENT("Výmena bŕzd"),
    GEARBOX_REPLACEMENT("Výmena prevodovky"),
    OTHER("iné...");

    private final String description;

    Title(String description) {
        this.description = description;
    }

    public static Title fromDatabase(String value) {
        return valueOf(value.toUpperCase(Locale.ROOT));
    }

    @Override
    public String toString() {
        return description;
    }
}
