package org.upjs.ewheel.controllers.userAdministration;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.shape.SVGPath;

public class UserDetailsController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private DatePicker birthdateDatePicker;

    @FXML
    private TextField emailTextField;

    @FXML
    private DatePicker employeeFromDatePIcker;

    @FXML
    private Label errorMessage;

    @FXML
    private SVGPath eyeIcon;

    @FXML
    private PasswordField generatedPasswordField;

    @FXML
    private CheckBox isActiveCheckBox;

    @FXML
    private ChoiceBox<?> roleChoiceBox;

    @FXML
    private Label userNameLabel;

    @FXML
    void addNewUser(ActionEvent event) {

    }

    @FXML
    void generatePassword(ActionEvent event) {

    }

    @FXML
    void onShowPassword(MouseEvent event) {

    }

    @FXML
    void initialize() {
        assert birthdateDatePicker != null : "fx:id=\"birthdateDatePicker\" was not injected: check your FXML file 'userDetails.fxml'.";
        assert emailTextField != null : "fx:id=\"emailTextField\" was not injected: check your FXML file 'userDetails.fxml'.";
        assert employeeFromDatePIcker != null : "fx:id=\"employeeFromDatePIcker\" was not injected: check your FXML file 'userDetails.fxml'.";
        assert errorMessage != null : "fx:id=\"errorMessage\" was not injected: check your FXML file 'userDetails.fxml'.";
        assert eyeIcon != null : "fx:id=\"eyeIcon\" was not injected: check your FXML file 'userDetails.fxml'.";
        assert generatedPasswordField != null : "fx:id=\"generatedPasswordField\" was not injected: check your FXML file 'userDetails.fxml'.";
        assert isActiveCheckBox != null : "fx:id=\"isActiveCheckBox\" was not injected: check your FXML file 'userDetails.fxml'.";
        assert roleChoiceBox != null : "fx:id=\"roleChoiceBox\" was not injected: check your FXML file 'userDetails.fxml'.";
        assert userNameLabel != null : "fx:id=\"userNameLabel\" was not injected: check your FXML file 'userDetails.fxml'.";

    }

}

