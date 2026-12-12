package org.upjs.ewheel.controllers.tripApproval;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import org.upjs.ewheel.AuthUtils;
import org.upjs.ewheel.cells.CellDataController;
import org.upjs.ewheel.trips.TripData;
import org.upjs.ewheel.trips.TripStatus;
import org.upjs.ewheel.users.Role;

import java.time.format.DateTimeFormatter;
import java.util.UUID;
import java.util.function.BiConsumer;

public class TripApprovalItemController implements CellDataController<TripData> {

    private final DateTimeFormatter DATE_FORMATER =  DateTimeFormatter.ofPattern("dd.MM.yyyy");

    @FXML
    private ImageView approvalIcon;

    @FXML
    private Label requestTimeLabel;

    @FXML
    private ChoiceBox<TripStatus> stateChoiceBox;

    @FXML
    private Label userFullNameLabel;

    @FXML
    private Label vehicleModelLabel;

    private TripData tripData;
    private boolean loadingData;

    // Callback na status change so the TripApprovalController makes db call
    private BiConsumer<UUID, TripStatus> onStatusChange;

    public void setOnStatusChange(BiConsumer<UUID, TripStatus> callback) {
        this.onStatusChange = callback;
    }

    @FXML
    void initialize() {
        // stav ziadosti meni iba administrator, zamestnanec ho vidi len na citanie
        boolean canChangeStatus = AuthUtils.hasRole(Role.ADMIN);
        stateChoiceBox.setDisable(!canChangeStatus);
        stateChoiceBox.setOpacity(canChangeStatus ? 1.0 : 0.8);
        stateChoiceBox.setItems(FXCollections.observableArrayList(TripStatus.values()));
        stateChoiceBox.valueProperty().addListener((ov, oldValue, newValue) -> {
            if (stateChoiceBox.isDisabled() || loadingData || newValue == null || newValue == oldValue) {
                return;
            }
            updateApprovalIcon(newValue);
            if (onStatusChange != null) {
                onStatusChange.accept(tripData.uuid(), newValue);
            }
        });
    }

    @Override
    public void setData(TripData data) {
        tripData = data;
        requestTimeLabel.setText(tripData.request_time().format(DATE_FORMATER));
        userFullNameLabel.setText(tripData.userFullName());
        vehicleModelLabel.setText(tripData.vehicleName());

        loadingData = true;
        try {
            stateChoiceBox.setValue(data.status());
            updateApprovalIcon(data.status());
        } finally {
            loadingData = false;
        }
    }

    void updateApprovalIcon(TripStatus status) {
        String filename = switch (status) {
            case APPROVED -> "green-circle.png";
            case DENIED -> "red-circle.png";
            case PENDING -> "yellow-circle.png";
        };
        approvalIcon.setImage(new Image("/org/upjs/ewheel/icons/pngVer/" + filename));
    }
}
