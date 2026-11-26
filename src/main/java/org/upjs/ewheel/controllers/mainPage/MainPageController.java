package org.upjs.ewheel.controllers.mainPage;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;

/// new and final version of main page controller, functionality form old
/// controller is not implemented
/// mainpage.fxml controller need to be changed to this one (currently linked to old version)
public class MainPageController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private StackPane contentStackPane;

    @FXML
    private Label currentSceneLabel;

    @FXML
    private StackPane dashboardButton;

    @FXML
    private HBox dashboardNavButton;

    @FXML
    private Label fullNameLabel;

    @FXML
    private HBox menuBar;

    @FXML
    private HBox tripAprovalNavButton;

    @FXML
    private StackPane tripsApprovalsButton;

    @FXML
    private StackPane tripsBookButton;

    @FXML
    private HBox tripsBookNavButton;

    @FXML
    private StackPane userAdministrationButton;

    @FXML
    private ImageView userAvatarImage;

    @FXML
    private StackPane userIcon;

    @FXML
    private StackPane vehicleAdministrationButton;

    @FXML
    private HBox vehicleAdministrationNavButton;

    @FXML
    void onDashBoard(MouseEvent event) {

    }

    @FXML
    void onTripApprovals(MouseEvent event) {

    }

    @FXML
    void onTripsBook(MouseEvent event) {

    }

    @FXML
    void onUserAdministration(MouseEvent event) {

    }

    @FXML
    void onVehicleAdministration(MouseEvent event) {

    }

    @FXML
    void showDashboard(MouseEvent event) {

    }

    @FXML
    void showTripApproval(MouseEvent event) {

    }

    @FXML
    void showTripsBook(MouseEvent event) {

    }

    @FXML
    void showVehicleAdministration(MouseEvent event) {

    }

    @FXML
    void initialize() {
        assert contentStackPane != null : "fx:id=\"contentStackPane\" was not injected: check your FXML file 'mainPage.fxml'.";
        assert currentSceneLabel != null : "fx:id=\"currentSceneLabel\" was not injected: check your FXML file 'mainPage.fxml'.";
        assert dashboardButton != null : "fx:id=\"dashboardButton\" was not injected: check your FXML file 'mainPage.fxml'.";
        assert dashboardNavButton != null : "fx:id=\"dashboardNavButton\" was not injected: check your FXML file 'mainPage.fxml'.";
        assert fullNameLabel != null : "fx:id=\"fullNameLabel\" was not injected: check your FXML file 'mainPage.fxml'.";
        assert menuBar != null : "fx:id=\"menuBar\" was not injected: check your FXML file 'mainPage.fxml'.";
        assert tripAprovalNavButton != null : "fx:id=\"tripAprovalNavButton\" was not injected: check your FXML file 'mainPage.fxml'.";
        assert tripsApprovalsButton != null : "fx:id=\"tripsApprovalsButton\" was not injected: check your FXML file 'mainPage.fxml'.";
        assert tripsBookButton != null : "fx:id=\"tripsBookButton\" was not injected: check your FXML file 'mainPage.fxml'.";
        assert tripsBookNavButton != null : "fx:id=\"tripsBookNavButton\" was not injected: check your FXML file 'mainPage.fxml'.";
        assert userAdministrationButton != null : "fx:id=\"userAdministrationButton\" was not injected: check your FXML file 'mainPage.fxml'.";
        assert userAvatarImage != null : "fx:id=\"userAvatarImage\" was not injected: check your FXML file 'mainPage.fxml'.";
        assert userIcon != null : "fx:id=\"userIcon\" was not injected: check your FXML file 'mainPage.fxml'.";
        assert vehicleAdministrationButton != null : "fx:id=\"vehicleAdministrationButton\" was not injected: check your FXML file 'mainPage.fxml'.";
        assert vehicleAdministrationNavButton != null : "fx:id=\"vehicleAdministrationNavButton\" was not injected: check your FXML file 'mainPage.fxml'.";

    }

}
