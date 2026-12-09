package org.upjs.ewheel.vehicles.repairs;

import java.time.LocalDate;
import java.util.UUID;

public record Repair(
        UUID uuid,
        UUID vehicle_uuid,
        Title title,
        String title_optional,
        String repair_info,
        LocalDate repair_date
) {
}
