package org.upjs.ewheel.controllers.userAdministration;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import org.upjs.ewheel.cells.CellDataController;

import java.net.URL;
import java.util.ResourceBundle;

public class UserItemController<T> implements CellDataController<T> {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private Label drivingLicencesLabel;

    @FXML
    private Label userFirstNameLabel;

    @FXML
    private Label userLastNameLabel;

    @FXML
    private Label userRole;

    @FXML
    void initialize() {
        assert drivingLicencesLabel != null : "fx:id=\"drivingLicencesLabel\" was not injected: check your FXML file 'userItem.fxml'.";
        assert userFirstNameLabel != null : "fx:id=\"userFirstNameLabel\" was not injected: check your FXML file 'userItem.fxml'.";
        assert userLastNameLabel != null : "fx:id=\"userLastNameLabel\" was not injected: check your FXML file 'userItem.fxml'.";
        assert userRole != null : "fx:id=\"userRole\" was not injected: check your FXML file 'userItem.fxml'.";

    }

    @Override
    public void setData(T data) {

    }
}
