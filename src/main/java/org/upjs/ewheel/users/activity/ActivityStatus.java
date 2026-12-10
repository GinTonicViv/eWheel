package org.upjs.ewheel.users.activity;

public enum ActivityStatus {
    LOGIN("Prihlásenie"),
    CREATED("Vytvorenie"),
    APPROVED("Schválenie"),
    DENIED("Zamietnutie"),
    UPDATED("Úprava");

    private final String description;

    ActivityStatus(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return description;
    }
}
