package org.upjs.ewheel.controllers.userAdministration;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.shape.SVGPath;
import javafx.util.converter.LocalDateStringConverter;
import org.controlsfx.control.CheckComboBox;
import org.upjs.ewheel.DaoFactory;
import org.upjs.ewheel.users.Role;
import org.upjs.ewheel.users.UserData;
import org.upjs.ewheel.users.UsersDao;
import org.upjs.ewheel.users.driving_licence_rights.DrivingLicenceRightsDao;
import org.upjs.ewheel.users.driving_licence_rights.DrivingLicenseRights;
import org.upjs.ewheel.users.driving_licence_rights.LicenceCategory;
import org.w3c.dom.Text;

import java.net.URL;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class UserManageController {
    private final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd.MM.yyyy");
    private final UsersDao usersDao = DaoFactory.INSTANCE.getUsersDao();
    private final DrivingLicenceRightsDao drivingLicenceRightsDao = DaoFactory.INSTANCE.getDrivingLicenseRightsDao();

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
    private TextField userLastNameTextField;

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

    @FXML
    void onSaveUser(ActionEvent event) {

    }

    @FXML
    void generatePassword(ActionEvent event) {

    }

    @FXML
    void onShowPassword(MouseEvent event) {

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
    }

    public void setData(UserData userData) {
        userNameLabel.setText("Používateľ: " + userData.name() + " " + userData.last_name());
        fillData(userData);
    }

    void fillData(UserData userData) {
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

