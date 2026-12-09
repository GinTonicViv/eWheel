package org.upjs.ewheel.controllers.userAdministration;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.shape.SVGPath;
import javafx.stage.Stage;
import javafx.util.StringConverter;
import org.apache.commons.lang3.RandomStringUtils;
import org.controlsfx.control.CheckComboBox;
import org.upjs.ewheel.AuthUtils;
import org.upjs.ewheel.DaoFactory;
import org.upjs.ewheel.controllers.login.auth.Principal;
import org.upjs.ewheel.users.Role;
import org.upjs.ewheel.users.User;
import org.upjs.ewheel.users.UsersDao;
import org.upjs.ewheel.users.activity.Activity;
import org.upjs.ewheel.users.activity.ActivityDao;
import org.upjs.ewheel.users.activity.ActivityStatus;
import org.upjs.ewheel.users.driving_licence_rights.LicenceCategory;
import org.upjs.ewheel.users.driving_licence_rights.DrivingLicenceRightsDao;
import org.upjs.ewheel.users.driving_licence_rights.DrivingLicenseRights;

import java.net.URL;
import java.sql.Date;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;
import java.util.ResourceBundle;
import java.util.UUID;

public class CreateUserController {

    private final UsersDao usersDao = DaoFactory.INSTANCE.getUsersDao();
    private final DrivingLicenceRightsDao drivingLicenceRightsDao = DaoFactory.INSTANCE.getDrivingLicenseRightsDao();
    private final ActivityDao activityDao = DaoFactory.INSTANCE.getActivityDao();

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
    private CheckComboBox<LicenceCategory> drivingLicencesCheckComboBox;

    @FXML
    private GridPane formGridPane;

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
    private TextField visiblePasswordField;

    @FXML
    private Label sceneLabel;

    @FXML
    void addNewUser(ActionEvent event) throws Exception {
        if(emailTextField.getText() == null || nameTextField.getText() == null || lastNameTextField.getText() == null || roleChoiceBox.getValue() == null || generatedPasswordField.getText() == null || birthdateDatePicker.getValue() == null){
            errorMessage.setVisible(true);
            errorMessage.setText("Vyplňte prosím všetky políčka!");
            throw new Exception("Chybaju data");
        }

        if(usersDao.findByEmail(emailTextField.getText()) != null){
            errorMessage.setVisible(true);
            errorMessage.setText("Účet s týmto emailom je už vytvorený!");
            throw new Exception("Uz je ucet s tym emailom");
        }

        List<LicenceCategory> selected = drivingLicencesCheckComboBox.getCheckModel().getCheckedItems();
        if(selected.isEmpty()){
            errorMessage.setVisible(true);
            errorMessage.setText("Neboli vybraté vodičské oprávnenia!");
            throw new Exception("driving rights nie su vybrate");
        }

        UUID generatedUUID = UUID.randomUUID();
        usersDao.create(new User(generatedUUID, emailTextField.getText(), nameTextField.getText(), lastNameTextField.getText(), roleChoiceBox.getValue(), generatedPasswordField.getText(), true, Date.valueOf(birthdateDatePicker.getValue())));

        for (LicenceCategory licenceCategory : selected) {
            drivingLicenceRightsDao.create(new DrivingLicenseRights(UUID.randomUUID(), licenceCategory, generatedUUID));
        }

        Activity logActivity = new Activity(UUID.randomUUID(), "Vytvorenie noveho usera:" + nameTextField.getText(), AuthUtils.getUUID(), ActivityStatus.CREATED.name(), Timestamp.valueOf(LocalDateTime.now()));
        activityDao.create(logActivity);

        Stage stage = (Stage) addUserButton.getScene().getWindow();
        stage.close();

    }

    //zdroj: Stackoverflow
    //https://commons.apache.org/proper/commons-lang/apidocs/org/apache/commons/lang3/RandomStringUtils.html
    @FXML
    void generatePassword(ActionEvent event) {
        StringBuilder password = new StringBuilder();
        for (int i = 0; i < 8; i++) {
            password.append(RandomStringUtils.random(1, "abefprqABCDEFGHQ12690"));
        }
        generatedPasswordField.setText(password.toString());
    }

    @FXML
    void onShowPassword(MouseEvent event) {
        boolean show = !visiblePasswordField.isVisible();
        visiblePasswordField.setVisible(show);
        generatedPasswordField.setVisible(!show);
    }

    @FXML
    void initialize() {
        assert birthdateDatePicker != null : "fx:id=\"birthdateDatePicker\" was not injected: check your FXML file 'user.fxml'.";
        assert emailTextField != null : "fx:id=\"emailTextField\" was not injected: check your FXML file 'user.fxml'.";
        assert errorMessage != null : "fx:id=\"errorMessage\" was not injected: check your FXML file 'user.fxml'.";
        assert eyeIcon != null : "fx:id=\"eyeIcon\" was not injected: check your FXML file 'user.fxml'.";
        assert generatedPasswordField != null : "fx:id=\"generatedPasswordField\" was not injected: check your FXML file 'user.fxml'.";
        assert isActiveCheckBox != null : "fx:id=\"isActiveCheckBox\" was not injected: check your FXML file 'user.fxml'.";
        assert roleChoiceBox != null : "fx:id=\"roleChoiceBox\" was not injected: check your FXML file 'user.fxml'.";
        assert sceneLabel != null : "fx:id=\"sceneLabel\" was not injected: check your FXML file 'user.fxml'.";

        errorMessage.setText("");
        errorMessage.setVisible(false);

        drivingLicencesCheckComboBox.setConverter(new StringConverter<LicenceCategory>() {
            @Override
            public String toString(LicenceCategory dlr) {
                return dlr == null ? "" : dlr.name().toString();
            }

            @Override
            public LicenceCategory fromString(String string) {
                return null;
            }
        });
        drivingLicencesCheckComboBox.getItems().addAll(LicenceCategory.values());

        //vytvorenie textfieldu a nastavenie polohy
        visiblePasswordField = new TextField();
        visiblePasswordField.setFont(generatedPasswordField.getFont());
        visiblePasswordField.textProperty().bindBidirectional(generatedPasswordField.textProperty());
        visiblePasswordField.setVisible(false);
        GridPane.setConstraints(visiblePasswordField, 1, 7);
        formGridPane.getChildren().add(visiblePasswordField);

        roleChoiceBox.setItems(FXCollections.observableArrayList(Role.values()));

    }

}

