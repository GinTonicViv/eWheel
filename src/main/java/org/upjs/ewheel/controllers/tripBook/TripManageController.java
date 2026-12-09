package org.upjs.ewheel.controllers.tripBook;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;
import org.upjs.ewheel.FieldCheckerUtil;
import org.upjs.ewheel.controllers.tripApproval.TripAction;
import org.upjs.ewheel.trips.TripData;
import org.upjs.ewheel.trips.addresses.Address;

import java.time.LocalDateTime;
import java.util.List;

public class TripManageController {
    @FXML
    public VBox root;

    @FXML
    private Button saveButton;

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
        //TODO
        //  Ak je uzivatel najdeny place toho uzivatela do userChoiceBoxu
    }

    @FXML
    void onSaveRequest(ActionEvent event) {
        checkRequiredFields();

        //TODO
        //  handle saveRequest
    }

    @FXML
    void initialize() {
        errorMessage.setVisible(false);
    }

    // Upon detial open trip status will determine what happens
    public void setData(TripData tripData, TripAction tripAction) {
        switch (tripAction) {
            case READ -> {
                sceneLabel.setText(switch (tripData.status()) {
                    case APPROVED -> "Prehľad povoleného výjazdu";
                    case DENIED -> "Prehľad zrušeného výjazdu";
                    case PENDING -> "Prehľad výjazdu čakajúceho na schválenie";
                });
                fillData(tripData);
                deactivateFields(0.8);
                saveButton.setDisable(true);
                saveButton.setVisible(false);
            }
            case EDIT -> {
                sceneLabel.setText("Úprava výjazdu");
                fillData(tripData);
                saveButton.setText("Uložiť zmeny");
            }
        }
    }

    // helper method for filling out form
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

    // group field deactivation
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

    void checkRequiredFields() {
        FieldCheckerUtil fieldChecker = new FieldCheckerUtil();
        //required fields
        var firstMissing = List.<Control>of(
                userChoiceBox,
                datefFomDatePicker,
                hoursFrom,
                minutesFrom,
                dateToDatePicker,
                hoursTo,
                minutesTo,
                carModelChoiceBox,
                fromStreetTextField,
                fromCityTextField,
                fromNumberTextField,
                fromPocstalCodeTextField,
                toStreetTextField,
                toNumberTextField,
                toCityTextField,
                toPostalCodeTextField,
                tripReasonTextArea
        ).stream().filter(fieldChecker::isMissing).findFirst();

        //ak najdeme missing field dame nan focus
        if (firstMissing.isPresent()) {
            errorMessage.setText("Vyplňte všetky povinné polia (označené *).");
            errorMessage.setVisible(true);
            firstMissing.get().requestFocus();
        }
    }
}

