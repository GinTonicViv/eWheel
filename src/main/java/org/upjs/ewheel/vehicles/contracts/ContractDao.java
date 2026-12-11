package org.upjs.ewheel.vehicles.contracts;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public interface ContractDao {
    int create(Contract contract);

    int update(UUID contractId, LocalDate end_date);

    int update(ContractData contract);

    Contract findById(UUID id);

    Contract findByContractNumber(Long contractNumber);

    List<Contract> findByProvider(String provider);

    List<Contract> findByCategoryType(ContractType contractType);

    List<Contract> findByDate(LocalDate localDate);

    List<Contract> searchContract(String query);

    List<ContractData> findAllById(UUID vehicle_id);

    void deactivate(UUID id);

    Contract reactivate(UUID id);
}
