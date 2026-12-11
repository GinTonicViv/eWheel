package org.upjs.ewheel.controllers.dialog;

import javafx.fxml.FXML;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class TripCreateCancelDialogController {

    @FXML
    private BorderPane root;

    private boolean confirmed;

    public boolean isConfirmed() {
        return confirmed;
    }

    @FXML
    void onCancelCreation() {
        confirmed = true;
        close();
    }

    @FXML
    void onContinueCreating() {
        close();
    }

    private void close() {
        ((Stage) root.getScene().getWindow()).close();
    }
}
