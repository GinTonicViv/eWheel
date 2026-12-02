package org.upjs.ewheel.controllers.tripBook;

import java.net.URL;
import java.time.LocalDate;
import java.util.ResourceBundle;
import java.util.UUID;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.util.StringConverter;
import org.upjs.ewheel.DaoFactory;
import org.upjs.ewheel.UuidUtil;
import org.upjs.ewheel.trips.TripData;
import org.upjs.ewheel.trips.TripStatus;
import org.upjs.ewheel.trips.TripsDao;
import org.upjs.ewheel.users.UserData;
import org.upjs.ewheel.users.UsersDao;
import org.upjs.ewheel.vehicles.VehicleData;
import org.upjs.ewheel.vehicles.VehiclesDao;

public class TripBookController {

    private final TripsDao tripsDao = DaoFactory.INSTANCE.getTripsDao();
    private ObservableList<TripData> tripsData = FXCollections.observableArrayList();
    private final UsersDao usersDao = DaoFactory.INSTANCE.getUsersDao();
    private ObservableList<UserData> usersData = FXCollections.observableArrayList();
    private final VehiclesDao vehiclesDao = DaoFactory.INSTANCE.getVehiclesDao();
    private ObservableList<VehicleData> vehiclesData = FXCollections.observableArrayList();

    private String toReasonString(String reason) {
        switch (reason) {
            case "business_trip":
                return "Služobná cesta";
            case "client_visit":
                return "Odvoz klienta";
            case "on_site_work":
                return "Využitie na pracovisku";
            case "transport_of_goods":
                return "Doprava tovaru";
            case "training":
                return "Školenie";
            case "service_maintenance":
                return "Servisovanie vozidla";
            default:
                return "Iné";
        }
    }

    private String toStatusString(String reason) {
        return switch (reason) {
            case "approved" -> "Schválená";
            case "pending"  -> "Čakajúca";
            case "denied" -> "Zamietnuté";
            default       -> reason;
        };
    }

    private Integer limit = 20;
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

    }

    @FXML
    void onNextPage(MouseEvent event) {

    }

    @FXML
    void onPrevousPage(MouseEvent event) {

    }

    @FXML
    void onSearch(MouseEvent event) {

    }

    @FXML
    void applyFilters(ActionEvent event) {
        UUID selectedVehicle = vehicleChoiceBox.getValue() == null ? null : vehicleChoiceBox.getValue().uuid();
        UUID selectedUser = userChoiceBox.getValue() == null ? null : userChoiceBox.getValue().uuid();
        LocalDate selectedFrom = dateFromDatePicker.getValue();
        LocalDate selectedTo = DateToDatePicker.getValue();
        TripStatus selectedStatus = statusChoiceBox.getValue();

        tripsData.setAll(tripsDao.findAll(limit, offset, selectedUser, selectedVehicle, selectedStatus, selectedFrom, selectedTo));
        tripsListView.setItems(tripsData);
    }

    @FXML
    void initialize() {
        //inicializacia listview ziadosti
        tripsListView.setCellFactory(lv -> new ListCell<>() {
            private final Label user = new Label();
            private final Label vehicle = new Label();
            private final Label date = new Label();
            private final Label status = new Label();
            private final Label reason = new Label();
            private final Label destinationAddress = new Label();
            private final HBox row = new HBox(12, date, vehicle,destinationAddress, user, status, reason);

            {
                user.setPrefWidth(150);
                vehicle.setPrefWidth(150);
                date.setPrefWidth(150);
                status.setPrefWidth(100);
                destinationAddress.setPrefWidth(250);
                HBox.setHgrow(reason, Priority.ALWAYS);
            }

            @Override
            protected void updateItem(TripData t, boolean empty) {
                super.updateItem(t, empty);
                if (empty || t == null) {
                    setGraphic(null);
                    return;
                }
                user.setText(t.userFullName());
                vehicle.setText(t.vehicleName());
                date.setText(t.startDate().toLocalDate().toString());
                status.setText(toStatusString(t.status().toString()));
                destinationAddress.setText(t.destinationAddress().toString());
                reason.setText(toReasonString(String.valueOf(t.reason())));
                setGraphic(row);
            }
        });

        tripsListView.setItems(tripsData);

        //inicializacia select zamestnanci
        userChoiceBox.setConverter(new  StringConverter<UserData>() {
            @Override
            public String toString(UserData user) {
                return user == null ?  "" : user.name() + " " + user.last_name();
            }
            @Override
            public UserData fromString(String string) {
                return null;
            }
        });
        usersData.setAll(usersDao.findAll());
        userChoiceBox.setItems(usersData);

        //inicializacie select vozidla
        vehicleChoiceBox.setConverter(new  StringConverter<VehicleData>() {
            @Override
            public String toString(VehicleData vehicle) {
                return vehicle == null ?  "" : vehicle.name() + " (" + vehicle.licencePlate() + ")";
            }
            @Override
            public VehicleData fromString(String string) {
                return null;
            }
        });
        vehiclesData.setAll(vehiclesDao.findAll(null, null, null, null, null));
        vehicleChoiceBox.setItems(vehiclesData);

        statusChoiceBox.setConverter(new StringConverter<TripStatus>() {
            @Override
            public String toString(TripStatus s) {
                if (s == null) return "";
                return switch (s) {
                    case approved -> "Schválená";
                    case pending  -> "Čakajúca";
                    case denied -> "Zamietnuté";
                    default       -> s.name();
                };
            }
            @Override
            public TripStatus fromString(String string) { return null; }
        });
        statusChoiceBox.setItems(FXCollections.observableArrayList(TripStatus.values()));

        loadPage();
        System.out.println(tripsData);
    }

    //nacitanie jednej strany podla aktualnych filtrov + prepocet stranokovania
    private void loadPage() {
        UUID selectedVehicle = vehicleChoiceBox.getValue() == null ? null : vehicleChoiceBox.getValue().uuid();
        UUID selectedUser = userChoiceBox.getValue() == null ? null : userChoiceBox.getValue().uuid();
        LocalDate selectedFrom = dateFromDatePicker.getValue();
        LocalDate selectedTo = DateToDatePicker.getValue();
        TripStatus selectedStatus = statusChoiceBox.getValue();

        allRecords = tripsDao.countAll(selectedUser, selectedVehicle, null, selectedFrom, selectedTo);
        totalPages = Math.max(1, (allRecords + limit - 1) / limit);

        // po zmene filtra / vybavení žiadosti nesmie strana presiahnut pocet stran
        page = Math.min(Math.max(1, page), totalPages);
        offset = (page - 1) * limit;

        tripsData.setAll(tripsDao.findAll(limit, offset, selectedUser, selectedVehicle, selectedStatus, selectedFrom, selectedTo));

        currentPage.setText(String.valueOf(page));
        pageCount.setText(String.valueOf(totalPages));
    }

}
