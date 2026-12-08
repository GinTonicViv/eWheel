package org.upjs.ewheel.vehicles.contracts;

import java.util.Locale;

public enum ContractType {
    PURCHASE("Kúpa"),
    LEASING("Lízing"),
    RENTAL("Vypožičanie"),
    SELL("Predaj");

    private final String description;

    ContractType(String description) {
        this.description = description;
    }

    public static ContractType fromDatabase(String value) {
        return valueOf(value.toUpperCase(Locale.ROOT));
    }

    @Override
    public String toString() {
        return description;
    }
}
