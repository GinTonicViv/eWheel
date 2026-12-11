package org.upjs.ewheel.vehicles;

import org.upjs.ewheel.vehicles.contracts.ContractType;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public interface VehiclesDao {
    Vehicle create(Vehicle vehicle);

    Vehicle create(Vehicle vehicle, LocalDate lastOilChange);

    Vehicle update(Vehicle vehicle);

    Vehicle findById(UUID id);

    VehicleData findByLicencePlate(String licencePlate);

    List<VehicleData> findByName(String name);

    List<VehicleData> findByCategory(VehicleCategory vehicleCategory);

    List<VehicleData> searchVehicle(String query);

    List<VehicleData> findAll(Integer limit, Integer offset, VehicleCategory vehicleCategory, ContractType contractType, Sorting sort, String query);

    void deactivate(UUID id);

    Vehicle reactivate(UUID id);

    int countAll(VehicleCategory vehicleCategory, ContractType contractType, Sorting sort,  String query);
}
