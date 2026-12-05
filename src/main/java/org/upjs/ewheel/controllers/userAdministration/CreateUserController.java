package org.upjs.ewheel.controllers.userAdministration;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.shape.SVGPath;
import javafx.stage.Stage;
import javafx.util.StringConverter;
import org.springframework.cglib.proxy.Factory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.upjs.ewheel.DaoFactory;
import org.upjs.ewheel.users.Role;
import org.upjs.ewheel.users.User;
import org.upjs.ewheel.users.UsersDao;

import java.net.URL;
import java.sql.Date;
import java.util.ResourceBundle;
import java.util.UUID;

public class CreateUserController {

    private final UsersDao usersDao = DaoFactory.INSTANCE.getUsersDao();

    @FXML
    private ResourceBundle resources;

    @FXML
    private Button addUserButton;

    @FXML
    private URL location;

    @FXML
    private TextField lastNameTextField;

    @FXML
    private TextField nameTextField;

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
    private ChoiceBox<Role> roleChoiceBox;

    @FXML
    private Label sceneLabel;

    @FXML
    void addNewUser(ActionEvent event) throws Exception {
        if(emailTextField.getText() == null || nameTextField.getText() == null || lastNameTextField.getText() == null || roleChoiceBox.getValue() == null || generatedPasswordField.getText() == null || birthdateDatePicker.getValue() == null){
            throw new Exception("Chybaju data");
        }
        if(usersDao.findByEmail(emailTextField.getText()) != null){
            throw new Exception("Uz je ucet s tym emailom");
        }
        usersDao.create(new User(UUID.randomUUID(), emailTextField.getText(), nameTextField.getText(), lastNameTextField.getText(), roleChoiceBox.getValue(), generatedPasswordField.getText(), true, Date.valueOf(birthdateDatePicker.getValue())));

        Stage stage = (Stage) addUserButton.getScene().getWindow();
        stage.close();
    }

    @FXML
    void generatePassword(ActionEvent event) {

    }

    @FXML
    void onShowPassword(MouseEvent event) {

    }

    @FXML
    void initialize() {
        assert birthdateDatePicker != null : "fx:id=\"birthdateDatePicker\" was not injected: check your FXML file 'user.fxml'.";
        assert emailTextField != null : "fx:id=\"emailTextField\" was not injected: check your FXML file 'user.fxml'.";
        assert employeeFromDatePIcker != null : "fx:id=\"employeeFromDatePIcker\" was not injected: check your FXML file 'user.fxml'.";
        assert errorMessage != null : "fx:id=\"errorMessage\" was not injected: check your FXML file 'user.fxml'.";
        assert eyeIcon != null : "fx:id=\"eyeIcon\" was not injected: check your FXML file 'user.fxml'.";
        assert generatedPasswordField != null : "fx:id=\"generatedPasswordField\" was not injected: check your FXML file 'user.fxml'.";
        assert isActiveCheckBox != null : "fx:id=\"isActiveCheckBox\" was not injected: check your FXML file 'user.fxml'.";
        assert roleChoiceBox != null : "fx:id=\"roleChoiceBox\" was not injected: check your FXML file 'user.fxml'.";
        assert sceneLabel != null : "fx:id=\"sceneLabel\" was not injected: check your FXML file 'user.fxml'.";

        roleChoiceBox.setConverter(new StringConverter<Role>() {
            @Override
            public String toString(Role role) {
                return role == null ? "" : role.name();
            }

            @Override
            public Role fromString(String string) {
                return null;
            }
        });
        roleChoiceBox.setItems(FXCollections.observableArrayList(Role.values()));

    }

}

