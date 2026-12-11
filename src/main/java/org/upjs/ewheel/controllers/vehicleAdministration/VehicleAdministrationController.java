package org.upjs.ewheel.controllers.vehicleAdministration;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.stage.Modality;
import javafx.stage.Stage;
import org.upjs.ewheel.DaoFactory;
import org.upjs.ewheel.cells.EWheelListCell;
import org.upjs.ewheel.vehicles.Sorting;
import org.upjs.ewheel.vehicles.VehicleCategory;
import org.upjs.ewheel.vehicles.VehicleData;
import org.upjs.ewheel.vehicles.VehiclesDao;
import org.upjs.ewheel.vehicles.contracts.ContractType;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.net.URL;
import java.util.ResourceBundle;

public class VehicleAdministrationController {

    private final VehiclesDao vehiclesDao = DaoFactory.INSTANCE.getVehiclesDao();
    private ObservableList<VehicleData> vehiclesData = FXCollections.observableArrayList();

    private Integer limit = 10;
    private Integer offset = 0;
    private Integer page = 1;
    private int allRecords = 0;
    private int totalPages = 1;

    @FXML
    private ResourceBundle resources;

    @FXML
    private Button addVehicleButton;

    @FXML
    private StackPane searchButton;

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
    private HBox vehicleListHeader;

    @FXML
    private TextField vehicleSearchTextField;

    @FXML
    private Button filterButton;

    @FXML
    void addNewVehicle(ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/org/upjs/ewheel/view/forms/vehicle.fxml"));
            Stage dialog = new Stage();
            dialog.initOwner(addVehicleButton.getScene().getWindow());
            dialog.initModality(Modality.APPLICATION_MODAL);
            dialog.setAlwaysOnTop(true);
            dialog.setResizable(false);
            dialog.setTitle("Nové auto");
            dialog.setScene(new Scene(root));
            dialog.showAndWait();
            loadPage();
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    @FXML
    void onNextPage(MouseEvent event) {
        page++;
        loadPage();
    }

    @FXML
    void onPreviousPage(MouseEvent event) {
        page--;
        loadPage();
    }

    @FXML
    void onUseFilters(ActionEvent actionEvent) {
        loadPage();
    }

    @FXML
    void onSearch(MouseEvent event) {
        loadPage();
    }

    @FXML
    void initialize() {
        //inicializacia listview vozidiel
        vehicleListView.setCellFactory(lv ->
                new EWheelListCell<VehicleData>(
                        "/org/upjs/ewheel/view/items/vehicleItem.fxml",
                        this::openVehicleDetails) {
                    @Override
                    protected void layoutChildren() {
                        if (getGraphic() instanceof Region row) {
                            row.setPrefWidth(Math.max(0, getWidth() - snappedLeftInset() - snappedRightInset()));
                        }
                        super.layoutChildren();
                        if (getGraphic() instanceof Region row && row.getWidth() > 0) {
                            double left = vehicleListView.getInsets().getLeft() + row.getLayoutX();
                            double right = Math.max(0, vehicleListView.getWidth() - left - row.getWidth());
                            var padding = new Insets(0, right, 0, left);
                            if (!padding.equals(vehicleListHeader.getPadding())) {
                                vehicleListHeader.setPadding(padding);
                            }
                        }
                    }
                }
        );

        vehicleListView.setItems(vehiclesData);

        sortChoiceBox.setItems(FXCollections.observableArrayList(Sorting.values()));

        categoryChoiceBox.setItems(FXCollections.observableArrayList(VehicleCategory.values()));

        ownershipChoiceBox.setItems(FXCollections.observableArrayList(ContractType.values()));

        loadPage();

    }

    private void loadPage() {
        VehicleCategory selectedVehicleCategory = categoryChoiceBox.getSelectionModel().getSelectedItem();
        ContractType selectedContractType = ownershipChoiceBox.getSelectionModel().getSelectedItem();
        Sorting selectedSort = sortChoiceBox.getSelectionModel().getSelectedItem();
        String query = vehicleSearchTextField.getText();

        // celkovy pocet zaznamov s rovnakymi filtrami ako pri datach
        // (status = null, listTripRequests aj countAll filtruju na 'pending')
        allRecords = vehiclesDao.countAll(selectedVehicleCategory, selectedContractType, selectedSort, query);
        totalPages = Math.max(1, (allRecords + limit - 1) / limit);

        // po zmene filtra / vybavení žiadosti nesmie strana presiahnut pocet stran
        page = Math.min(Math.max(1, page), totalPages);
        offset = (page - 1) * limit;

        vehiclesData.setAll(vehiclesDao.findAll(limit, offset, selectedVehicleCategory, selectedContractType, selectedSort, query));

        currentPage.setText(String.valueOf(page));
        pageCount.setText(String.valueOf(totalPages));
    }

    void openVehicleDetails(VehicleData vehicleData) {
        //TODO
        // open vehicle.fxml
        // after opening retrieve Contracts and Repairs
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/upjs/ewheel/view/forms/vehicleDetails.fxml"));
            Parent root = loader.load();

            VehicleManageController controller = loader.getController();

            controller.setData(vehicleData);

            Stage dialog = new Stage();
            dialog.initOwner(vehicleListView.getScene().getWindow());
            dialog.initModality(Modality.APPLICATION_MODAL);
            dialog.setAlwaysOnTop(true);
            dialog.setResizable(false);
            dialog.setTitle("Detaily vozidla");
            dialog.setScene(new Scene(root));
            dialog.showAndWait();
            loadPage();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
