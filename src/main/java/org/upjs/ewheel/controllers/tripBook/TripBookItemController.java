package org.upjs.ewheel.controllers.tripBook;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import org.upjs.ewheel.cells.CellDataController;
import org.upjs.ewheel.trips.TripData;
import org.upjs.ewheel.trips.TripStatus;

import java.net.URL;
import java.time.format.DateTimeFormatter;
import java.util.ResourceBundle;

public class TripBookItemController implements CellDataController<TripData> {

    private final DateTimeFormatter DATE_FORMATER = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    @FXML
    private Label tripReasonLabel;

    @FXML
    private Label destAddressLabel;

    @FXML
    private ImageView approvalIcon;

    @FXML
    private Label requestDateLabel;

    @FXML
    private Label userFullNameLabel;

    @FXML
    private Label vehicleModelLabel;

    @FXML
    void initialize() {
    }

    @Override
    public void setData(TripData tripData) {
        requestDateLabel.setText(tripData.request_time().toLocalDate().format(DATE_FORMATER));
        userFullNameLabel.setText(tripData.userFullName());
        vehicleModelLabel.setText(tripData.vehicleName());
        approvalIcon.setImage(matchIcon(tripData.status()));
        tripReasonLabel.setText(tripData.reason().toString());
        destAddressLabel.setText(tripData.destinationAddress().toString());
    }

    Image matchIcon(TripStatus tripStatus) {
        String filename = switch (tripStatus) {
            case APPROVED -> "green-circle.png";
            case PENDING ->  "yellow-circle.png";
            case DENIED -> "red-circle.png";
        };

        return new Image("/org/upjs/ewheel/icons/pngVer/" + filename);
    }
}
