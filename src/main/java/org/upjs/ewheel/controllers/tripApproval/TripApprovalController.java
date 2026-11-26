package org.upjs.ewheel.controllers.tripApproval;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.StackPane;

///analogy from main page controller
public class TripApprovalController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private DatePicker DateToDatePicker;

    @FXML
    private TextField approvalSearchTextField;

    @FXML
    private Label currPageNum;

    @FXML
    private DatePicker dateFromDatePicker;

    @FXML
    private Button filterButton;

    @FXML
    private StackPane nextPageButton;

    @FXML
    private Label pageCount;

    @FXML
    private StackPane previousPageButton;

    @FXML
    private Button saveChangesButton;

    @FXML
    private ListView<?> tripsListView;

    @FXML
    private ChoiceBox<?> userChoiceBox;

    @FXML
    private ChoiceBox<?> vehicleModelChoiceBox;

    @FXML
    void applyFilters(ActionEvent event) {

    }

    @FXML
    void onNextPage(MouseEvent event) {

    }

    @FXML
    void onPreviousPage(MouseEvent event) {

    }

    @FXML
    void onSaveChanges(ActionEvent event) {

    }

    @FXML
    void onSearch(MouseEvent event) {

    }

    @FXML
    void initialize() {
        assert DateToDatePicker != null : "fx:id=\"DateToDatePicker\" was not injected: check your FXML file 'tripApprovals.fxml'.";
        assert approvalSearchTextField != null : "fx:id=\"approvalSearchTextField\" was not injected: check your FXML file 'tripApprovals.fxml'.";
        assert currPageNum != null : "fx:id=\"currPageNum\" was not injected: check your FXML file 'tripApprovals.fxml'.";
        assert dateFromDatePicker != null : "fx:id=\"dateFromDatePicker\" was not injected: check your FXML file 'tripApprovals.fxml'.";
        assert filterButton != null : "fx:id=\"filterButton\" was not injected: check your FXML file 'tripApprovals.fxml'.";
        assert nextPageButton != null : "fx:id=\"nextPageButton\" was not injected: check your FXML file 'tripApprovals.fxml'.";
        assert pageCount != null : "fx:id=\"pageCount\" was not injected: check your FXML file 'tripApprovals.fxml'.";
        assert previousPageButton != null : "fx:id=\"previousPageButton\" was not injected: check your FXML file 'tripApprovals.fxml'.";
        assert saveChangesButton != null : "fx:id=\"saveChangesButton\" was not injected: check your FXML file 'tripApprovals.fxml'.";
        assert tripsListView != null : "fx:id=\"tripsListView\" was not injected: check your FXML file 'tripApprovals.fxml'.";
        assert userChoiceBox != null : "fx:id=\"userChoiceBox\" was not injected: check your FXML file 'tripApprovals.fxml'.";
        assert vehicleModelChoiceBox != null : "fx:id=\"vehicleModelChoiceBox\" was not injected: check your FXML file 'tripApprovals.fxml'.";

    }

}
