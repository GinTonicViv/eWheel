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

public class VehicleCreateController {

    @FXML
    private SVGPath addMaintenanceButton;

    @FXML
    private StackPane addNewContractButton;

    @FXML
    private ListView<?> contractListView;

    @FXML
    private TextField currentKm;

    @FXML
    private Label errorMessage;

    @FXML
    private Label lastOilChnage;

    @FXML
    private Label lastSTK;

    @FXML
    private TextField licencePlateTextField;

    @FXML
    private ListView<?> maintenanceListView;

    @FXML
    private Label nextOilChangeKm;

    @FXML
    private Label nextOilChnageDate;

    @FXML
    private Label sceneLabel;

    @FXML
    private TextField vehicleCategoryTextField;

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
    }

}

