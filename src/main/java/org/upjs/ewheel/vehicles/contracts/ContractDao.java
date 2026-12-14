package org.upjs.ewheel.vehicles.contracts;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public interface ContractDao {
    int create(Contract contract);

    int update(UUID contractId, LocalDate end_date);

    int update(ContractData contract);

    List<ContractData> findAllById(UUID vehicle_id);

}
