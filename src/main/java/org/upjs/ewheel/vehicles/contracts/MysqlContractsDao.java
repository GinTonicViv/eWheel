package org.upjs.ewheel.vehicles.contracts;

import org.springframework.jdbc.core.JdbcTemplate;
import org.upjs.ewheel.UuidUtil;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public class MysqlContractsDao implements ContractDao {

    private static final String SELECT_CONTRACT_DATA = """
            SELECT c.uuid AS contract_id, c.contract_number, c.contract_type, c.provider,
                   c.start_date, c.end_date, c.price, c.start_kilometers, c.end_kilometers
            FROM Vehicle_Contract AS c
            """;

    private JdbcTemplate jdbc;
    public MysqlContractsDao(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public int create(Contract contract) {
        String query = """
                INSERT INTO Vehicle_Contract (uuid, vehicle_id, contract_number, contract_type, provider,
                                              start_date, end_date, price, start_kilometers, end_kilometers)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;
        return jdbc.update(query, UuidUtil.toBytes(contract.uuid()), UuidUtil.toBytes(contract.vehicle_uuid()),
                contract.contract_number(), contract.contract_type().name(), contract.provider(),
                contract.start_date(), contract.end_date(), contract.price(),
                contract.start_kilometers(), contract.end_kilometers());
    }

    @Override
    public int update(UUID contractId, LocalDate end_date) {
        return jdbc.update("UPDATE Vehicle_Contract SET end_date = ? WHERE uuid = ?",
                end_date, UuidUtil.toBytes(contractId));
    }

    @Override
    public int update(ContractData contract) {
        String query = """
                UPDATE Vehicle_Contract
                SET contract_number = ?, contract_type = ?, provider = ?, start_date = ?, end_date = ?,
                    price = ?, start_kilometers = ?, end_kilometers = ?
                WHERE uuid = ?
                """;
        return jdbc.update(query, contract.contract_number(), contract.contractType().name(), contract.provider(),
                contract.start_date(), contract.end_date(), contract.price(), contract.start_kilometers(),
                contract.end_kilometers(), UuidUtil.toBytes(contract.uuid()));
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

    //Automatically sorts by end_date descending if empty then start_date desc
    @Override
    public List<ContractData> findAllById(UUID vehicle_id) {
        String query = SELECT_CONTRACT_DATA
                + "WHERE c.vehicle_id = ? ORDER BY c.end_date DESC, c.start_date DESC, c.uuid";
        return jdbc.query(query, new ContractDataRowMapper(), UuidUtil.toBytes(vehicle_id));
    }

    @Override
    public void deactivate(UUID id) {

    }

    @Override
    public Contract reactivate(UUID id) {
        return null;
    }
}
