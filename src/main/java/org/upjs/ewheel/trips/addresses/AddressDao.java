package org.upjs.ewheel.trips.addresses;


import java.util.List;
import java.util.UUID;

public interface AddressDao {
    Address create(Address address);

    Address update(Address address);

    Address findById(UUID id);

    List<Address> findAll();

    int countAll();
}
