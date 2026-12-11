package org.upjs.ewheel.controllers.tripBook;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.util.StringConverter;
import org.upjs.ewheel.DaoFactory;
import org.upjs.ewheel.cells.EWheelListCell;
import org.upjs.ewheel.controllers.tripApproval.TripAction;
import org.upjs.ewheel.trips.TripData;
import org.upjs.ewheel.trips.TripStatus;
import org.upjs.ewheel.trips.TripsDao;
import org.upjs.ewheel.users.UserData;
import org.upjs.ewheel.users.UsersDao;
import org.upjs.ewheel.vehicles.VehicleData;
import org.upjs.ewheel.vehicles.VehiclesDao;

import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.util.ResourceBundle;
import java.util.UUID;

public class TripBookController {

    private final TripsDao tripsDao = DaoFactory.INSTANCE.getTripsDao();
    private final UsersDao usersDao = DaoFactory.INSTANCE.getUsersDao();
    private final VehiclesDao vehiclesDao = DaoFactory.INSTANCE.getVehiclesDao();
    private ObservableList<TripData> tripsData = FXCollections.observableArrayList();
    private ObservableList<UserData> usersData = FXCollections.observableArrayList();
    private ObservableList<VehicleData> vehiclesData = FXCollections.observableArrayList();
    private Integer limit = 10;
    private Integer offset = 0;
    private Integer page = 1;
    private int allRecords = 0;
    private int totalPages = 1;
    @FXML
    private ResourceBundle resources;
    @FXML
    private URL location;
    @FXML
    private Button filterButton;
    @FXML
    private DatePicker DateToDatePicker;
    @FXML
    private Label currentPage;
    @FXML
    private DatePicker dateFromDatePicker;
    @FXML
    private Label pageCount;
    @FXML
    private ChoiceBox<TripStatus> statusChoiceBox;
    @FXML
    private TextField tripBookSearchTextField;
    @FXML
    private ListView<TripData> tripsListView;
    @FXML
    private ChoiceBox<UserData> userChoiceBox;
    @FXML
    private ChoiceBox<VehicleData> vehicleChoiceBox;

    @FXML
    void onAddNewTrip(ActionEvent event) {
        try {
            var loader = new FXMLLoader(getClass().getResource("/org/upjs/ewheel/view/forms/trip.fxml"));
            Parent root = loader.load();
            TripManageController controller = loader.getController();

            Stage dialog = new Stage();
            dialog.initOwner(tripsListView.getScene().getWindow());
            dialog.initModality(Modality.APPLICATION_MODAL);
            dialog.setAlwaysOnTop(true);
            dialog.setResizable(false);
            dialog.setTitle("Nový výjazd");
            dialog.setScene(new Scene(root));
            controller.confirmBeforeClosing(dialog);
            dialog.showAndWait();
            loadPage();
        } catch (IOException e) {
            throw new java.io.UncheckedIOException(e);
        }
    }

    @FXML
    void onNextPage(MouseEvent event) {

    }

    @FXML
    void onPreviousPage(MouseEvent event) {

    }

    @FXML
    void onSearch(MouseEvent event) {
        page = 1;
        loadPage();
    }

    @FXML
    void applyFilters(ActionEvent event) {
        UUID selectedVehicle = vehicleChoiceBox.getValue() == null ? null : vehicleChoiceBox.getValue().uuid();
        UUID selectedUser = userChoiceBox.getValue() == null ? null : userChoiceBox.getValue().uuid();
        LocalDate selectedFrom = dateFromDatePicker.getValue();
        LocalDate selectedTo = DateToDatePicker.getValue();
        TripStatus selectedStatus = statusChoiceBox.getValue();

        tripsData.setAll(tripsDao.findAll(limit, offset, selectedUser, selectedVehicle, selectedStatus, selectedFrom, selectedTo, tripBookSearchTextField.getText()));
        tripsListView.setItems(tripsData);
    }

    @FXML
    void initialize() {
        // TODO After item controller implementation chnage this to EWheelListCell
        tripsListView.setCellFactory(lv ->
                new EWheelListCell<>(
                "/org/upjs/ewheel/view/items/tripBookItem.fxml",
                        this::openDetails
        ));

        tripsListView.setItems(tripsData);

        //inicializacia select zamestnanci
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
        usersData.setAll(usersDao.findAll(null, null, null, null, null, null));
        userChoiceBox.setItems(usersData);

        //inicializacie select vozidla
        vehicleChoiceBox.setConverter(new StringConverter<VehicleData>() {
            @Override
            public String toString(VehicleData vehicle) {
                return vehicle == null ? "" : vehicle.name() + " (" + vehicle.licencePlate() + ")";
            }

            @Override
            public VehicleData fromString(String string) {
                return null;
            }
        });
        vehiclesData.setAll(vehiclesDao.findAll(null, null, null, null, null, null));
        vehicleChoiceBox.setItems(vehiclesData);

        statusChoiceBox.setItems(FXCollections.observableArrayList(TripStatus.values()));

        loadPage();
    }

    private void openDetails(TripData tripData) {
        try {
            var loader = new FXMLLoader(getClass().getResource("/org/upjs/ewheel/view/forms/trip.fxml"));
            Parent root = loader.load();

            TripManageController controller = loader.getController();
            controller.setData(tripData, TripAction.READ);

            Stage dialog = new Stage();
            dialog.initOwner(tripsListView.getScene().getWindow());
            dialog.initModality(Modality.APPLICATION_MODAL);
            dialog.setAlwaysOnTop(true);
            dialog.setResizable(false);
            dialog.setTitle("Detaily výjazdu");
            dialog.setScene(new Scene(root));
            dialog.showAndWait();
            loadPage();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    //nacitanie jednej strany podla aktualnych filtrov + prepocet stranokovania
    private void loadPage() {
        UUID selectedVehicle = vehicleChoiceBox.getValue() == null ? null : vehicleChoiceBox.getValue().uuid();
        UUID selectedUser = userChoiceBox.getValue() == null ? null : userChoiceBox.getValue().uuid();
        LocalDate selectedFrom = dateFromDatePicker.getValue();
        LocalDate selectedTo = DateToDatePicker.getValue();
        TripStatus selectedStatus = statusChoiceBox.getValue();
        String query = tripBookSearchTextField.getText();

        allRecords = tripsDao.countAll(selectedUser, selectedVehicle, null, selectedFrom, selectedTo, query);
        totalPages = Math.max(1, (allRecords + limit - 1) / limit);

        // po zmene filtra / vybavení žiadosti nesmie strana presiahnut pocet stran
        page = Math.min(Math.max(1, page), totalPages);
        offset = (page - 1) * limit;

        tripsData.setAll(tripsDao.findAll(limit, offset, selectedUser, selectedVehicle, selectedStatus, selectedFrom, selectedTo, tripBookSearchTextField.getText()));

        currentPage.setText(String.valueOf(page));
        pageCount.setText(String.valueOf(totalPages));
    }

}
