package org.upjs.ewheel.controllers.vehicleAdministration.maintenance;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

import java.net.URL;
import java.util.ResourceBundle;

public class MaintenanceItemController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private Label maintenanceDateLabel;

    @FXML
    private Label maintenanceTypeLabel;

    @FXML
    void initialize() {
        assert maintenanceDateLabel != null : "fx:id=\"maintenanceDateLabel\" was not injected: check your FXML file 'maintenanceItem.fxml'.";
        assert maintenanceTypeLabel != null : "fx:id=\"maintenanceTypeLabel\" was not injected: check your FXML file 'maintenanceItem.fxml'.";

    }

}
