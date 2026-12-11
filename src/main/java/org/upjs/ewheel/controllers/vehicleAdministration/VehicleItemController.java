package org.upjs.ewheel.controllers.vehicleAdministration;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import org.upjs.ewheel.cells.CellDataController;
import org.upjs.ewheel.vehicles.VehicleData;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class VehicleItemController implements CellDataController<VehicleData> {

    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd.MM.yyyy");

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
        var schedule = vehicleData.oilChangeSchedule();
        var dueOdometer = schedule.dueOdometer();
        var dueDate = schedule.dueDate();
        LocalDate today = LocalDate.now();
        String due = schedule.isDue(today, vehicleData.kilometers()) ? " (potrebná výmena)" : "";
        nextOilChangeNumberDateLabel.setText((dueOdometer == null ? "N/A" : dueOdometer.toPlainString() + " km")
                + ", " + (dueDate == null ? "N/A" : dueDate) + due);
        LocalDate nextStk = vehicleData.nextStkDate();
        nextStkDateLabel.setText(nextStk == null ? "N/A" : nextStk.format(DATE_FORMAT));
        nextStkDateLabel.setStyle(vehicleData.isStkDue(today) ? "-fx-text-fill: -dusty-red;" : "");
        isOnTripLabel.setText(vehicleData.in_terrain() ? "Na výjazde" : "Voľné");
        inUseLabel.setText(vehicleData.active() ? "Aktívne" : "Neaktívne");
    }
}
