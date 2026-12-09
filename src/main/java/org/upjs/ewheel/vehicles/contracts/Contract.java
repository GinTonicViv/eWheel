package org.upjs.ewheel.vehicles.contracts;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

// 1:1 with table definition
public record Contract(
        UUID uuid,
        UUID vehicle_uuid,
        String contract_number,
        ContractType contract_type,
        String provider,
        LocalDate start_date,
        LocalDate end_date,
        BigDecimal price,
        BigDecimal start_kilometers,
        BigDecimal end_kilometers
) {
}
