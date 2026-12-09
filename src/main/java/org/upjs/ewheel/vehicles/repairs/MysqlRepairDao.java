package org.upjs.ewheel.vehicles.repairs;

import org.upjs.ewheel.vehicles.Vehicle;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public class MysqlRepairDao implements RepairDao {
    @Override
    public Repair create(Repair repair) {
        return null;
    }

    @Override
    public Repair update(Repair repair) {
        return null;
    }

    @Override
    public Repair findById(UUID id) {
        return null;
    }

    @Override
    public List<Repair> findByDate(LocalDate localDate) {
        return List.of();
    }

    @Override
    public List<Repair> findByVehicle(Vehicle vehicle) {
        return List.of();
    }

    @Override
    public List<Repair> findByTitle(Title title) {
        return List.of();
    }

    @Override
    public List<Repair> searchRepair(String query) {
        return List.of();
    }

    @Override
    public List<Repair> findAll() {
        return List.of();
    }

    @Override
    public void deactivate(UUID id) {

    }

    @Override
    public Repair reactivate(UUID id) {
        return null;
    }
}
