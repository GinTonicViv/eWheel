package org.upjs.ewheel.controllers.vehicleAdministration;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.StackPane;
import javafx.scene.shape.SVGPath;
import javafx.stage.Modality;
import javafx.stage.Stage;
import org.upjs.ewheel.cells.EWheelListCell;
import org.upjs.ewheel.controllers.vehicleAdministration.contract.ContractManageController;
import org.upjs.ewheel.controllers.vehicleAdministration.maintenance.MaintenanceManageController;
import org.upjs.ewheel.vehicles.Vehicle;
import org.upjs.ewheel.vehicles.VehicleData;
import org.upjs.ewheel.vehicles.contracts.Contract;
import org.upjs.ewheel.vehicles.repairs.Repair;

import java.io.IOException;
import java.net.URL;
import java.time.format.DateTimeFormatter;
import java.util.ResourceBundle;

/// fxml to this controller has a tab pane which also has Contracts and Maintenances, needs to be discussed
public class VehicleManageController {

    private final DateTimeFormatter DATE_FORMATER = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    @FXML
    private SVGPath addMaintenanceButton;

    @FXML
    private StackPane addNewContractButton;

    @FXML
    private ListView<Contract> contractListView;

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
    private ListView<Repair> maintenanceListView;

    @FXML
    private Label nextOilChangeKm;

    @FXML
    private Label nextOilChnageDate;

    @FXML
    private Label sceneLabel;

    @FXML
    private TextField vehicleCategoryTextField;

    @FXML
    private TextField vehicleModelTextField;

    @FXML
    void onDeactivateVehicle(ActionEvent event) {
        //TODO
    }

    @FXML
    void onAddNewContract(MouseEvent event) {
        //TODO
    }

    @FXML
    void onAddNewRepair(MouseEvent event) {
        //TODO
    }

    @FXML
    void onAddVehicle(ActionEvent event) {
        //TODO
    }

    @FXML
    void initialize() {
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
        errorMessage.setVisible(false);
    }

    private void openContractDetail(Contract contract) {
        //TODO
        // save changes
        // MysqlContractDao
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/upjs/ewheel/view/forms/contractDetails.fxml"));
            Parent root = loader.load();

            ContractManageController controller = loader.getController();

            controller.setData(contract);

            Stage dialog = new Stage();
            dialog.initOwner(contractListView.getScene().getWindow());
            dialog.initModality(Modality.APPLICATION_MODAL);
            dialog.setAlwaysOnTop(true);
            dialog.setResizable(false);
            dialog.setTitle("Detaily kontraktu");
            dialog.setScene(new Scene(root));
            dialog.showAndWait();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void openRepairDetails(Repair repair) {
        //TODO
        // save changes
        // MysqlRepairDao
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/upjs/ewheel/view/forms/maintenanceDetails.fxml"));
            Parent root = loader.load();

            MaintenanceManageController controller = loader.getController();

            controller.setData(repair);

            Stage dialog = new Stage();
            dialog.initOwner(maintenanceListView.getScene().getWindow());
            dialog.initModality(Modality.APPLICATION_MODAL);
            dialog.setAlwaysOnTop(true);
            dialog.setResizable(false);
            dialog.setTitle("Detaily servisu");
            dialog.setScene(new Scene(root));
            dialog.showAndWait();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    void setData(VehicleData vehicleData) {
        sceneLabel.setText(vehicleData.name());
        vehicleModelTextField.setText(vehicleData.name());
        licencePlateTextField.setText(vehicleData.licencePlate());
        vehicleCategoryTextField.setText(vehicleData.category().toString());
        currentKm.setText(vehicleData.kilometers().toPlainString());

        // TODO pass vehiclesql dao in order to get latest info for these 4 fields
        lastSTK.setText(vehicleData.lastStk().format(DATE_FORMATER));
        //lastOilChnage.setText();
        nextOilChangeKm.setText(vehicleData.nextOilChangeKilometers().toPlainString());
        nextOilChnageDate.setText(vehicleData.nextOilChangeDate().format(DATE_FORMATER));
    }

}

