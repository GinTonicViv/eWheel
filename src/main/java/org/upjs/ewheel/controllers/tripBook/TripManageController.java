package org.upjs.ewheel.controllers.tripBook;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;
import org.upjs.ewheel.DaoFactory;
import org.upjs.ewheel.controllers.tripApproval.TripAction;
import org.upjs.ewheel.trips.TripData;
import org.upjs.ewheel.trips.addresses.Address;
import org.upjs.ewheel.users.Role;
import org.upjs.ewheel.users.UsersDao;

import java.net.URL;
import java.time.LocalDateTime;
import java.util.ResourceBundle;

public class TripManageController {

    private final UsersDao userDao = DaoFactory.INSTANCE.getUsersDao();

    @FXML
    public VBox root;

    @FXML
    private Button saveButton;

    private String state;
    @FXML
    private ResourceBundle resources;
    @FXML
    private URL location;
    @FXML
    private ChoiceBox<String> carModelChoiceBox;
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
    private ChoiceBox<String> userChoiceBox;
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
        assert carModelChoiceBox != null : "fx:id=\"carModelChoiceBox\" was not injected: check your FXML file 'trip.fxml'.";
        assert dateToDatePicker != null : "fx:id=\"dateToDatePicker\" was not injected: check your FXML file 'trip.fxml'.";
        assert datefFomDatePicker != null : "fx:id=\"datefFomDatePicker\" was not injected: check your FXML file 'trip.fxml'.";
        assert errorMessage != null : "fx:id=\"errorMessage\" was not injected: check your FXML file 'trip.fxml'.";
        assert fromCityTextField != null : "fx:id=\"fromCityTextField\" was not injected: check your FXML file 'trip.fxml'.";
        assert fromNumberTextField != null : "fx:id=\"fromNumberTextField\" was not injected: check your FXML file 'trip.fxml'.";
        assert fromPocstalCodeTextField != null : "fx:id=\"fromPocstalCodeTextField\" was not injected: check your FXML file 'trip.fxml'.";
        assert fromStreetTextField != null : "fx:id=\"fromStreetTextField\" was not injected: check your FXML file 'trip.fxml'.";
        assert hoursFrom != null : "fx:id=\"hoursFrom\" was not injected: check your FXML file 'trip.fxml'.";
        assert hoursTo != null : "fx:id=\"hoursTo\" was not injected: check your FXML file 'trip.fxml'.";
        assert minutesFrom != null : "fx:id=\"minutesFrom\" was not injected: check your FXML file 'trip.fxml'.";
        assert minutesTo != null : "fx:id=\"minutesTo\" was not injected: check your FXML file 'trip.fxml'.";
        assert sceneLabel != null : "fx:id=\"sceneLabel\" was not injected: check your FXML file 'trip.fxml'.";
        assert toCityTextField != null : "fx:id=\"toCityTextField\" was not injected: check your FXML file 'trip.fxml'.";
        assert toNumberTextField != null : "fx:id=\"toNumberTextField\" was not injected: check your FXML file 'trip.fxml'.";
        assert toPostalCodeTextField != null : "fx:id=\"toPostalCodeTextField\" was not injected: check your FXML file 'trip.fxml'.";
        assert toStreetTextField != null : "fx:id=\"toStreetTextField\" was not injected: check your FXML file 'trip.fxml'.";
        assert tripReasonTextArea != null : "fx:id=\"tripReasonTextArea\" was not injected: check your FXML file 'trip.fxml'.";
        assert userChoiceBox != null : "fx:id=\"userChoiceBox\" was not injected: check your FXML file 'trip.fxml'.";
        assert userSearchTextField != null : "fx:id=\"userSearchTextField\" was not injected: check your FXML file 'trip.fxml'.";

        errorMessage.setVisible(false);
    }

    public void setData(TripData tripData) {
        switch (tripData.status()) {
            case approved -> {
                sceneLabel.setText("Prehľad povoleného výjazdu");
                fillData(tripData);
                deactivateFields(0.8);
                saveButton.setDisable(true);
                saveButton.setVisible(false);
            }
            case denied -> {
                sceneLabel.setText("Prehľad zrušeného výjazdu");
                fillData(tripData);
                deactivateFields(0.8);
                saveButton.setDisable(true);
                saveButton.setVisible(false);
            }
            case pending -> {
                sceneLabel.setText("Úprava výjazdu");
                fillData(tripData);
            }
        }
    }


    void fillData(TripData tripData) {
        userChoiceBox.setValue(tripData.userFullName());
        userSearchTextField.setText(tripData.userFullName());

        LocalDateTime from = tripData.startDate();
        LocalDateTime to = tripData.endDate();

        datefFomDatePicker.setValue(from.toLocalDate());
        hoursFrom.setText(String.valueOf(from.getHour()));
        minutesFrom.setText(String.valueOf(from.getMinute()));

        dateToDatePicker.setValue(tripData.endDate().toLocalDate());
        hoursTo.setText(String.valueOf(to.getHour()));
        minutesTo.setText(String.valueOf(to.getMinute()));

        carModelChoiceBox.setValue(tripData.vehicleName());

        Address start = tripData.startAddress();
        Address dest = tripData.destinationAddress();

        fromStreetTextField.setText(start.street());
        fromNumberTextField.setText(start.number());
        fromCityTextField.setText(start.city());
        fromPocstalCodeTextField.setText(start.zip());

        toStreetTextField.setText(dest.street());
        toNumberTextField.setText(dest.number());
        toCityTextField.setText(dest.city());
        toPostalCodeTextField.setText(dest.zip());

        tripReasonTextArea.setText(tripData.note());
    }

    void deactivateFields(double opacityVal) {
        userChoiceBox.setDisable(true);
        userChoiceBox.setStyle("-fx-opacity: " + opacityVal);

        userSearchTextField.setDisable(true);
        userSearchTextField.setStyle("-fx-opacity: "+ opacityVal);

        // DATE FROM
        datefFomDatePicker.setDisable(true);
        datefFomDatePicker.setStyle("-fx-opacity: "+ opacityVal);
        hoursFrom.setDisable(true);
        hoursFrom.setStyle("-fx-opacity: "+ opacityVal);
        minutesFrom.setDisable(true);
        minutesFrom.setStyle("-fx-opacity: "+ opacityVal);

        //DATE TO
        dateToDatePicker.setDisable(true);
        dateToDatePicker.setStyle("-fx-opacity: "+ opacityVal);
        hoursTo.setDisable(true);
        hoursTo.setStyle("-fx-opacity: "+ opacityVal);
        minutesTo.setDisable(true);
        minutesTo.setStyle("-fx-opacity: "+ opacityVal);

        carModelChoiceBox.setDisable(true);
        carModelChoiceBox.setStyle("-fx-opacity: "+ opacityVal);

        // ADDRESS START
        fromStreetTextField.setDisable(true);
        fromNumberTextField.setDisable(true);
        fromCityTextField.setDisable(true);
        fromPocstalCodeTextField.setDisable(true);

        fromStreetTextField.setStyle("-fx-opacity: "+ opacityVal);
        fromNumberTextField.setStyle("-fx-opacity: "+ opacityVal);
        fromCityTextField.setStyle("-fx-opacity: "+ opacityVal);
        fromPocstalCodeTextField.setStyle("-fx-opacity: "+ opacityVal);

        // ADDRESS DEST
        toStreetTextField.setDisable(true);
        toNumberTextField.setDisable(true);
        toCityTextField.setDisable(true);
        toPostalCodeTextField.setDisable(true);

        toStreetTextField.setStyle("-fx-opacity: "+ opacityVal);
        toNumberTextField.setStyle("-fx-opacity: "+ opacityVal);
        toCityTextField.setStyle("-fx-opacity: "+ opacityVal);
        toPostalCodeTextField.setStyle("-fx-opacity: "+ opacityVal);

        tripReasonTextArea.setDisable(true);
        tripReasonTextArea.setStyle("-fx-opacity: " + opacityVal);
    }

}

