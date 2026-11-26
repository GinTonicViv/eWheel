package org.upjs.ewheel.controllers.vehicleAdministration;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.StackPane;

public class VehicleAdministrationController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private Label currentPage;

    @FXML
    private StackPane nextPageStackPaneBUtton;

    @FXML
    private ChoiceBox<?> ownershipChoiceBox;

    @FXML
    private Label pageCount;

    @FXML
    private StackPane previousPageStackPaneButton;

    @FXML
    private ChoiceBox<?> sortChoiceBox;

    @FXML
    private ChoiceBox<?> userChoiceBox;

    @FXML
    private ListView<?> vehicleListView;

    @FXML
    private TextField vehicleSearchTextField;

    @FXML
    void addNewVehicle(ActionEvent event) {

    }

    @FXML
    void onNextPage(MouseEvent event) {

    }

    @FXML
    void onPreviousPage(MouseEvent event) {

    }

    @FXML
    void initialize() {
        assert currentPage != null : "fx:id=\"currentPage\" was not injected: check your FXML file 'vehicleAdministration.fxml'.";
        assert nextPageStackPaneBUtton != null : "fx:id=\"nextPageStackPaneBUtton\" was not injected: check your FXML file 'vehicleAdministration.fxml'.";
        assert ownershipChoiceBox != null : "fx:id=\"ownershipChoiceBox\" was not injected: check your FXML file 'vehicleAdministration.fxml'.";
        assert pageCount != null : "fx:id=\"pageCount\" was not injected: check your FXML file 'vehicleAdministration.fxml'.";
        assert previousPageStackPaneButton != null : "fx:id=\"previousPageStackPaneButton\" was not injected: check your FXML file 'vehicleAdministration.fxml'.";
        assert sortChoiceBox != null : "fx:id=\"sortChoiceBox\" was not injected: check your FXML file 'vehicleAdministration.fxml'.";
        assert userChoiceBox != null : "fx:id=\"userChoiceBox\" was not injected: check your FXML file 'vehicleAdministration.fxml'.";
        assert vehicleListView != null : "fx:id=\"vehicleListView\" was not injected: check your FXML file 'vehicleAdministration.fxml'.";
        assert vehicleSearchTextField != null : "fx:id=\"vehicleSearchTextField\" was not injected: check your FXML file 'vehicleAdministration.fxml'.";

    }

}
