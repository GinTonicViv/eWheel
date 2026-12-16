package org.upjs.ewheel.controllers.tripApproval;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.concurrent.Task;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.util.StringConverter;
import javafx.util.converter.LocalDateStringConverter;
import org.upjs.ewheel.AuthUtils;
import org.upjs.ewheel.DaoFactory;
import org.upjs.ewheel.cells.EWheelListCell;
import org.upjs.ewheel.controllers.tripBook.TripManageController;
import org.upjs.ewheel.trips.TripData;
import org.upjs.ewheel.trips.TripStatus;
import org.upjs.ewheel.trips.TripsDao;
import org.upjs.ewheel.users.UserData;
import org.upjs.ewheel.users.UsersDao;
import org.upjs.ewheel.vehicles.VehicleData;
import org.upjs.ewheel.vehicles.VehiclesDao;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

public class TripApprovalController {

    // data access
    private final TripsDao tripsDao = DaoFactory.INSTANCE.getTripsDao();
    private final UsersDao usersDao = DaoFactory.INSTANCE.getUsersDao();
    private final VehiclesDao vehiclesDao = DaoFactory.INSTANCE.getVehiclesDao();


    // displayed data
    private ObservableList<TripData> tripsData = FXCollections.observableArrayList();
    private ObservableList<UserData> usersData = FXCollections.observableArrayList();
    private ObservableList<VehicleData> vehiclesData = FXCollections.observableArrayList();

    // paging
    private Integer limit = 10;
    private Integer offset = 0;
    private Integer page = 1;
    private int allRecords = 0;
    private int totalPages = 1;

    private boolean isAdmin = false;

    private final DateTimeFormatter DATE_FORMATER = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    @FXML
    private DatePicker dateToDatePicker;

    @FXML
    private DatePicker dateFromDatePicker;

    @FXML
    private Label currPageNum;

    @FXML
    private Label pageCount;

    @FXML
    private TextField approvalSearchTextField;

    @FXML
    private ListView<TripData> tripsListView;

    @FXML
    private ChoiceBox<UserData> userChoiceBox;

    @FXML
    private ChoiceBox<VehicleData> vehicleChoiceBox;

    @FXML
    private ChoiceBox<TripStatus> statusChoiceBox;

    public void initialize() {
        isAdmin = AuthUtils.getRole().name().equals("ADMIN");
        // date formating
        dateFromDatePicker.setConverter(new LocalDateStringConverter(DATE_FORMATER, DATE_FORMATER));
        dateToDatePicker.setConverter(new LocalDateStringConverter(DATE_FORMATER, DATE_FORMATER));

        // linknutie callbacku k itemu v liste
        tripsListView.setCellFactory(lv ->
                new EWheelListCell<>(
                        "/org/upjs/ewheel/view/items/tripApprovalItem.fxml",
                        this::openTripDetails,
                        controller -> ((TripApprovalItemController) controller).setOnStatusChange(this::saveTripStatus)
                )
        );

        statusChoiceBox.setItems(FXCollections.observableArrayList(TripStatus.values()));

        tripsListView.setItems(tripsData);

        userChoiceBox.setVisible(false);
        if(isAdmin) {
            userChoiceBox.setVisible(true);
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
        }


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

        //prve nacitanie dat a stranokovania (az po naplneni choiceboxov)
        loadPage();
    }

    //nacitanie jednej strany podla aktualnych filtrov + prepocet stranokovania
    private void loadPage() {
        UUID selectedVehicle = vehicleChoiceBox.getValue() == null ? null : vehicleChoiceBox.getValue().uuid();
        UUID selectedUser = userChoiceBox.getValue() == null ? null : userChoiceBox.getValue().uuid();
        LocalDate selectedFrom = dateFromDatePicker.getValue();
        LocalDate selectedTo = dateToDatePicker.getValue();
        String query = approvalSearchTextField.getText();
        TripStatus status = statusChoiceBox.getValue();

        // celkovy pocet zaznamov s rovnakymi filtrami ako pri datach
        // (status = null, listTripRequests aj countAll filtruju na 'pending')
        if(isAdmin) {
            allRecords = tripsDao.countAll(selectedUser, selectedVehicle, status, selectedFrom, selectedTo, query);
            totalPages = Math.max(1, (allRecords + limit - 1) / limit);

            // po zmene filtra / vybavení žiadosti nesmie strana presiahnut pocet stran
            page = Math.min(Math.max(1, page), totalPages);
            offset = (page - 1) * limit;

            tripsData.setAll(tripsDao.listTripRequests(limit, offset, selectedUser, selectedVehicle, selectedFrom, selectedTo, query, status));
        } else {
            allRecords = tripsDao.countAll(AuthUtils.getUUID(), selectedVehicle, status, selectedFrom, selectedTo, query);
            totalPages = Math.max(1, (allRecords + limit - 1) / limit);

            // po zmene filtra / vybavení žiadosti nesmie strana presiahnut pocet stran
            page = Math.min(Math.max(1, page), totalPages);
            offset = (page - 1) * limit;

            tripsData.setAll(tripsDao.listTripRequests(limit, offset, AuthUtils.getUUID(), selectedVehicle, selectedFrom, selectedTo, query, status));
        }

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
        loadPage();
    }

    void openTripDetails(TripData tripData) {
        try {
            var loader = new FXMLLoader(getClass().getResource("/org/upjs/ewheel/view/forms/trip.fxml"));
            Parent root = loader.load();
            TripManageController controller = loader.getController();

            switch (tripData.status()) {
                case APPROVED, DENIED -> controller.setData(tripData, TripAction.READ);
                case PENDING ->   controller.setData(tripData, TripAction.EDIT);
            }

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

    // background task - vybavenie callbacku z itemu
    private void saveTripStatus(UUID uuid, TripStatus tripStatus) {
        if (!isAdmin) {
            return;
        }
        System.out.println("Saving trip (" + uuid.toString() + ") status: " + tripStatus);

        Task<Void> saveTask = new Task<>() {
            @Override
            protected Void call() throws Exception {
                tripsDao.updateStatus(uuid, tripStatus);
                return null;
            }
        };

        //znepristupnime list pre update
        tripsListView.setDisable(true);

        // uspesne updatovany trip
        saveTask.setOnSucceeded(event -> {
                tripsListView.setDisable(false);
                loadPage();
        });

        // neuspesne updatovany trip vedie k zobrazeniu alrtu
        saveTask.setOnFailed(event -> {
            tripsListView.setDisable(false);
            new Alert(Alert.AlertType.ERROR, "Nepodarilo sa uložiť stav výjazdu.").showAndWait();
        });

        //spustenie tasku
        Thread thread = new Thread(saveTask, "save-trip-status-thread");
        // daemon znamena ze java moze vypnut halvny proces bez toho aby cakal na dokoncenie vlakna
        thread.setDaemon(true);
        thread.start();
    }
}
