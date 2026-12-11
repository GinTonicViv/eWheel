package org.upjs.ewheel.vehicles;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record Vehicle(
        UUID uuid,
        String name,
        String licencePlate,
        VehicleCategory category,
        boolean active,
        BigDecimal kilometers,
        LocalDate lastStk,
        BigDecimal nextOilChangeKilometers,
        LocalDate nextOilChangeDate
) {
    public static BigDecimal parseOdometer(String input) {
        BigDecimal value = new BigDecimal(input.strip().replace(',', '.'));
        if (value.signum() < 0 || value.compareTo(new BigDecimal("999999.9")) > 0
                || value.stripTrailingZeros().scale() > 1) {
            throw new NumberFormatException("Invalid odometer value");
        }
        return value;
    }
}