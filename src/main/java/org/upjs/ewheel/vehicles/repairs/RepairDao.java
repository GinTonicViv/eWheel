package org.upjs.ewheel.vehicles.repairs;


import java.util.List;
import java.util.UUID;

public interface RepairDao {
    Repair create(Repair repair);

    int update(Repair repair);

    List<RepairData> findAllById(UUID vehicleId);

}
