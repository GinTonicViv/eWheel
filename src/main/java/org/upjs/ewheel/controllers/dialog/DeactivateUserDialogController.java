package org.upjs.ewheel.controllers.dialog;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class DeactivateUserDialogController {

    @FXML
    private Label userFullNameLabel;

    private boolean confirmed;

    public void setUserFullName(String fullName) {
        userFullNameLabel.setText(fullName);
    }

    public boolean isConfirmed() {
        return confirmed;
    }

    @FXML
    void onCancelDeactivation() {
        close();
    }

    @FXML
    void onDeactivateUser() {
        confirmed = true;
        close();
    }

    private void close() {
        ((Stage) userFullNameLabel.getScene().getWindow()).close();
    }
}
