package org.upjs.ewheel.vehicles.contracts;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record ContractData(
        UUID uuid,
        String contract_number,
        ContractType contractType,
        String provider,
        LocalDate start_date,
        LocalDate end_date,
        BigDecimal price,
        BigDecimal start_kilometers,
        BigDecimal end_kilometers
) {
}
