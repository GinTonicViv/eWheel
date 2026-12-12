package org.upjs.ewheel.controllers.tripBook;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;
import javafx.application.Platform;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.util.StringConverter;
import org.springframework.dao.DataAccessException;
import org.upjs.ewheel.AuthUtils;
import org.upjs.ewheel.DaoFactory;
import org.upjs.ewheel.FieldUtil;
import org.upjs.ewheel.controllers.dialog.TripCreateCancelDialogController;
import org.upjs.ewheel.controllers.tripApproval.TripAction;
import org.upjs.ewheel.trips.Trip;
import org.upjs.ewheel.trips.TripData;
import org.upjs.ewheel.trips.TripReason;
import org.upjs.ewheel.trips.TripStatus;
import org.upjs.ewheel.trips.TripsDao;
import org.upjs.ewheel.trips.addresses.Address;
import org.upjs.ewheel.trips.addresses.AddressDao;
import org.upjs.ewheel.users.Role;
import org.upjs.ewheel.users.UserData;
import org.upjs.ewheel.users.UsersDao;
import org.upjs.ewheel.vehicles.VehicleData;
import org.upjs.ewheel.vehicles.VehiclesDao;

import java.io.IOException;
import java.time.DateTimeException;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class TripManageController {

    private UsersDao userDao = DaoFactory.INSTANCE.getUsersDao();
    private TripsDao tripsDao = DaoFactory.INSTANCE.getTripsDao();
    private VehiclesDao vehiclesDao = DaoFactory.INSTANCE.getVehiclesDao();
    private AddressDao addressDao = DaoFactory.INSTANCE.getAddressDao();

    private Trip editedTrip;

    @FXML
    public VBox root;

    @FXML
    private Button saveButton;

    @FXML
    private Button cancelTripButton;

    @FXML
    private ChoiceBox<VehicleData> carModelChoiceBox;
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
    private ChoiceBox<UserData> userChoiceBox;
    @FXML
    private TextField userSearchTextField;
    @FXML
    private ChoiceBox<Address> fromAddressChoiceBox;
    @FXML
    private ChoiceBox<Address> toAddressChoiceBox;
    @FXML
    private VBox fromCustomAddressBox;
    @FXML
    private VBox toCustomAddressBox;
    @FXML
    private ChoiceBox<TripReason> reasonChoiceBox;

    // specialna polozka "Ine..." v choiceboxoch s adresami (porovnava sa podla referencie)
    private static final Address OTHER_ADDRESS = new Address(null, "", "", "", "", null);

    @FXML
    void onSearch(MouseEvent event) {
        if (!AuthUtils.hasRole(Role.ADMIN)) {
            return;
        }
        List<UserData> users = new ArrayList<UserData>(userDao.findAll(null, null, null, null, null, userSearchTextField.getText()));
        if(userSearchTextField.getText().equals("")) {
            userChoiceBox.setItems(FXCollections.observableArrayList(userDao.findAll(null, null, null, null, null, null)));
        } else if(!users.isEmpty()) {
            userChoiceBox.setItems(FXCollections.observableArrayList(users));
        }
    }

    @FXML
    void onSaveRequest(ActionEvent event) {
        if (!checkRequiredFields()) {
            return;
        }

        UUID tripUserId = AuthUtils.hasRole(Role.ADMIN) ? userChoiceBox.getValue().uuid() : AuthUtils.getUUID();

        LocalDateTime start;
        LocalDateTime end;
        try {
            start = datefFomDatePicker.getValue().atTime(LocalTime.of(
                    Integer.parseInt(hoursFrom.getText().trim()), Integer.parseInt(minutesFrom.getText().trim())));
            end = dateToDatePicker.getValue().atTime(LocalTime.of(
                    Integer.parseInt(hoursTo.getText().trim()), Integer.parseInt(minutesTo.getText().trim())));
        } catch (NumberFormatException | DateTimeException e) {
            showError("Zadajte platný čas (hodiny 0-23, minúty 0-59).");
            return;
        }

        if (!end.isAfter(start)) {
            showError("Koniec výjazdu musí byť po jeho začiatku.");
            return;
        }

        try {
            UUID startAddressId = resolveAddress(fromAddressChoiceBox, fromStreetTextField, fromNumberTextField,
                    fromCityTextField, fromPocstalCodeTextField);
            UUID destinationAddressId = resolveAddress(toAddressChoiceBox, toStreetTextField, toNumberTextField,
                    toCityTextField, toPostalCodeTextField);

            TripReason reason = reasonChoiceBox.getValue();
            String note = reason == TripReason.OTHER ? tripReasonTextArea.getText().trim() : null;

            boolean creating = editedTrip == null;
            Trip trip = new Trip(creating ? UUID.randomUUID() : editedTrip.uuid(), reason, note,
                    creating ? TripStatus.PENDING : editedTrip.status(),
                    carModelChoiceBox.getValue().uuid(), tripUserId,
                    start, end, startAddressId, destinationAddressId);
            if (creating) {
                tripsDao.create(trip);
            } else {
                tripsDao.update(trip);
            }

            ((Stage) root.getScene().getWindow()).close();
        } catch (DataAccessException e) {
            e.printStackTrace();
            showError("Výjazd sa nepodarilo uložiť.");
        }

    }

    // vrati uuid vybranej adresy; pri "Ine..." najprv ulozi novu adresu do tabulky address
    private UUID resolveAddress(ChoiceBox<Address> choiceBox, TextField street, TextField number, TextField city, TextField zip) {
        Address selected = choiceBox.getValue();
        if (selected != OTHER_ADDRESS) {
            return selected.uuid();
        }
        Address created = new Address(UUID.randomUUID(), street.getText().trim(), number.getText().trim(),
                city.getText().trim(), zip.getText().trim(), null);
        return addressDao.create(created).uuid();
    }

    private void showError(String message) {
        errorMessage.setText(message);
        errorMessage.setVisible(true);
    }

    @FXML
    void initialize() {
        errorMessage.setVisible(false);

        userChoiceBox.setConverter(new StringConverter<UserData>() {
            @Override
            public String toString(UserData user) {
                return user == null ? "" : user.name() + " " + user.last_name();
            }

            @Override
            public UserData fromString(String string) {
                return null;
            }
        });
        userChoiceBox.setItems(FXCollections.observableArrayList(userDao.findAll(null, null, null, null, null, null)));

        carModelChoiceBox.setConverter(new StringConverter<VehicleData>() {
            @Override
            public String toString(VehicleData vehicle) {
                return vehicle == null ? "" : vehicle.name() + " (" + vehicle.licencePlate() + ")";
            }

            @Override
            public VehicleData fromString(String string) {
                return null;
            }
        });

        carModelChoiceBox.setItems(FXCollections.observableArrayList(vehiclesDao.findAll(null, null, null, null, null, null)));

        // adresy: existujuce z tabulky + "Ine..." pre zadanie novej
        List<Address> addresses = new ArrayList<>(addressDao.findAll());
        addresses.add(OTHER_ADDRESS);
        setupAddressChoiceBox(fromAddressChoiceBox, fromCustomAddressBox, addresses);
        setupAddressChoiceBox(toAddressChoiceBox, toCustomAddressBox, addresses);

        // dovod vyjazdu: pri "Ine" sa zobrazi textove pole
        reasonChoiceBox.setItems(FXCollections.observableArrayList(TripReason.values()));
        reasonChoiceBox.valueProperty().addListener((obs, old, reason) -> {
            FieldUtil.setAvailable(reason == TripReason.OTHER, tripReasonTextArea);
            resizeWindow();
        });
        FieldUtil.setAvailable(false, tripReasonTextArea);
    }

    private void setupAddressChoiceBox(ChoiceBox<Address> choiceBox, VBox customBox, List<Address> addresses) {
        choiceBox.setConverter(new StringConverter<Address>() {
            @Override
            public String toString(Address address) {
                if (address == null) {
                    return "";
                }
                return address == OTHER_ADDRESS ? "Iné..." : address.toString();
            }

            @Override
            public Address fromString(String string) {
                return null;
            }
        });
        choiceBox.setItems(FXCollections.observableArrayList(addresses));
        FieldUtil.setAvailable(false, customBox);
        choiceBox.valueProperty().addListener((obs, old, address) -> {
            FieldUtil.setAvailable(address == OTHER_ADDRESS, customBox);
            resizeWindow();
        });
    }

    // okno sa po zobrazeni/skryti poli prisposobi novej velkosti
    private void resizeWindow() {
        Platform.runLater(() -> {
            if (root.getScene() != null && root.getScene().getWindow() != null) {
                root.getScene().getWindow().sizeToScene();
            }
        });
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
            case CREATE -> {
                editedTrip = null;
                sceneLabel.setText("Nový výjazd");
                saveButton.setText("Podať požiadavku");
                // predvyplnime prihlaseneho pouzivatela
                userChoiceBox.getItems().stream().filter(u -> u.uuid().equals(AuthUtils.getUUID())).findFirst()
                        .ifPresent(userChoiceBox::setValue);
            }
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

        // zamestnanec moze podat ziadost iba sam za seba
        if (!AuthUtils.hasRole(Role.ADMIN)) {
            userChoiceBox.getItems().stream().filter(u -> u.uuid().equals(AuthUtils.getUUID())).findFirst()
                    .ifPresent(u -> {
                        userChoiceBox.setValue(u);
                        userSearchTextField.setText(u.name() + " " + u.last_name());
                    });
            FieldUtil.setDisabled(true, 0.8, userChoiceBox, userSearchTextField);
        }
    }

    // helper method for filling out form
    void fillData(TripData tripData) {
        if(tripData != null) {
            editedTrip = new Trip(tripData.uuid(), tripData.reason(), tripData.note(), tripData.status(), tripData.vehicleId(), tripData.userId(), tripData.startDate(), tripData.endDate(), tripData.startAddress().uuid(), tripData.destinationAddress().uuid());
        }

        userChoiceBox.setValue(userChoiceBox.getItems().stream().filter((userData -> tripData.userId().equals(userData.uuid()))).findFirst().orElse(null));
        userSearchTextField.setText(tripData.userFullName());

        LocalDateTime from = tripData.startDate();
        LocalDateTime to = tripData.endDate();

        datefFomDatePicker.setValue(from.toLocalDate());
        hoursFrom.setText(String.valueOf(from.getHour()));
        minutesFrom.setText(String.valueOf(from.getMinute()));

        dateToDatePicker.setValue(tripData.endDate().toLocalDate());
        hoursTo.setText(String.valueOf(to.getHour()));
        minutesTo.setText(String.valueOf(to.getMinute()));

        carModelChoiceBox.setValue(carModelChoiceBox.getItems().stream().filter((vehicleData -> tripData.vehicleId().equals(vehicleData.uuid()))).findFirst().orElse(null));

        selectAddress(fromAddressChoiceBox, tripData.startAddress());
        selectAddress(toAddressChoiceBox, tripData.destinationAddress());

        reasonChoiceBox.setValue(tripData.reason());
        tripReasonTextArea.setText(tripData.note());
    }

    private void selectAddress(ChoiceBox<Address> choiceBox, Address address) {
        choiceBox.setValue(choiceBox.getItems().stream()
                .filter(a -> address.uuid().equals(a.uuid())).findFirst().orElse(OTHER_ADDRESS));
    }

    void deactivateFields(double opacityVal) {
        FieldUtil.setDisabled(true, opacityVal, userChoiceBox, userSearchTextField,
                datefFomDatePicker, hoursFrom, minutesFrom, dateToDatePicker, hoursTo, minutesTo,
                carModelChoiceBox, fromAddressChoiceBox, toAddressChoiceBox, fromStreetTextField,
                fromNumberTextField, fromCityTextField, fromPocstalCodeTextField, toStreetTextField,
                toNumberTextField, toCityTextField, toPostalCodeTextField, reasonChoiceBox, tripReasonTextArea);
    }

    boolean checkRequiredFields() {
        //required fields
        List<Control> required = new ArrayList<>(List.of(
                userChoiceBox,
                datefFomDatePicker,
                hoursFrom,
                minutesFrom,
                dateToDatePicker,
                hoursTo,
                minutesTo,
                carModelChoiceBox,
                fromAddressChoiceBox,
                toAddressChoiceBox,
                reasonChoiceBox
        ));
        if (fromAddressChoiceBox.getValue() == OTHER_ADDRESS) {
            required.addAll(List.of(fromStreetTextField, fromCityTextField, fromNumberTextField, fromPocstalCodeTextField));
        }
        if (toAddressChoiceBox.getValue() == OTHER_ADDRESS) {
            required.addAll(List.of(toStreetTextField, toNumberTextField, toCityTextField, toPostalCodeTextField));
        }
        if (reasonChoiceBox.getValue() == TripReason.OTHER) {
            required.add(tripReasonTextArea);
        }
        var firstMissing = required.stream().filter(FieldUtil::isMissing).findFirst();

        //ak najdeme missing field dame nan focus
        if (firstMissing.isPresent()) {
            errorMessage.setText("Vyplňte všetky povinné polia (označené *).");
            errorMessage.setVisible(true);
            firstMissing.get().requestFocus();
            return false;
        }
        errorMessage.setVisible(false);
        return true;
    }
}

