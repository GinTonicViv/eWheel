package org.upjs.ewheel.controllers.dashboard;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.shape.SVGPath;
import javafx.scene.text.Text;
import javafx.stage.Modality;
import javafx.stage.Stage;
import org.upjs.ewheel.controllers.tripBook.TripManageController;
import javafx.util.StringConverter;
import org.upjs.ewheel.DaoFactory;
import org.upjs.ewheel.controllers.tripApproval.TripAction;
import org.upjs.ewheel.trips.Trip;
import org.upjs.ewheel.trips.TripData;
import org.upjs.ewheel.trips.TripStatus;
import org.upjs.ewheel.trips.TripsDao;
import org.upjs.ewheel.vehicles.VehicleData;
import org.upjs.ewheel.vehicles.VehiclesDao;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class DashboardController {

    private static final int RECENT_TRIPS_LIMIT = 5;
    private static final int CHART_TRIPS_LIMIT = 500;
    private static final int CHART_MONTHS = 12;

    private final TripsDao tripsDao = DaoFactory.INSTANCE.getTripsDao();
    private final VehiclesDao vehiclesDao = DaoFactory.INSTANCE.getVehiclesDao();

    private final ObservableList<VehicleData> vehicles = FXCollections.observableArrayList();
    private final ObservableList<TripData> recentTrips = FXCollections.observableArrayList();
    private final FilteredList<TripData> filteredTrips = new FilteredList<>(recentTrips, t -> true);
    private UUID selectedVehicle = null;

    @FXML
    private Button addRequestButton;

    @FXML
    private Text categoryData;

    @FXML
    private Text categoryLabel;

    @FXML
    private BarChart<String, Number> chartTrips;

    @FXML
    private TextField fulltextInput;

    @FXML
    private Text isActiveData;

    @FXML
    private Text isActiveLabel;

    @FXML
    private Text kilometersData;

    @FXML
    private Text kilometersLabel;

    @FXML
    private ListView<TripData> listViewRecent;

    @FXML
    private Text numberTripsData;

    @FXML
    private Text numberTripsLabel;

    @FXML
    private SVGPath searchButton;

    @FXML
    private ChoiceBox<VehicleData> selectCar;

    @FXML
    void initialize() {
        kilometersLabel.setText("Kilometre");
        categoryLabel.setText("Kategória");
        isActiveLabel.setText("Je aktívne?");
        numberTripsLabel.setText("Celkový počet výjazdov");

        //choicebox
        selectCar.setConverter(new StringConverter<VehicleData>() {
            @Override
            public String toString(VehicleData v) {
                return v == null ? "" : v.name() + " (" + v.licencePlate() + ")";
            }

            @Override
            public VehicleData fromString(String s) {
                return null;
            }
        });
        vehicles.setAll(vehiclesDao.findAll(null, null, null, null, null, null));
        selectCar.setItems(vehicles);
        selectCar.getSelectionModel().selectedItemProperty().addListener((obs, old, v) -> showVehicle(v));

        //listview
        listViewRecent.setCellFactory(lv -> new ListCell<>() {
            @Override
            protected void updateItem(TripData t, boolean empty) {
                super.updateItem(t, empty);
                setText(empty || t == null ? null
                        : t.startDate().toLocalDate() + "  " + t.userFullName() + "  (" + t.status() + ")");
            }
        });
        listViewRecent.setItems(filteredTrips);

        //vyhladavanie zamestnanca (zivy filter nad poslednymi vyjazdami)
        fulltextInput.textProperty().addListener((obs, old, text) -> applySearch(text));

        chartTrips.setAnimated(false);
        chartTrips.setLegendVisible(false);

        if (!vehicles.isEmpty()) {
            selectCar.getSelectionModel().selectFirst();
        }
    }

    private void showVehicle(VehicleData v) {
        if (v == null) {
            return;
        }
        selectedVehicle = v.uuid();

        kilometersData.setText(v.kilometers() == null ? "N/A" : v.kilometers().stripTrailingZeros().toPlainString());
        categoryData.setText(v.category() == null ? "N/A" : v.category().name());
        isActiveData.setText(v.active() ? "Áno" : "Nie");
        numberTripsData.setText(v.trips_count() == null ? "0" : v.trips_count().toString());

        recentTrips.setAll(tripsDao.listTripsOfVehicleAnalytics(selectedVehicle, RECENT_TRIPS_LIMIT));
        applySearch(fulltextInput.getText());
        updateChart();
    }

    private void applySearch(String text) {
        String q = text == null ? "" : text.trim().toLowerCase();
        filteredTrips.setPredicate(t -> q.isEmpty()
                || (t.userFullName() != null && t.userFullName().toLowerCase().contains(q)));
    }

    // pocet schvalenych vyjazdov vozidla za poslednych 12 mesiacov
    private void updateChart() {
        chartTrips.getData().clear();
        if (selectedVehicle == null) {
            return;
        }
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("MM/yyyy", Locale.ROOT);
        Map<YearMonth, Integer> counts = new LinkedHashMap<>();
        YearMonth now = YearMonth.now();
        for (int i = CHART_MONTHS - 1; i >= 0; i--) {
            counts.put(now.minusMonths(i), 0);
        }
        List<Trip> trips = tripsDao.listCarTrips(CHART_TRIPS_LIMIT, selectedVehicle);
        for (Trip t : trips) {
            if (t.status() != TripStatus.APPROVED || t.start_date() == null) {
                continue;
            }
            counts.computeIfPresent(YearMonth.from(t.start_date()), (k, c) -> c + 1);
        }
        XYChart.Series<String, Number> series = new XYChart.Series<>();
        counts.forEach((ym, c) -> series.getData().add(new XYChart.Data<>(ym.format(fmt), c)));
        chartTrips.getData().add(series);
    }

    @FXML
    void onSearchUser(MouseEvent event) {
        applySearch(fulltextInput.getText());
    }

    @FXML
    void addNewTrip(ActionEvent event) {
        try {
            var loader = new FXMLLoader(getClass().getResource("/org/upjs/ewheel/view/forms/trip.fxml"));
            Parent root = loader.load();
            TripManageController controller = loader.getController();
            controller.setData(null, TripAction.CREATE);
            Stage dialog = new Stage();
            dialog.initOwner(addRequestButton.getScene().getWindow());
            dialog.initModality(Modality.APPLICATION_MODAL);
            dialog.setAlwaysOnTop(true);
            dialog.setResizable(false);
            dialog.setTitle("Nový výjazd");
            dialog.setScene(new Scene(root));
            controller.confirmBeforeClosing(dialog);
            dialog.showAndWait();
            // po zavreti dialogu obnov data vybraneho vozidla
            showVehicle(selectCar.getValue());
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
