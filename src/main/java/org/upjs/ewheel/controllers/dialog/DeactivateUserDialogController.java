package org.upjs.ewheel.controllers.dialog;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

import java.net.URL;
import java.util.ResourceBundle;

public class DeactivateUserDialogController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private Label userFullNameLabel;

    @FXML
    void onCancelDeactivation(ActionEvent event) {

    }

    @FXML
    void onDeactivateUser(ActionEvent event) {

    }

    @FXML
    void initialize() {
        assert userFullNameLabel != null : "fx:id=\"userFullNameLabel\" was not injected: check your FXML file 'delete-user-dialog.fxml'.";

    }

}

