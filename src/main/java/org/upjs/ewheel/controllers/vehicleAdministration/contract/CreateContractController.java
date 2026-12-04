package org.upjs.ewheel.controllers.vehicleAdministration.contract;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.net.URL;
import java.util.ResourceBundle;

public class CreateContractController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private TextField PriceTextField;

    @FXML
    private ChoiceBox<?> contractTypeChoiceBox;

    @FXML
    private DatePicker contractValidFromDatePicker;

    @FXML
    private DatePicker contractValidToDatePicker;

    @FXML
    private Label errorMessage;

    @FXML
    private TextField odometerValueAtPurchaseTextField;

    @FXML
    private TextField odometerValueAtSellTextField;

    @FXML
    private Button saveButton;

    @FXML
    void onSaveContract(ActionEvent event) {

    }

    @FXML
    void initialize() {
        assert PriceTextField != null : "fx:id=\"PriceTextField\" was not injected: check your FXML file 'contract.fxml'.";
        assert contractTypeChoiceBox != null : "fx:id=\"contractTypeChoiceBox\" was not injected: check your FXML file 'contract.fxml'.";
        assert contractValidFromDatePicker != null : "fx:id=\"contractValidFromDatePicker\" was not injected: check your FXML file 'contract.fxml'.";
        assert contractValidToDatePicker != null : "fx:id=\"contractValidToDatePicker\" was not injected: check your FXML file 'contract.fxml'.";
        assert errorMessage != null : "fx:id=\"errorMessage\" was not injected: check your FXML file 'contract.fxml'.";
        assert odometerValueAtPurchaseTextField != null : "fx:id=\"odometerValueAtPurchaseTextField\" was not injected: check your FXML file 'contract.fxml'.";
        assert odometerValueAtSellTextField != null : "fx:id=\"odometerValueAtSellTextField\" was not injected: check your FXML file 'contract.fxml'.";
        assert saveButton != null : "fx:id=\"saveButton\" was not injected: check your FXML file 'contract.fxml'.";

    }

}
