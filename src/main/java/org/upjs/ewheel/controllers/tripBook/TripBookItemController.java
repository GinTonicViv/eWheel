package org.upjs.ewheel.controllers.tripBook;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;

import java.net.URL;
import java.util.ResourceBundle;

public class TripBookItemController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private ImageView approvalIcon;

    @FXML
    private Label requestTimeLabel;

    @FXML
    private Label userFullNameLabel;

    @FXML
    private Label vehicleModelLabel;

    @FXML
    void initialize() {
        assert approvalIcon != null : "fx:id=\"approvalIcon\" was not injected: check your FXML file 'tripBookItem.fxml'.";
        assert requestTimeLabel != null : "fx:id=\"requestTimeLabel\" was not injected: check your FXML file 'tripBookItem.fxml'.";
        assert userFullNameLabel != null : "fx:id=\"userFullNameLabel\" was not injected: check your FXML file 'tripBookItem.fxml'.";
        assert vehicleModelLabel != null : "fx:id=\"vehicleModelLabel\" was not injected: check your FXML file 'tripBookItem.fxml'.";

    }

}
