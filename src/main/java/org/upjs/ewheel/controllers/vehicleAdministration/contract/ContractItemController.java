package org.upjs.ewheel.controllers.vehicleAdministration.contract;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import org.upjs.ewheel.cells.CellDataController;
import org.upjs.ewheel.vehicles.contracts.Contract;

import java.net.URL;
import java.time.format.DateTimeFormatter;
import java.util.ResourceBundle;

public class ContractItemController implements CellDataController<Contract> {

    private final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    @FXML
    private Label contractNumberLbael;

    @FXML
    private Label contractStartDateLabel;

    @FXML
    private Label contractTypeLabel;

    @FXML
    void initialize() {
    }

    @Override
    public void setData(Contract contract) {
        contractNumberLbael.setText(contract.contract_number());
        contractStartDateLabel.setText(contract.start_date().format(DATE_FORMAT));
        contractTypeLabel.setText(contract.contract_type().toString());
    }
}

