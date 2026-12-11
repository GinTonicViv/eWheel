package org.upjs.ewheel.vehicles;

import java.math.BigDecimal;
import java.time.LocalDate;

// this records implement 2 rules for oil change
// + 15 000 km when oil change happens
// + 2 years from last oil change date (from vehicle maintenance)
// when saving vehicle info this will ak je nieco due do itemu napise spravu ze je potrebne menit olej
public record OilChangeSchedule(LocalDate dueDate, BigDecimal dueOdometer) {

    private static final BigDecimal INTERVAL_KM = BigDecimal.valueOf(15_000);

    public static OilChangeSchedule fromService(LocalDate serviceDate, BigDecimal vehicleOdometer) {
        return new OilChangeSchedule(serviceDate.plusYears(2), vehicleOdometer.add(INTERVAL_KM));
    }

    public boolean isDue(LocalDate today, BigDecimal currentOdometer) {
        return (dueDate != null && !today.isBefore(dueDate))
                || (dueOdometer != null && currentOdometer.compareTo(dueOdometer) >= 0);
    }
}
