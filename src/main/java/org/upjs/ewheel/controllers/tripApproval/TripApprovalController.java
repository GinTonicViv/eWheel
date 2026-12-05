package org.upjs.ewheel.controllers.tripApproval;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.StackPane;
import javafx.util.StringConverter;
import org.upjs.ewheel.DaoFactory;
import org.upjs.ewheel.cells.EWheelListCell;
import org.upjs.ewheel.trips.TripData;
import org.upjs.ewheel.trips.TripsDao;
import org.upjs.ewheel.users.UserData;
import org.upjs.ewheel.users.UsersDao;
import org.upjs.ewheel.vehicles.VehicleData;
import org.upjs.ewheel.vehicles.VehiclesDao;

import java.time.LocalDate;
import java.util.UUID;

public class TripApprovalController {

    private final TripsDao tripsDao = DaoFactory.INSTANCE.getTripsDao();
    private final UsersDao usersDao = DaoFactory.INSTANCE.getUsersDao();
    private final VehiclesDao vehiclesDao = DaoFactory.INSTANCE.getVehiclesDao();
    private ObservableList<TripData> tripsData = FXCollections.observableArrayList();
    private ObservableList<UserData> usersData = FXCollections.observableArrayList();
    private ObservableList<VehicleData> vehiclesData = FXCollections.observableArrayList();

    private Integer limit = 20;
    private Integer offset = 0;
    private Integer page = 1;
    private int allRecords = 0;
    private int totalPages = 1;

    @FXML
    private TableView<TripData> tableView;

    @FXML
    private DatePicker DateToDatePicker;

    @FXML
    private TextField approvalTextField;

    @FXML
    private TextField approvalSearchTextField;

    @FXML
    private DatePicker dateFromDatePicker;

    @FXML
    private Label currPageNum;

    @FXML
    private Label pageCount;

    @FXML
    private Button filterButton;

    @FXML
    private StackPane nextPageStackPaneBUtton;

    @FXML
    private StackPane previousPageStackPaneButton;

    @FXML
    private Button saveChangesButton;

    @FXML
    private ChoiceBox<?> statusChoiceBox;

    @FXML
    private ListView<TripData> tripsListView;

    @FXML
    private ChoiceBox<UserData> userChoiceBox;

    @FXML
    private ChoiceBox<VehicleData> vehicleChoiceBox;

    public void initialize() {
        //inicializacia listview ziadosti
//        tripsListView.setCellFactory(lv -> new ListCell<>() {
//            @Override
//            protected void updateItem(TripData t, boolean empty) {
//                super.updateItem(t, empty);
//                setText(empty || t == null ? null
//                        : "Používateľ " + t.userFullName() + " žiadá o vozidlo " + t.vehicleName() + " dňa " + t.startDate().toLocalDate() + " pre " + t.reason());
//            }
//        });

        tripsListView.setCellFactory(lv ->
                new EWheelListCell<>(
                        "/org/upjs/ewheel/view/items/tripApprovalItem.fxml",
                        this::openTripDetails)
        );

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
        usersData.setAll(usersDao.findAll(null, null, null, null, null));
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
        vehiclesData.setAll(vehiclesDao.findAll(null, null, null, null, null));
        vehicleChoiceBox.setItems(vehiclesData);

        //prve nacitanie dat a stranokovania (az po naplneni choiceboxov)
        loadPage();
    }

    ;

    //nacitanie jednej strany podla aktualnych filtrov + prepocet stranokovania
    private void loadPage() {
        UUID selectedVehicle = vehicleChoiceBox.getValue() == null ? null : vehicleChoiceBox.getValue().uuid();
        UUID selectedUser = userChoiceBox.getValue() == null ? null : userChoiceBox.getValue().uuid();
        LocalDate selectedFrom = dateFromDatePicker.getValue();
        LocalDate selectedTo = DateToDatePicker.getValue();

        // celkovy pocet zaznamov s rovnakymi filtrami ako pri datach
        // (status = null, listTripRequests aj countAll filtruju na 'pending')
        allRecords = tripsDao.countAll(selectedUser, selectedVehicle, null, selectedFrom, selectedTo);
        totalPages = Math.max(1, (allRecords + limit - 1) / limit);

        // po zmene filtra / vybavení žiadosti nesmie strana presiahnut pocet stran
        page = Math.min(Math.max(1, page), totalPages);
        offset = (page - 1) * limit;

        tripsData.setAll(tripsDao.listTripRequests(limit, offset, selectedUser, selectedVehicle, selectedFrom, selectedTo));

        currPageNum.setText(String.valueOf(page));
        pageCount.setText(String.valueOf(totalPages));
    }

    //aplikovanie filtrov
    @FXML
    void applyFilters(ActionEvent event) {
        page = 1;
        loadPage();
    }

    @FXML
    void onNextPage(MouseEvent event) {
        if (page >= totalPages) {
            return;
        }
        page++;
        loadPage();
    }

    @FXML
    void onPreviousPage(MouseEvent event) {
        if (page <= 1) {
            return;
        }
        page--;
        loadPage();
    }

    @FXML
    void onSearch(MouseEvent event) {
        // TODO: textove vyhladavanie (zamestnanec, model auta) - TripsDao zatial nepodporuje text filter
    }

    @FXML
    void onSaveChanges(ActionEvent event) {
        // TODO: ulozenie schvalenia/zamietnutia ziadosti
    }

    void openTripDetails(TripData tripData) {
        // todo:
        // Load detail FXML
        // Retrieve detail controller
        // Pass trip data to detail controller
        // Open new window
    }

}
