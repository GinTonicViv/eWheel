package org.upjs.ewheel.controllers.tripBook;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;

public class TripBookController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private DatePicker DateToDatePicker;

    @FXML
    private Label currentPage;

    @FXML
    private DatePicker dateFromDatePicker;

    @FXML
    private Label pageCount;

    @FXML
    private ChoiceBox<?> statusChoiceBox;

    @FXML
    private TextField tripBookSearchTextField;

    @FXML
    private ListView<?> tripsListView;

    @FXML
    private ChoiceBox<?> userChoiceBox;

    @FXML
    private ChoiceBox<?> vehicleChoiceBox;

    @FXML
    void onAddNewTrip(ActionEvent event) {

    }

    @FXML
    void onNextPage(MouseEvent event) {

    }

    @FXML
    void onPrevousPage(MouseEvent event) {

    }

    @FXML
    void onSearch(MouseEvent event) {

    }

    @FXML
    void initialize() {
        assert DateToDatePicker != null : "fx:id=\"DateToDatePicker\" was not injected: check your FXML file 'tripsBook.fxml'.";
        assert currentPage != null : "fx:id=\"currentPage\" was not injected: check your FXML file 'tripsBook.fxml'.";
        assert dateFromDatePicker != null : "fx:id=\"dateFromDatePicker\" was not injected: check your FXML file 'tripsBook.fxml'.";
        assert pageCount != null : "fx:id=\"pageCount\" was not injected: check your FXML file 'tripsBook.fxml'.";
        assert statusChoiceBox != null : "fx:id=\"statusChoiceBox\" was not injected: check your FXML file 'tripsBook.fxml'.";
        assert tripBookSearchTextField != null : "fx:id=\"tripBookSearchTextField\" was not injected: check your FXML file 'tripsBook.fxml'.";
        assert tripsListView != null : "fx:id=\"tripsListView\" was not injected: check your FXML file 'tripsBook.fxml'.";
        assert userChoiceBox != null : "fx:id=\"userChoiceBox\" was not injected: check your FXML file 'tripsBook.fxml'.";
        assert vehicleChoiceBox != null : "fx:id=\"vehicleChoiceBox\" was not injected: check your FXML file 'tripsBook.fxml'.";

    }

}
