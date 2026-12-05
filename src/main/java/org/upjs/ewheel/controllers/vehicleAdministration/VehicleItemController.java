package org.upjs.ewheel.controllers.vehicleAdministration;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import org.upjs.ewheel.cells.CellDataController;
import org.upjs.ewheel.vehicles.VehicleData;

public class VehicleItemController implements CellDataController<VehicleData> {

    @FXML
    private Label inUseLabel;

    @FXML
    private Label isOnTripLabel;

    @FXML
    private Label nextOilChangeNumberDateLabel;

    @FXML
    private Label nextStkDateLabel;

    @FXML
    private Label odometerLabel;

    @FXML
    private Label vehicleModelLabel;

    private VehicleData vehicleData;

    @Override
    public void setData(VehicleData data) {
        vehicleData = data;
        vehicleModelLabel.setText(vehicleData.name());
        odometerLabel.setText(vehicleData.kilometers() + " km");
        nextOilChangeNumberDateLabel.setText(vehicleData.nextOilChangeKilometers() + " km, " + vehicleData.nextOilChangeDate());
        nextStkDateLabel.setText(String.valueOf(vehicleData.lastStk()));
        isOnTripLabel.setText(vehicleData.in_terrain() ? "Vo výjazde" : "Voľné");
        inUseLabel.setText(vehicleData.active() ? "Aktívne" : "Neaktívne");
    }
}
