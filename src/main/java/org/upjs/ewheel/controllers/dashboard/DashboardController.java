package org.upjs.ewheel.controllers.dashboard;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.chart.ScatterChart;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.shape.SVGPath;
import javafx.scene.text.Text;

/// UPDATED, AND FINAL, VERSION OF DASHBOARD CONTROLLER
/// dashboard.fxml is connected with old dashboard controller
/// controller IN dashboard.fxml FILE NEEDS TO BE UPDATED TOO

public class DashboardController {
        @FXML
        private ResourceBundle resources;

        @FXML
        private URL location;

        @FXML
        private Text categoryData;

        @FXML
        private Text categoryLabel;

        @FXML
        private Text isActiveData;

        @FXML
        private Text isActiveLabel;

        @FXML
        private Text kilometersData;

        @FXML
        private Text kilometersLabel;

        @FXML
        private Text numberTripsData;

        @FXML
        private Text numberTripsLabel;

        @FXML
        private ListView<?> recentTripsListView;

        @FXML
        private SVGPath searchButton;

        @FXML
        private ScatterChart<?, ?> tripsScatterChart;

        @FXML
        private TextField userSearchTextField;

        @FXML
        private ChoiceBox<?> vehicleModelChoiceBox;

        @FXML
        void addNewTrip(ActionEvent event) {

        }

        @FXML
        void onSearchUser(MouseEvent event) {

        }

        @FXML
        void initialize() {
            assert categoryData != null : "fx:id=\"categoryData\" was not injected: check your FXML file 'dashboard.fxml'.";
            assert categoryLabel != null : "fx:id=\"categoryLabel\" was not injected: check your FXML file 'dashboard.fxml'.";
            assert isActiveData != null : "fx:id=\"isActiveData\" was not injected: check your FXML file 'dashboard.fxml'.";
            assert isActiveLabel != null : "fx:id=\"isActiveLabel\" was not injected: check your FXML file 'dashboard.fxml'.";
            assert kilometersData != null : "fx:id=\"kilometersData\" was not injected: check your FXML file 'dashboard.fxml'.";
            assert kilometersLabel != null : "fx:id=\"kilometersLabel\" was not injected: check your FXML file 'dashboard.fxml'.";
            assert numberTripsData != null : "fx:id=\"numberTripsData\" was not injected: check your FXML file 'dashboard.fxml'.";
            assert numberTripsLabel != null : "fx:id=\"numberTripsLabel\" was not injected: check your FXML file 'dashboard.fxml'.";
            assert recentTripsListView != null : "fx:id=\"recentTripsListView\" was not injected: check your FXML file 'dashboard.fxml'.";
            assert searchButton != null : "fx:id=\"searchButton\" was not injected: check your FXML file 'dashboard.fxml'.";
            assert tripsScatterChart != null : "fx:id=\"tripsScatterChart\" was not injected: check your FXML file 'dashboard.fxml'.";
            assert userSearchTextField != null : "fx:id=\"userSearchTextField\" was not injected: check your FXML file 'dashboard.fxml'.";
            assert vehicleModelChoiceBox != null : "fx:id=\"vehicleModelChoiceBox\" was not injected: check your FXML file 'dashboard.fxml'.";

        }

}
