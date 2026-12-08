package org.upjs.ewheel.users.driving_licence_rights;

import java.util.Locale;

public enum LicenceCategory {
    AM("AM"),
    A1("A1"),
    A2("A2"),
    A("A"),
    B1("B1"),
    B("B"),
    BE("BE"),
    C1("C1"),
    C1E("C1E"),
    C("C"),
    CE("CE"),
    D1("D1"),
    D1E("D1E"),
    D("D"),
    DE("DE"),
    T("T");

    private final String description;

    LicenceCategory(String description) {
        this.description = description;
    }

    public static LicenceCategory fromDatabase(String value) {
        return valueOf(value.toUpperCase(Locale.ROOT));
    }

    @Override
    public String toString() {
        return description;
    }
}
