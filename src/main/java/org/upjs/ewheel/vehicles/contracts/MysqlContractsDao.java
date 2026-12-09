package org.upjs.ewheel.vehicles.contracts;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public class MysqlContractsDao implements ContractDao {
    @Override
    public Contract create(Contract contract) {
        return null;
    }

    @Override
    public Contract update(Contract contract) {
        return null;
    }

    @Override
    public Contract findById(UUID id) {
        return null;
    }

    @Override
    public Contract findByContractNumber(Long contractNumber) {
        return null;
    }

    @Override
    public List<Contract> findByProvider(String provider) {
        return List.of();
    }

    @Override
    public List<Contract> findByCategoryType(ContractType contractType) {
        return List.of();
    }

    @Override
    public List<Contract> findByDate(LocalDate localDate) {
        return List.of();
    }

    @Override
    public List<Contract> searchContract(String query) {
        return List.of();
    }

    @Override
    public List<Contract> findAll() {
        return List.of();
    }

    @Override
    public void deactivate(UUID id) {

    }

    @Override
    public Contract reactivate(UUID id) {
        return null;
    }
}
