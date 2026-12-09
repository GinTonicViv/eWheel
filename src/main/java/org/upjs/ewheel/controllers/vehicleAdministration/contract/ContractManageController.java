package org.upjs.ewheel.controllers.vehicleAdministration.contract;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import org.upjs.ewheel.vehicles.contracts.Contract;
import org.upjs.ewheel.vehicles.contracts.ContractType;

import java.net.URL;
import java.util.ResourceBundle;

public class ContractManageController {

    @FXML
    private TextField PriceTextField;

    @FXML
    private ChoiceBox<ContractType> contractTypeChoiceBox;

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
        //todo
    }

    @FXML
    void initialize() {
        contractTypeChoiceBox.setItems(FXCollections.observableArrayList(ContractType.values()));
        errorMessage.setVisible(false);
    }

    public void setData(Contract contract) {
        //todo
    }
}

