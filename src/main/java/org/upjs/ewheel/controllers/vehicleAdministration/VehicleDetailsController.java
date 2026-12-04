package org.upjs.ewheel.controllers.vehicleAdministration;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.StackPane;
import javafx.scene.shape.SVGPath;

import java.net.URL;
import java.util.ResourceBundle;

/// fxml to this controller has a tab pane which also has Contracts and Maintenances, needs to be discussed
public class VehicleDetailsController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private SVGPath addMaintenanceButton;

    @FXML
    private StackPane addNewContractButton;

    @FXML
    private ListView<?> contractListView;

    @FXML
    private CheckBox isActiveCheckBox;

    @FXML
    private TextField licencePlateTextField;

    @FXML
    private ListView<?> maintenanceListView;

    @FXML
    private Label errorMessage;

    @FXML
    private TextField vehicleCategoryTextField;

    @FXML
    private Label vehicleModelLabel;

    @FXML
    private TextField vehicleModelTextField;

    @FXML
    void deactivateVehicle(ActionEvent event) {

    }

    @FXML
    void onAddNewContract(MouseEvent event) {

    }

    @FXML
    void onAddNewMaintenance(MouseEvent event) {

    }

    @FXML
    void onAddVehicle(ActionEvent event) {

    }

    @FXML
    void initialize() {
        assert addMaintenanceButton != null : "fx:id=\"addMaintenanceButton\" was not injected: check your FXML file 'vehicleDetails.fxml'.";
        assert addNewContractButton != null : "fx:id=\"addNewContractButton\" was not injected: check your FXML file 'vehicleDetails.fxml'.";
        assert contractListView != null : "fx:id=\"contractListView\" was not injected: check your FXML file 'vehicleDetails.fxml'.";
        assert isActiveCheckBox != null : "fx:id=\"isActiveCheckBox\" was not injected: check your FXML file 'vehicleDetails.fxml'.";
        assert licencePlateTextField != null : "fx:id=\"licencePlateTextField\" was not injected: check your FXML file 'vehicleDetails.fxml'.";
        assert maintenanceListView != null : "fx:id=\"maintenanceListView\" was not injected: check your FXML file 'vehicleDetails.fxml'.";
        assert errorMessage != null : "fx:id=\"v_ErrorMessage\" was not injected: check your FXML file 'vehicleDetails.fxml'.";
        assert vehicleCategoryTextField != null : "fx:id=\"vehicleCategoryTextField\" was not injected: check your FXML file 'vehicleDetails.fxml'.";
        assert vehicleModelLabel != null : "fx:id=\"vehicleModelLabel\" was not injected: check your FXML file 'vehicleDetails.fxml'.";
        assert vehicleModelTextField != null : "fx:id=\"vehicleModelTextField\" was not injected: check your FXML file 'vehicleDetails.fxml'.";

    }

}

