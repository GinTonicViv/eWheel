package org.upjs.ewheel.controllers.vehicleAdministration.maintenance;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import org.upjs.ewheel.cells.CellDataController;
import org.upjs.ewheel.vehicles.repairs.RepairData;
import org.upjs.ewheel.vehicles.repairs.Title;

import java.time.format.DateTimeFormatter;

public class MaintenanceItemController implements CellDataController<RepairData> {

    private final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    @FXML
    private Label maintenanceDateLabel;

    @FXML
    private Label maintenanceTypeLabel;

    @FXML
    void initialize() {
    }

    @Override
    public void setData(RepairData repair) {
        maintenanceDateLabel.setText(repair.repair_date().format(DATE_FORMAT));
        String otherTitle = repair.title_optional();
        maintenanceTypeLabel.setText(repair.title() == Title.OTHER && otherTitle != null && !otherTitle.isBlank()
                ? otherTitle : repair.title().toString());
    }
}
