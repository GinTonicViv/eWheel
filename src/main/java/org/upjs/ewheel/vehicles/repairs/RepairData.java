package org.upjs.ewheel.vehicles.repairs;

import java.time.LocalDate;
import java.util.UUID;

public record RepairData(
        UUID uuid,
        Title title,
        String title_optional,
        String info,
        LocalDate repair_date
) {
}
