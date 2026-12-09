package org.upjs.ewheel.controllers.vehicleAdministration.maintenance;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import org.upjs.ewheel.vehicles.repairs.Repair;

import java.net.URL;
import java.util.ResourceBundle;

public class MaintenanceManageController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private TextArea descriptionTextArea;

    @FXML
    private Label errorMessage;

    @FXML
    private ChoiceBox<?> maintenanceChoiceBox;

    @FXML
    private TextField otherMaintenanceTextField;

    @FXML
    void onSaveMaintenance(ActionEvent event) {

    }

    @FXML
    void initialize() {
        assert descriptionTextArea != null : "fx:id=\"descriptionTextArea\" was not injected: check your FXML file 'maintenanceDetails.fxml'.";
        assert errorMessage != null : "fx:id=\"errorMessage\" was not injected: check your FXML file 'maintenanceDetails.fxml'.";
        assert maintenanceChoiceBox != null : "fx:id=\"maintenanceChoiceBox\" was not injected: check your FXML file 'maintenanceDetails.fxml'.";
        assert otherMaintenanceTextField != null : "fx:id=\"otherMaintenanceTextField\" was not injected: check your FXML file 'maintenanceDetails.fxml'.";

    }

    public void setData(Repair repair) {

    }
}

