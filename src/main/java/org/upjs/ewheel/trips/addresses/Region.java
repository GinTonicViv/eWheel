package org.upjs.ewheel.trips.addresses;

import java.util.Locale;

public enum Region {
    BA("BA - Bratislava"),
    TT("TT - Trnava"),
    TN("TN - Trenčín"),
    NR("NR - Nitra"),
    ZA("ZA - Žilina"),
    BB("BB - Banská Bystrica"),
    PO("PO - Prešov"),
    KE("KE - Košice");

    private final String description;

    Region(String description) {
        this.description = description;
    }

    public static Region fromDatabase(String value) {
        return valueOf(value.toUpperCase(Locale.ROOT));
    }

    @Override
    public String toString() {
        return description;
    }
}
