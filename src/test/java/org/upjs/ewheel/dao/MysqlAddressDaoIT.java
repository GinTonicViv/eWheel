package org.upjs.ewheel.dao;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayNameGeneration;
import org.junit.jupiter.api.Test;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.transaction.support.TransactionTemplate;
import org.upjs.ewheel.testing.Description;
import org.upjs.ewheel.trips.addresses.Address;
import org.upjs.ewheel.trips.addresses.AddressDao;
import org.upjs.ewheel.trips.addresses.MysqlAddressDao;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayNameGeneration(Description.Generator.class)
class MysqlAddressDaoIT {

    private AddressDao addressDao;
    private TransactionTemplate transaction;

    @BeforeEach
    void setUp() {
        var jdbc = TestFactory.INSTANCE.getJdbcOperations();
        addressDao = new MysqlAddressDao(jdbc);
        transaction = new TransactionTemplate(new DataSourceTransactionManager(jdbc.getDataSource()));
    }

    @Test
    @Description("reads a seeded address with slovak characters and a leading zero in the postal code")
    void readsSeededAddress() {
        // arrange
        UUID id = UUID.fromString("00000000-0000-0000-0000-000000000301");
        var expected = new Address(id, "Hlavná", "1A", "Košice", "04001", null);

        // act
        Address actual = addressDao.findById(id);

        // assert
        assertEquals(expected, actual);
    }

    @Test
    @Description("creates and reads an address without a street")
    void createsAddressWithoutStreet() {
        // arrange
        var expected = new Address(UUID.randomUUID(), null, "27", "Čičmany", "01315", null);

        // act
        Address actual = transaction.execute(status -> {
            status.setRollbackOnly();
            addressDao.create(expected);
            return addressDao.findById(expected.uuid());
        });

        // assert
        assertEquals(expected, actual);
    }
}
