package org.upjs.ewheel.controllers.vehicleAdministration;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

import java.net.URL;
import java.util.ResourceBundle;

public class VehicleItemController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private Label inUseLabel;

    @FXML
    private Label isOnTripLabel;

    @FXML
    private Label nextOilChangeNumberDateLabel;

    @FXML
    private Label nextStkDateLabel;

    @FXML
    private Label odometerLabel;

    @FXML
    private Label vehicleModelLabel;

    @FXML
    void initialize() {
        assert inUseLabel != null : "fx:id=\"inUseLabel\" was not injected: check your FXML file 'vehicleItem.fxml'.";
        assert isOnTripLabel != null : "fx:id=\"isOnTripLabel\" was not injected: check your FXML file 'vehicleItem.fxml'.";
        assert nextOilChangeNumberDateLabel != null : "fx:id=\"nextOilChangeNumberDateLabel\" was not injected: check your FXML file 'vehicleItem.fxml'.";
        assert nextStkDateLabel != null : "fx:id=\"nextStkDateLabel\" was not injected: check your FXML file 'vehicleItem.fxml'.";
        assert odometerLabel != null : "fx:id=\"odometerLabel\" was not injected: check your FXML file 'vehicleItem.fxml'.";
        assert vehicleModelLabel != null : "fx:id=\"vehicleModelLabel\" was not injected: check your FXML file 'vehicleItem.fxml'.";

    }

}
