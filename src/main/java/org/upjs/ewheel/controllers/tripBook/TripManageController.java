package org.upjs.ewheel.controllers.tripBook;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import org.upjs.ewheel.FieldUtil;
import org.upjs.ewheel.controllers.dialog.TripCreateCancelDialogController;
import org.upjs.ewheel.controllers.tripApproval.TripAction;
import org.upjs.ewheel.trips.TripData;
import org.upjs.ewheel.trips.addresses.Address;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

public class TripManageController {
    @FXML
    public VBox root;

    @FXML
    private Button saveButton;

    @FXML
    private Button cancelTripButton;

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

    public void confirmBeforeClosing(Stage tripWindow) {
        tripWindow.setOnCloseRequest(event -> {
            event.consume();
            onCancelTrip();
        });
    }

    @FXML
    void onCancelTrip() {
        Stage tripWindow = (Stage) root.getScene().getWindow();
        try {
            var loader = new FXMLLoader(getClass().getResource(
                    "/org/upjs/ewheel/view/dialogs/cancel-trip-creation-dialog.fxml"));
            Parent confirmationRoot = loader.load();
            TripCreateCancelDialogController controller = loader.getController();

            Stage dialog = new Stage();
            dialog.initOwner(tripWindow);
            dialog.initModality(Modality.APPLICATION_MODAL);
            dialog.setAlwaysOnTop(true);
            dialog.setResizable(false);
            dialog.setTitle("Zrušiť vytváranie výjazdu");
            dialog.setScene(new Scene(confirmationRoot));
            dialog.showAndWait();
            if (controller.isConfirmed()) {
                tripWindow.close();
            }
        } catch (IOException e) {
            errorMessage.setText("Potvrdenie zrušenia sa nepodarilo otvoriť.");
            errorMessage.setVisible(true);
        }
    }

    // Upon detial open trip status will determine what happens
    public void setData(TripData tripData, TripAction tripAction) {
        FieldUtil.setAvailable(tripAction == TripAction.CREATE, cancelTripButton);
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

    void deactivateFields(double opacityVal) {
        FieldUtil.setDisabled(true, opacityVal, userChoiceBox, userSearchTextField,
                datefFomDatePicker, hoursFrom, minutesFrom, dateToDatePicker, hoursTo, minutesTo,
                carModelChoiceBox, fromStreetTextField, fromNumberTextField, fromCityTextField,
                fromPocstalCodeTextField, toStreetTextField, toNumberTextField, toCityTextField,
                toPostalCodeTextField, tripReasonTextArea);
    }

    void checkRequiredFields() {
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
        ).stream().filter(FieldUtil::isMissing).findFirst();

        //ak najdeme missing field dame nan focus
        if (firstMissing.isPresent()) {
            errorMessage.setText("Vyplňte všetky povinné polia (označené *).");
            errorMessage.setVisible(true);
            firstMissing.get().requestFocus();
        }
    }
}

