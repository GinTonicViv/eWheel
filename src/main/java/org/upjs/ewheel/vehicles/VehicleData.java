package org.upjs.ewheel.vehicles;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record VehicleData(
        UUID uuid,
        String name,
        String licencePlate,
        VehicleCategory category,
        boolean active,
        BigDecimal kilometers,
        LocalDate lastStk,
        LocalDate lastOilChange,
        BigDecimal nextOilChangeKilometers,
        LocalDate nextOilChangeDate,
        Integer trips_count,
        boolean in_terrain
) {
    public OilChangeSchedule oilChangeSchedule() {
        return new OilChangeSchedule(nextOilChangeDate, nextOilChangeKilometers);
    }

    public LocalDate nextStkDate() {
        return lastStk == null ? null : lastStk.plusYears(2);
    }

    public boolean isStkDue(LocalDate today) {
        LocalDate dueDate = nextStkDate();
        return dueDate != null && !today.isBefore(dueDate);
    }
}
