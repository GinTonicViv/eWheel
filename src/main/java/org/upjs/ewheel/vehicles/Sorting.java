package org.upjs.ewheel.vehicles;

public enum Sorting {
    ASC("Vzostupne (A->Z)"),
    DESC("Zostupne (Z->A)");

    private final String description;

    Sorting(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return description;
    }
}
