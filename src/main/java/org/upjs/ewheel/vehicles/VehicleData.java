package org.upjs.ewheel.vehicles;

import org.upjs.ewheel.vehicles.contracts.ContractType;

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
        BigDecimal nextOilChangeKilometers,
        LocalDate nextOilChangeDate,
        Integer trips_count,
        ContractType contract_type,
        boolean in_terrain
) {
}