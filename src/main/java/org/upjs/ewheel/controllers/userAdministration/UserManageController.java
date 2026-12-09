package org.upjs.ewheel.controllers.userAdministration;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.shape.SVGPath;
import javafx.stage.Stage;
import javafx.util.converter.LocalDateStringConverter;
import org.apache.commons.lang3.RandomStringUtils;
import org.controlsfx.control.CheckComboBox;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.upjs.ewheel.AuthUtils;
import org.upjs.ewheel.DaoFactory;
import org.upjs.ewheel.users.Role;
import org.upjs.ewheel.users.User;
import org.upjs.ewheel.users.UserData;
import org.upjs.ewheel.users.UsersDao;
import org.upjs.ewheel.users.activity.Activity;
import org.upjs.ewheel.users.activity.ActivityDao;
import org.upjs.ewheel.users.activity.ActivityStatus;
import org.upjs.ewheel.users.driving_licence_rights.DrivingLicenceRightsDao;
import org.upjs.ewheel.users.driving_licence_rights.DrivingLicenseRights;
import org.upjs.ewheel.users.driving_licence_rights.LicenceCategory;
import org.w3c.dom.Text;

import java.net.URL;
import java.sql.Date;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import java.util.UUID;

public class UserManageController {
    private final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd.MM.yyyy");
    private final UsersDao usersDao = DaoFactory.INSTANCE.getUsersDao();
    private final DrivingLicenceRightsDao drivingLicenceRightsDao = DaoFactory.INSTANCE.getDrivingLicenseRightsDao();
    private final ActivityDao activityDao = DaoFactory.INSTANCE.getActivityDao();
    private UUID userId;

    @FXML
    private TextField emailTextField;

    @FXML
    private Label errorMessage;

    @FXML
    private SVGPath eyeIcon;

    @FXML
    private Label userNameLabel;

    @FXML
    private TextField userFirstNameTextField;

    @FXML
    private GridPane formGridPane;

    @FXML
    private TextField userLastNameTextField;

    @FXML
    private Button saveItem;

    @FXML
    private DatePicker birthdateDatePicker;

    @FXML
    private ChoiceBox<Role> roleChoiceBox;

    @FXML
    private CheckComboBox<LicenceCategory> drivingLicenceComboBox;

    @FXML
    private CheckBox isActiveCheckBox;

    @FXML
    private PasswordField generatedPasswordField;
    private TextField visiblePasswordField;

    @FXML
    void onSaveUser(ActionEvent event) throws Exception {
        if(userFirstNameTextField.getText().isEmpty() || userLastNameTextField.getText().isEmpty() || emailTextField.getText().isEmpty() || birthdateDatePicker.getValue() == null || roleChoiceBox.getValue() == null) {
            errorMessage.setText("Prosím vyplňte všetky povinné polia!");
            errorMessage.setVisible(true);
            throw new Exception("niesu vyplnene polia");
        }

        usersDao.update(new User(userId, emailTextField.getText(), userFirstNameTextField.getText(), userLastNameTextField.getText(), roleChoiceBox.getValue(), null, isActiveCheckBox.isSelected(), Date.valueOf(birthdateDatePicker.getValue())));

        List<LicenceCategory> selected = drivingLicenceComboBox.getCheckModel().getCheckedItems();
        if(selected.isEmpty()){
            errorMessage.setVisible(true);
            errorMessage.setText("Neboli vybraté vodičské oprávnenia!");
            throw new Exception("driving rights nie su vybrate");
        }

        //odstranime stare license categories
        drivingLicenceRightsDao.removeForUser(userId);

        //nacitanie novych lincense categories
        for (LicenceCategory licenceCategory : selected) {
            drivingLicenceRightsDao.create(new DrivingLicenseRights(UUID.randomUUID(), licenceCategory, userId));
        }

        if(!generatedPasswordField.getText().equals("")) {
            usersDao.resetPassword(userId,  generatedPasswordField.getText());
        }

        Activity logActivity = new Activity(UUID.randomUUID(), "Uprava pouzivatela:" + userFirstNameTextField.getText(), AuthUtils.getUUID(), ActivityStatus.CREATED.name(), Timestamp.valueOf(LocalDateTime.now()));
        activityDao.create(logActivity);

        Stage stage = (Stage) saveItem.getScene().getWindow();
        stage.close();
    }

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
        birthdateDatePicker.setConverter(new LocalDateStringConverter(DATE_FORMAT, DATE_FORMAT));

        drivingLicenceComboBox.getItems().setAll(FXCollections.observableArrayList(LicenceCategory.values()));
        roleChoiceBox.setItems(FXCollections.observableArrayList(Role.values()));

        errorMessage.setVisible(false);
        isActiveCheckBox.selectedProperty().addListener((observable,
                                                            oldValue,
                                                            newValue) -> {
            if (isActiveCheckBox.isSelected()) {
                isActiveCheckBox.setText("Áno");
            } else {
                isActiveCheckBox.setText("Nie");
            }
        });

        //vytvorenie textfieldu a nastavenie polohy
        visiblePasswordField = new TextField();
        visiblePasswordField.setFont(generatedPasswordField.getFont());
        visiblePasswordField.textProperty().bindBidirectional(generatedPasswordField.textProperty());
        visiblePasswordField.setVisible(false);
        GridPane.setConstraints(visiblePasswordField, 1, 7);
        formGridPane.getChildren().add(visiblePasswordField);
    }

    public void setData(UserData userData) {
        userNameLabel.setText("Používateľ: " + userData.name() + " " + userData.last_name());
        fillData(userData);
    }

    void fillData(UserData userData) {
        userId = userData.uuid();
        userFirstNameTextField.setText(userData.name());
        userLastNameTextField.setText(userData.last_name());
        birthdateDatePicker.setValue(userData.birthdate());
        roleChoiceBox.setValue(userData.role());
        isActiveCheckBox.setSelected(userData.is_active());
        emailTextField.setText(userData.email());
        drivingLicenceComboBox.getItems().setAll(LicenceCategory.values());
        List<DrivingLicenseRights> drivingLicenseRights = drivingLicenceRightsDao.findUsersRights(userData.uuid());
        List<LicenceCategory> licenceCategories = new ArrayList<>();
        for (DrivingLicenseRights dlr : drivingLicenseRights) {
            licenceCategories.add(dlr.licenceCategory());
        }
        licenceCategories.forEach(drivingLicenceComboBox.getCheckModel()::check);
    }
}

