package org.upjs.ewheel.controllers.vehicleAdministration.contract;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

import java.net.URL;
import java.util.ResourceBundle;

public class ContractItemController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private Label contractNumberLbael;

    @FXML
    private Label contractStartDateLabel;

    @FXML
    private Label contractTypeLabel;

    @FXML
    void initialize() {
        assert contractNumberLbael != null : "fx:id=\"contractNumberLbael\" was not injected: check your FXML file 'contractItem.fxml'.";
        assert contractStartDateLabel != null : "fx:id=\"contractStartDateLabel\" was not injected: check your FXML file 'contractItem.fxml'.";
        assert contractTypeLabel != null : "fx:id=\"contractTypeLabel\" was not injected: check your FXML file 'contractItem.fxml'.";

    }

}

