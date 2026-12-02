package org.upjs.ewheel.controllers.vehicleAdministration;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.util.StringConverter;
import org.upjs.ewheel.DaoFactory;
import org.upjs.ewheel.trips.TripData;
import org.upjs.ewheel.trips.TripStatus;
import org.upjs.ewheel.users.UserData;
import org.upjs.ewheel.vehicles.Sorting;
import org.upjs.ewheel.vehicles.VehicleCategory;
import org.upjs.ewheel.vehicles.VehicleData;
import org.upjs.ewheel.vehicles.VehiclesDao;
import org.upjs.ewheel.vehicles.contracts.ContractType;

import static org.upjs.ewheel.trips.TripStatus.denied;

public class VehicleAdministrationController {

    private final VehiclesDao vehiclesDao = DaoFactory.INSTANCE.getVehiclesDao();
    private ObservableList<VehicleData> vehiclesData = FXCollections.observableArrayList();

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
    private Label currentPage;

    @FXML
    private StackPane nextPageStackPaneBUtton;

    @FXML
    private ChoiceBox<ContractType> ownershipChoiceBox;

    @FXML
    private Label pageCount;

    @FXML
    private StackPane previousPageStackPaneButton;

    @FXML
    private ChoiceBox<Sorting> sortChoiceBox;

    @FXML
    private ChoiceBox<VehicleCategory> categoryChoiceBox;

    @FXML
    private ListView<VehicleData> vehicleListView;

    @FXML
    private TextField vehicleSearchTextField;

    @FXML
    private Button filterButton;

    @FXML
    void addNewVehicle(ActionEvent event) {

    }

    @FXML
    void onNextPage(MouseEvent event) {

    }

    @FXML
    void onPreviousPage(MouseEvent event) {

    }

    @FXML
    void onUseFilters(ActionEvent actionEvent) {
        loadPage();
    }

    @FXML
    void initialize() {
        assert currentPage != null : "fx:id=\"currentPage\" was not injected: check your FXML file 'vehicleAdministration.fxml'.";
        assert nextPageStackPaneBUtton != null : "fx:id=\"nextPageStackPaneBUtton\" was not injected: check your FXML file 'vehicleAdministration.fxml'.";
        assert ownershipChoiceBox != null : "fx:id=\"ownershipChoiceBox\" was not injected: check your FXML file 'vehicleAdministration.fxml'.";
        assert pageCount != null : "fx:id=\"pageCount\" was not injected: check your FXML file 'vehicleAdministration.fxml'.";
        assert previousPageStackPaneButton != null : "fx:id=\"previousPageStackPaneButton\" was not injected: check your FXML file 'vehicleAdministration.fxml'.";
        assert sortChoiceBox != null : "fx:id=\"sortChoiceBox\" was not injected: check your FXML file 'vehicleAdministration.fxml'.";
        assert categoryChoiceBox != null : "fx:id=\"categoryChoiceBox\" was not injected: check your FXML file 'vehicleAdministration.fxml'.";
        assert vehicleListView != null : "fx:id=\"vehicleListView\" was not injected: check your FXML file 'vehicleAdministration.fxml'.";
        assert vehicleSearchTextField != null : "fx:id=\"vehicleSearchTextField\" was not injected: check your FXML file 'vehicleAdministration.fxml'.";

        vehicleListView.setCellFactory(lv -> new ListCell<VehicleData>() {
            private final Label model = new Label();
            private final Label kilometers = new Label();
            private final Label nextOilChange = new Label();
            private final Label lastSTK = new Label();
            private final Label isActive = new Label();
            private final Label inTerrain = new Label();
            private final HBox row = new HBox(12, model, kilometers,nextOilChange, inTerrain, isActive);

            {
                model.setPrefWidth(150);
                kilometers.setPrefWidth(150);
                nextOilChange.setPrefWidth(200);
                lastSTK.setPrefWidth(100);
                isActive.setPrefWidth(100);
                inTerrain.setPrefWidth(100);
            }

            @Override
            protected void updateItem(VehicleData t, boolean empty) {
                super.updateItem(t, empty);
                if (empty || t == null) {
                    setGraphic(null);
                    return;
                }
                model.setText(t.name());
                kilometers.setText(t.kilometers().toString());
                nextOilChange.setText(t.nextOilChangeDate().toString() + "|" + t.nextOilChangeKilometers().toString() + "km");
                lastSTK.setText(t.lastStk().toString());
                inTerrain.setText(t.in_terrain() ? "Vo výjazde" : "Voľné");
                isActive.setText(t.active() ? "Aktívne" : "Neaktívne");
                setGraphic(row);
            }
        });
        vehiclesData.setAll(vehiclesDao.findAll(limit, offset, null, null, null));
        vehicleListView.setItems(vehiclesData);

        sortChoiceBox.setConverter(new StringConverter<Sorting>() {
            @Override
            public String toString(Sorting s) {
                if (s == null) return "";
                return switch (s) {
                    case ASC -> "Vzostupne";
                    case DESC  -> "Zostupne";
                    default       -> s.name();
                };
            }
            @Override
            public Sorting fromString(String string) { return null; }
        });
        sortChoiceBox.setItems(FXCollections.observableArrayList(Sorting.values()));

        categoryChoiceBox.setConverter(new StringConverter<VehicleCategory>() {
            @Override
            public String toString(VehicleCategory vehicleCategory) {
                if (vehicleCategory == null) return "";
                return vehicleCategory.name();
            }
            @Override
            public VehicleCategory fromString(String string) { return null; }
        });
        categoryChoiceBox.setItems(FXCollections.observableArrayList(VehicleCategory.values()));

        ownershipChoiceBox.setConverter(new StringConverter<ContractType>() {
            @Override
            public String toString(ContractType contractType) {
                if (contractType == null) return "";
                return contractType.name();
            }
            @Override
            public ContractType fromString(String string) { return null; }
        });
        ownershipChoiceBox.setItems(FXCollections.observableArrayList(ContractType.values()));

        loadPage();

    }

    private void loadPage() {
        VehicleCategory selectedVehicleCategory = categoryChoiceBox.getSelectionModel().getSelectedItem();
        ContractType selectedContractType = ownershipChoiceBox.getSelectionModel().getSelectedItem();
        Sorting selectedSort = sortChoiceBox.getSelectionModel().getSelectedItem();

        // celkovy pocet zaznamov s rovnakymi filtrami ako pri datach
        // (status = null, listTripRequests aj countAll filtruju na 'pending')
        allRecords = vehiclesDao.countAll(selectedVehicleCategory, selectedContractType, selectedSort);
        totalPages = Math.max(1, (allRecords + limit - 1) / limit);

        // po zmene filtra / vybavení žiadosti nesmie strana presiahnut pocet stran
        page = Math.min(Math.max(1, page), totalPages);
        offset = (page - 1) * limit;

        vehiclesData.setAll(vehiclesDao.findAll(limit, offset, selectedVehicleCategory, selectedContractType, selectedSort));

        currentPage.setText(String.valueOf(page));
        pageCount.setText(String.valueOf(totalPages));
    }

}
