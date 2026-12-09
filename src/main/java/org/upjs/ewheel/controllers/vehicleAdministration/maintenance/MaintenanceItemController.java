package org.upjs.ewheel.controllers.vehicleAdministration.maintenance;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import org.upjs.ewheel.cells.CellDataController;
import org.upjs.ewheel.vehicles.repairs.Repair;

import java.net.URL;
import java.time.format.DateTimeFormatter;
import java.util.ResourceBundle;

public class MaintenanceItemController implements CellDataController<Repair> {

    private final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    @FXML
    private Label maintenanceDateLabel;

    @FXML
    private Label maintenanceTypeLabel;

    @FXML
    void initialize() {
    }

    @Override
    public void setData(Repair repair) {
        maintenanceDateLabel.setText(repair.repair_date().format(DATE_FORMAT));
        maintenanceTypeLabel.setText(repair.title().toString());
    }
}
