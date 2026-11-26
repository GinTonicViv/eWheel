package org.upjs.ewheel.controllers.tripApproval;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;

public class TripApprovalItemController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private ImageView approvalIcon;

    @FXML
    private Label requestTimeLabel;

    @FXML
    private ChoiceBox<?> stateChoiceBox;

    @FXML
    private Label userFullNameLabel;

    @FXML
    private Label vehicleModelLabel;

    @FXML
    void initialize() {
        assert approvalIcon != null : "fx:id=\"approvalIcon\" was not injected: check your FXML file 'tripApprovalItem.fxml'.";
        assert requestTimeLabel != null : "fx:id=\"requestTimeLabel\" was not injected: check your FXML file 'tripApprovalItem.fxml'.";
        assert stateChoiceBox != null : "fx:id=\"stateChoiceBox\" was not injected: check your FXML file 'tripApprovalItem.fxml'.";
        assert userFullNameLabel != null : "fx:id=\"userFullNameLabel\" was not injected: check your FXML file 'tripApprovalItem.fxml'.";
        assert vehicleModelLabel != null : "fx:id=\"vehicleModelLabel\" was not injected: check your FXML file 'tripApprovalItem.fxml'.";

    }

}
