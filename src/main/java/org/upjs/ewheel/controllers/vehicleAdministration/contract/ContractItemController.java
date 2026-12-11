package org.upjs.ewheel.controllers.vehicleAdministration.contract;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import org.upjs.ewheel.cells.CellDataController;
import org.upjs.ewheel.vehicles.contracts.Contract;
import org.upjs.ewheel.vehicles.contracts.ContractData;

import java.net.URL;
import java.time.format.DateTimeFormatter;
import java.util.ResourceBundle;

public class ContractItemController implements CellDataController<ContractData> {

    private final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    @FXML
    private Label contractNumberLabel;

    @FXML
    private Label contractStartDateLabel;

    @FXML
    private Label contractTypeLabel;

    @FXML
    void initialize() {
    }

    @Override
    public void setData(ContractData contractData) {
        contractNumberLabel.setText(contractData.contract_number());
        contractStartDateLabel.setText(contractData.start_date().format(DATE_FORMAT));
        contractTypeLabel.setText(contractData.contractType().toString());
    }
}

