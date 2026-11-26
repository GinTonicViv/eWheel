package org.upjs.ewheel.controllers.userAdministration;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.StackPane;

public class UserAdministrationController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private Label currentPage;

    @FXML
    private TextField drivingLicencesTextField;

    @FXML
    private Button filterButton;

    @FXML
    private StackPane nextPageStackPaneBUtton;

    @FXML
    private Label pageCount;

    @FXML
    private StackPane previousPageStackPaneButton;

    @FXML
    private ChoiceBox<?> sortChoiceBox;

    @FXML
    private ChoiceBox<?> userChoiceBox;

    @FXML
    private TextField userSearchTextField;

    @FXML
    private ListView<?> usersListView;

    @FXML
    private ChoiceBox<?> vehicleChoiceBox;

    @FXML
    void onAddNewUser(ActionEvent event) {

    }

    @FXML
    void onNextPage(MouseEvent event) {

    }

    @FXML
    void onPreviousPage(MouseEvent event) {

    }

    @FXML
    void onSearch(MouseEvent event) {

    }

    @FXML
    void onUseFilters(ActionEvent event) {

    }

    @FXML
    void initialize() {
        assert currentPage != null : "fx:id=\"currentPage\" was not injected: check your FXML file 'userAdministration.fxml'.";
        assert drivingLicencesTextField != null : "fx:id=\"drivingLicencesTextField\" was not injected: check your FXML file 'userAdministration.fxml'.";
        assert filterButton != null : "fx:id=\"filterButton\" was not injected: check your FXML file 'userAdministration.fxml'.";
        assert nextPageStackPaneBUtton != null : "fx:id=\"nextPageStackPaneBUtton\" was not injected: check your FXML file 'userAdministration.fxml'.";
        assert pageCount != null : "fx:id=\"pageCount\" was not injected: check your FXML file 'userAdministration.fxml'.";
        assert previousPageStackPaneButton != null : "fx:id=\"previousPageStackPaneButton\" was not injected: check your FXML file 'userAdministration.fxml'.";
        assert sortChoiceBox != null : "fx:id=\"sortChoiceBox\" was not injected: check your FXML file 'userAdministration.fxml'.";
        assert userChoiceBox != null : "fx:id=\"userChoiceBox\" was not injected: check your FXML file 'userAdministration.fxml'.";
        assert userSearchTextField != null : "fx:id=\"userSearchTextField\" was not injected: check your FXML file 'userAdministration.fxml'.";
        assert usersListView != null : "fx:id=\"usersListView\" was not injected: check your FXML file 'userAdministration.fxml'.";
        assert vehicleChoiceBox != null : "fx:id=\"vehicleChoiceBox\" was not injected: check your FXML file 'userAdministration.fxml'.";

    }

}
