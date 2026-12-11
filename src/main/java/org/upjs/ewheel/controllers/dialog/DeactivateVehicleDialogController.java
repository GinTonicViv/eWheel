package org.upjs.ewheel.controllers.dialog;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class DeactivateVehicleDialogController {

    @FXML
    private Label vehicleModelLabel;

    private boolean confirmed;

    public void setVehicleModel(String vehicleModel) {
        vehicleModelLabel.setText(vehicleModel);
    }

    public boolean isConfirmed() {
        return confirmed;
    }

    @FXML
    void onCancelDeactivation() {
        ((Stage) vehicleModelLabel.getScene().getWindow()).close();
    }

    @FXML
    void onConfirmDeactivation() {
        confirmed = true;
        ((Stage) vehicleModelLabel.getScene().getWindow()).close();
    }
}
