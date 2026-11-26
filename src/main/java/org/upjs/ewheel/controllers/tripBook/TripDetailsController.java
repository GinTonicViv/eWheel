package org.upjs.ewheel.controllers.tripBook;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;

public class TripDetailsController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private ChoiceBox<?> carModelChoiceBox;

    @FXML
    private DatePicker dateToDatePicker;

    @FXML
    private DatePicker datefFomDatePicker;

    @FXML
    private Label errorMessage;

    @FXML
    private TextField fromCityTextField;

    @FXML
    private TextField fromNumberTextField;

    @FXML
    private TextField fromPocstalCodeTextField;

    @FXML
    private TextField fromStreetTextField;

    @FXML
    private TextField hoursFrom;

    @FXML
    private TextField hoursTo;

    @FXML
    private TextField minutesFrom;

    @FXML
    private TextField minutesTo;

    @FXML
    private Label sceneLabel;

    @FXML
    private TextField toCityTextField;

    @FXML
    private TextField toNumberTextField;

    @FXML
    private TextField toPostalCodeTextField;

    @FXML
    private TextField toStreetTextField;

    @FXML
    private TextArea tripReasonTextArea;

    @FXML
    private ChoiceBox<?> userChoiceBox;

    @FXML
    private TextField userSearchTextField;

    @FXML
    void onSearch(MouseEvent event) {

    }

    @FXML
    void placeRequest(ActionEvent event) {

    }

    @FXML
    void initialize() {
        assert carModelChoiceBox != null : "fx:id=\"carModelChoiceBox\" was not injected: check your FXML file 'tripDetails.fxml'.";
        assert dateToDatePicker != null : "fx:id=\"dateToDatePicker\" was not injected: check your FXML file 'tripDetails.fxml'.";
        assert datefFomDatePicker != null : "fx:id=\"datefFomDatePicker\" was not injected: check your FXML file 'tripDetails.fxml'.";
        assert errorMessage != null : "fx:id=\"errorMessage\" was not injected: check your FXML file 'tripDetails.fxml'.";
        assert fromCityTextField != null : "fx:id=\"fromCityTextField\" was not injected: check your FXML file 'tripDetails.fxml'.";
        assert fromNumberTextField != null : "fx:id=\"fromNumberTextField\" was not injected: check your FXML file 'tripDetails.fxml'.";
        assert fromPocstalCodeTextField != null : "fx:id=\"fromPocstalCodeTextField\" was not injected: check your FXML file 'tripDetails.fxml'.";
        assert fromStreetTextField != null : "fx:id=\"fromStreetTextField\" was not injected: check your FXML file 'tripDetails.fxml'.";
        assert hoursFrom != null : "fx:id=\"hoursFrom\" was not injected: check your FXML file 'tripDetails.fxml'.";
        assert hoursTo != null : "fx:id=\"hoursTo\" was not injected: check your FXML file 'tripDetails.fxml'.";
        assert minutesFrom != null : "fx:id=\"minutesFrom\" was not injected: check your FXML file 'tripDetails.fxml'.";
        assert minutesTo != null : "fx:id=\"minutesTo\" was not injected: check your FXML file 'tripDetails.fxml'.";
        assert sceneLabel != null : "fx:id=\"sceneLabel\" was not injected: check your FXML file 'tripDetails.fxml'.";
        assert toCityTextField != null : "fx:id=\"toCityTextField\" was not injected: check your FXML file 'tripDetails.fxml'.";
        assert toNumberTextField != null : "fx:id=\"toNumberTextField\" was not injected: check your FXML file 'tripDetails.fxml'.";
        assert toPostalCodeTextField != null : "fx:id=\"toPostalCodeTextField\" was not injected: check your FXML file 'tripDetails.fxml'.";
        assert toStreetTextField != null : "fx:id=\"toStreetTextField\" was not injected: check your FXML file 'tripDetails.fxml'.";
        assert tripReasonTextArea != null : "fx:id=\"tripReasonTextArea\" was not injected: check your FXML file 'tripDetails.fxml'.";
        assert userChoiceBox != null : "fx:id=\"userChoiceBox\" was not injected: check your FXML file 'tripDetails.fxml'.";
        assert userSearchTextField != null : "fx:id=\"userSearchTextField\" was not injected: check your FXML file 'tripDetails.fxml'.";

    }

}

