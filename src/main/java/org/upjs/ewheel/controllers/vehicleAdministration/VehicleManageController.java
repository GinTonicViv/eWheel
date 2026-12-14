package org.upjs.ewheel.controllers.vehicleAdministration;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Control;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.StackPane;
import javafx.scene.shape.SVGPath;
import javafx.stage.Modality;
import javafx.stage.Stage;
import org.springframework.dao.DataAccessException;
import org.upjs.ewheel.DaoFactory;
import org.upjs.ewheel.FieldUtil;
import org.upjs.ewheel.cells.EWheelListCell;
import org.upjs.ewheel.controllers.dialog.DeactivateVehicleDialogController;
import org.upjs.ewheel.controllers.vehicleAdministration.contract.ContractManageController;
import org.upjs.ewheel.controllers.vehicleAdministration.contract.CreateContractController;
import org.upjs.ewheel.controllers.vehicleAdministration.maintenance.CreateMaintenanceController;
import org.upjs.ewheel.controllers.vehicleAdministration.maintenance.MaintenanceManageController;
import org.upjs.ewheel.vehicles.OilChangeSchedule;
import org.upjs.ewheel.vehicles.Vehicle;
import org.upjs.ewheel.vehicles.VehicleCategory;
import org.upjs.ewheel.vehicles.VehicleData;
import org.upjs.ewheel.vehicles.VehiclesDao;
import org.upjs.ewheel.vehicles.contracts.Contract;
import org.upjs.ewheel.vehicles.contracts.ContractDao;
import org.upjs.ewheel.vehicles.contracts.ContractData;
import org.upjs.ewheel.vehicles.repairs.RepairDao;
import org.upjs.ewheel.vehicles.repairs.RepairData;
import org.upjs.ewheel.vehicles.repairs.Title;

import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.ResourceBundle;
import java.util.UUID;

public class VehicleManageController {

    private UUID vehicleId;
    private boolean vehicleActive;
    private VehicleData displayedVehicle;
    private final VehiclesDao vehiclesDao = DaoFactory.INSTANCE.getVehiclesDao();

    @FXML
    private Button deactivateButton;

    @FXML
    private Button saveButton;

    @FXML
    private StackPane addMaintenanceAction;

    @FXML
    private StackPane addNewContractButton;

    private final ContractDao contractDao = DaoFactory.INSTANCE.getContractDao();
    private ObservableList<ContractData> contractsData = FXCollections.observableArrayList();

    private final RepairDao repairDao = DaoFactory.INSTANCE.getRepairDao();
    private final ObservableList<RepairData> repairsData = FXCollections.observableArrayList();

    private final DateTimeFormatter DATE_FORMATER = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    @FXML
    private ListView<ContractData> contractListView;

    @FXML
    private TextField currentKm;

    @FXML
    private Label errorMessage;

    @FXML
    private Label lastOilChnage;

    @FXML
    private Label lastSTK;

    @FXML
    private TextField licencePlateTextField;


    @FXML
    private ListView<RepairData> maintenanceListView;

    @FXML
    private Label nextOilChangeKm;

    @FXML
    private Label nextOilChnageDate;

    @FXML
    private Label oilChangeDue;

    @FXML
    private Label stkDue;

    @FXML
    private Label sceneLabel;

    @FXML
    private ChoiceBox<VehicleCategory> vehicleCategoryChoiceBox;

    @FXML
    private TextField vehicleModelTextField;

    @FXML
    void onSaveVehicle() {
        if (!vehicleActive) {
            return;
        }

        errorMessage.setVisible(false);
        var firstMissing = List.<Control>of(vehicleModelTextField, licencePlateTextField,
                vehicleCategoryChoiceBox, currentKm).stream().filter(FieldUtil::isMissing).findFirst();
        if (firstMissing.isPresent()) {
            showError("Vyplňte všetky povinné polia.");
            firstMissing.get().requestFocus();
            return;
        }

        String name = vehicleModelTextField.getText().strip();
        String plate = licencePlateTextField.getText().strip();
        if (!FieldUtil.isVehicleModelLengthValid(name) || !FieldUtil.isLicencePlateLengthValid(plate)) {
            showError("Model môže mať najviac 50 znakov a EČV najviac 7 znakov.");
            return;
        }

        try {
            var vehicle = new Vehicle(vehicleId, name, plate, vehicleCategoryChoiceBox.getValue(),
                    vehicleActive, Vehicle.parseOdometer(currentKm.getText()), displayedVehicle.lastStk(),
                    null, null);
            if (vehiclesDao.update(vehicle) == null) {
                showError("Zmeny vozidla sa nepodarilo uložiť.");
                return;
            }
            ((Stage) saveButton.getScene().getWindow()).close();
        } catch (NumberFormatException e) {
            showError("Zadajte kilometre od 0 do 999999,9 s najviac jedným desatinným miestom.");
            currentKm.requestFocus();
        } catch (DataAccessException e) {
            showError("Zmeny vozidla sa nepodarilo uložiť.");
        }
    }

    private void showError(String message) {
        errorMessage.setText(message);
        errorMessage.setVisible(true);
    }

    @FXML
    void onDeactivateVehicle(ActionEvent event) {
        errorMessage.setVisible(false);
        Stage vehicleDialog = (Stage) deactivateButton.getScene().getWindow();
        try {
            var loader = new FXMLLoader(getClass().getResource(
                    "/org/upjs/ewheel/view/dialogs/delete-vehicle-dialog.fxml"));
            Parent root = loader.load();
            DeactivateVehicleDialogController controller = loader.getController();
            controller.setVehicleModel(sceneLabel.getText());

            Stage dialog = new Stage();
            dialog.initOwner(vehicleDialog);
            dialog.initModality(Modality.APPLICATION_MODAL);
            dialog.setAlwaysOnTop(true);
            dialog.setResizable(false);
            dialog.setTitle("Deaktivácia vozidla");
            dialog.setScene(new Scene(root));
            dialog.showAndWait();

            if (controller.isConfirmed()) {
                vehiclesDao.deactivate(vehicleId);
                vehicleDialog.close();
            }
        } catch (IOException | DataAccessException e) {
            errorMessage.setText("Vozidlo sa nepodarilo deaktivovať.");
            errorMessage.setVisible(true);
        }
    }

    @FXML
    void onAddNewContract(MouseEvent event) {
        try {
            var loader = new FXMLLoader(getClass().getResource("/org/upjs/ewheel/view/forms/contract.fxml"));
            Parent root = loader.load();
            CreateContractController controller = loader.getController();
            controller.setVehicleId(vehicleId);

            Stage dialog = new Stage();
            dialog.initOwner(contractListView.getScene().getWindow());
            dialog.initModality(Modality.APPLICATION_MODAL);
            dialog.setAlwaysOnTop(true);
            dialog.setResizable(false);
            dialog.setTitle("Nová zmluva");
            dialog.setScene(new Scene(root));
            dialog.showAndWait();
            loadPage(vehicleId);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    void onAddNewRepair(MouseEvent event) {
        try {
            var loader = new FXMLLoader(getClass().getResource("/org/upjs/ewheel/view/forms/maintenance.fxml"));
            Parent root = loader.load();
            CreateMaintenanceController controller = loader.getController();
            controller.setVehicleId(vehicleId);

            Stage dialog = new Stage();
            dialog.initOwner(maintenanceListView.getScene().getWindow());
            dialog.initModality(Modality.APPLICATION_MODAL);
            dialog.setAlwaysOnTop(true);
            dialog.setResizable(false);
            dialog.setTitle("Nový servisný záznam");
            dialog.setScene(new Scene(root));
            dialog.showAndWait();
            loadPage(vehicleId);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    void initialize() {
        vehicleCategoryChoiceBox.getItems().setAll(VehicleCategory.values());
        maintenanceListView.setCellFactory(lv ->
                new EWheelListCell<>(
                        "/org/upjs/ewheel/view/items/maintenanceItem.fxml",
                        this::openRepairDetails
                ));

        contractListView.setCellFactory(lv ->
                new EWheelListCell<>(
                        "/org/upjs/ewheel/view/items/contractItem.fxml",
                        this::openContractDetail
                ));

        contractListView.setItems(contractsData);
        maintenanceListView.setItems(repairsData);
        errorMessage.setVisible(false);
    }

    private void openContractDetail(ContractData contractData) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/upjs/ewheel/view/forms/contractDetails.fxml"));
            Parent root = loader.load();

            ContractManageController controller = loader.getController();

            controller.setData(contractData, vehicleActive);

            Stage dialog = new Stage();
            dialog.initOwner(contractListView.getScene().getWindow());
            dialog.initModality(Modality.APPLICATION_MODAL);
            dialog.setAlwaysOnTop(true);
            dialog.setResizable(false);
            dialog.setTitle("Detaily kontraktu");
            dialog.setScene(new Scene(root));
            dialog.showAndWait();
            loadPage(vehicleId);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void openRepairDetails(RepairData repair) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/upjs/ewheel/view/forms/maintenanceDetails.fxml"));
            Parent root = loader.load();

            MaintenanceManageController controller = loader.getController();

            controller.setData(vehicleId, repair, vehicleActive);

            Stage dialog = new Stage();
            dialog.initOwner(maintenanceListView.getScene().getWindow());
            dialog.initModality(Modality.APPLICATION_MODAL);
            dialog.setAlwaysOnTop(true);
            dialog.setResizable(false);
            dialog.setTitle("Detaily servisu");
            dialog.setScene(new Scene(root));
            dialog.showAndWait();
            loadPage(vehicleId);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    void setData(VehicleData vehicleData) {
        displayedVehicle = vehicleData;
        vehicleId = vehicleData.uuid();
        vehicleActive = vehicleData.active();
        FieldUtil.setAvailable(vehicleActive, saveButton, deactivateButton, addNewContractButton, addMaintenanceAction);
        FieldUtil.setDisabled(!vehicleActive, 0.9, vehicleModelTextField, licencePlateTextField,
                vehicleCategoryChoiceBox, currentKm, lastSTK, lastOilChnage, nextOilChangeKm, nextOilChnageDate);

        sceneLabel.setText(vehicleData.name());
        vehicleModelTextField.setText(vehicleData.name());
        licencePlateTextField.setText(vehicleData.licencePlate());
        vehicleCategoryChoiceBox.setValue(vehicleData.category());
        currentKm.setText(vehicleData.kilometers().toPlainString());

        lastSTK.setText(vehicleData.lastStk().format(DATE_FORMATER));
        boolean inspectionDue = vehicleData.isStkDue(LocalDate.now());
        stkDue.setVisible(inspectionDue);
        stkDue.setManaged(inspectionDue);
        loadPage(vehicleId);
    }

    void loadPage(UUID vehicleId) {
        contractsData.setAll(contractDao.findAllById(vehicleId));
        repairsData.setAll(repairDao.findAllById(vehicleId));
        var lastOilChange = repairsData.stream()
                .filter(repair -> repair.title() == Title.OIL_CHANGE)
                .findFirst()
                .map(RepairData::repair_date);
        lastOilChnage.setText(lastOilChange.map(date -> date.format(DATE_FORMATER)).orElse("N/A"));
        var last_stk_date = repairsData.stream()
                .filter(repair -> repair.title() == Title.TECHNICAL_INSPECTION_STK)
                .findFirst()
                .map(RepairData::repair_date);
        lastSTK.setText(last_stk_date.map(date -> date.format(DATE_FORMATER)).orElse("N/A"));
        Vehicle vehicle = vehiclesDao.findById(vehicleId);
        var schedule = vehicle == null ? new OilChangeSchedule(null, null)
                : new OilChangeSchedule(vehicle.nextOilChangeDate(), vehicle.nextOilChangeKilometers());
        var dueOdometer = schedule.dueOdometer();
        var dueDate = schedule.dueDate();
        nextOilChangeKm.setText(dueOdometer == null ? "N/A" : dueOdometer.toPlainString());
        nextOilChnageDate.setText(dueDate == null ? "N/A" : dueDate.format(DATE_FORMATER));
        boolean due = vehicle != null && schedule.isDue(LocalDate.now(), vehicle.kilometers());
        oilChangeDue.setVisible(due);
        oilChangeDue.setManaged(due);
    }

}

