package org.upjs.ewheel.dao;

import org.junit.jupiter.api.DisplayNameGeneration;
import org.junit.jupiter.api.Test;
import org.upjs.ewheel.testing.Description;
import org.upjs.ewheel.vehicles.contracts.Contract;
import org.upjs.ewheel.vehicles.contracts.ContractDao;
import org.upjs.ewheel.vehicles.contracts.ContractData;
import org.upjs.ewheel.vehicles.contracts.ContractType;
import org.upjs.ewheel.vehicles.contracts.MysqlContractsDao;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

@DisplayNameGeneration(Description.Generator.class)
class MysqlContractsDaoIT {

    @Test
    @Description("lists open and closed contracts for one vehicle")
    void readsVehicleContracts() {
        // arrange
        ContractDao dao = new MysqlContractsDao(TestFactory.INSTANCE.getJdbcOperations());
        UUID vehicleId = UUID.fromString("00000000-0000-0000-0000-000000000102");

        // act
        var contracts = dao.findAllById(vehicleId);

        // assert
        assertEquals(List.of(ContractType.RENTAL, ContractType.LEASING),
                contracts.stream().map(ContractData::contractType).toList());
        assertEquals(LocalDate.of(2025, 1, 31), contracts.get(0).end_date());
        assertNull(contracts.get(1).end_date());
        assertNull(contracts.get(1).end_kilometers());
    }

    @Test
    @Description("creates an open contract and saves its closing date")
    void createsAndClosesContract() {
        // arrange
        var jdbc = TestFactory.INSTANCE.getJdbcOperations();
        ContractDao dao = new MysqlContractsDao(jdbc);
        UUID vehicleId = UUID.fromString("00000000-0000-0000-0000-000000000106");
        UUID contractId = UUID.randomUUID();
        LocalDate start = LocalDate.of(2026, 2, 1);
        LocalDate end = start.plusMonths(1);
        var contract = new Contract(contractId, vehicleId, "IT-" + contractId, ContractType.RENTAL,
                "Test provider", start, null, new BigDecimal("150.50"), new BigDecimal("20.0"), null);
        var expected = new ContractData(contractId, contract.contract_number(), ContractType.RENTAL,
                contract.provider(), start, end, contract.price(), contract.start_kilometers(), null);

        // act
        var contracts = DaoTestSupport.inRolledBackTransaction(jdbc, () -> {
            dao.create(contract);
            dao.update(contractId, end);
            return dao.findAllById(vehicleId);
        });

        // assert
        assertEquals(List.of(expected), contracts);
    }
}
