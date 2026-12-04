package org.upjs.ewheel.controllers.dialog;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

import java.net.URL;
import java.util.ResourceBundle;

public class DeactivateVehicleDialogController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private Label vehicleModelLabel;

    @FXML
    void onCancelDeactivation(ActionEvent event) {

    }

    @FXML
    void onDectivateVehicle(ActionEvent event) {

    }

    @FXML
    void initialize() {
        assert vehicleModelLabel != null : "fx:id=\"vehicleModelLabel\" was not injected: check your FXML file 'delete-vehicle-dialog.fxml'.";

    }

}

