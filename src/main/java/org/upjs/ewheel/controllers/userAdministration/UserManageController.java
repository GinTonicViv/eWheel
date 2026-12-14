package org.upjs.ewheel.controllers.userAdministration;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.util.converter.LocalDateStringConverter;
import org.apache.commons.lang3.RandomStringUtils;
import org.controlsfx.control.CheckComboBox;
import org.springframework.dao.DataAccessException;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.upjs.ewheel.AuthUtils;
import org.upjs.ewheel.DaoFactory;
import org.upjs.ewheel.FieldUtil;
import org.upjs.ewheel.controllers.dialog.DeactivateUserDialogController;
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

import java.io.IOException;
import java.net.URL;
import java.sql.Date;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import java.util.UUID;

public class UserManageController {
    private static final DateTimeFormatter DATE_FORMAT =
            DateTimeFormatter.ofPattern("dd.MM.uuuu").withResolverStyle(ResolverStyle.STRICT);
    private final UsersDao usersDao = DaoFactory.INSTANCE.getUsersDao();
    private final DrivingLicenceRightsDao drivingLicenceRightsDao = DaoFactory.INSTANCE.getDrivingLicenseRightsDao();
    private final ActivityDao activityDao = DaoFactory.INSTANCE.getActivityDao();
    private UUID userId;
    private boolean userActive;

    @FXML
    private TextField emailTextField;

    @FXML
    private Label errorMessage;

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
    private Button deactivateUserButton;

    @FXML
    private Button generatePasswordButton;

    @FXML
    private StackPane passwordVisibilityButton;

    @FXML
    private DatePicker birthdateDatePicker;

    @FXML
    private ChoiceBox<Role> roleChoiceBox;

    @FXML
    private CheckComboBox<LicenceCategory> drivingLicenceComboBox;

    @FXML
    private PasswordField generatedPasswordField;
    private TextField visiblePasswordField;

    @FXML
    void onDeactivateUser() {
        Stage userWindow = (Stage) deactivateUserButton.getScene().getWindow();
        try {
            var loader = new FXMLLoader(getClass().getResource("/org/upjs/ewheel/view/dialogs/delete-user-dialog.fxml"));
            Parent confirmationRoot = loader.load();
            DeactivateUserDialogController controller = loader.getController();
            controller.setUserFullName(userFirstNameTextField.getText() + " " + userLastNameTextField.getText());

            Stage dialog = new Stage();
            dialog.initOwner(userWindow);
            dialog.initModality(Modality.APPLICATION_MODAL);
            dialog.setAlwaysOnTop(true);
            dialog.setResizable(false);
            dialog.setTitle("Deaktivácia používateľa");
            dialog.setScene(new Scene(confirmationRoot));
            dialog.showAndWait();
            if (controller.isConfirmed()) {
                usersDao.deactivate(userId);
                userWindow.close();
            }
        } catch (IOException | DataAccessException e) {
            showFieldError("Používateľa sa nepodarilo deaktivovať.", deactivateUserButton);
        }
    }

    @FXML
    void onSaveUser(ActionEvent event) {
        errorMessage.setVisible(false);
        try {
            birthdateDatePicker.commitValue();
        } catch (DateTimeParseException e) {
            showFieldError("Zadajte platný dátum narodenia vo formáte DD.MM.RRRR.", birthdateDatePicker);
            return;
        }

        var firstMissing = List.<Control>of(userFirstNameTextField, userLastNameTextField, birthdateDatePicker,
                roleChoiceBox, emailTextField).stream().filter(FieldUtil::isMissing).findFirst();
        if (firstMissing.isPresent()) {
            showFieldError("Vyplňte prosím všetky povinné polia.", firstMissing.get());
            return;
        }

        String firstName = userFirstNameTextField.getText().strip();
        String lastName = userLastNameTextField.getText().strip();
        String email = emailTextField.getText().strip();
        if (!FieldUtil.isUserNameLengthValid(firstName) || !FieldUtil.isUserNameLengthValid(lastName)) {
            showFieldError("Meno aj priezvisko môžu mať najviac 50 znakov.",
                    !FieldUtil.isUserNameLengthValid(firstName) ? userFirstNameTextField : userLastNameTextField);
            return;
        }
        if (!FieldUtil.isEmailValid(email)) {
            showFieldError("Zadajte platnú e-mailovú adresu s najviac 100 znakmi.", emailTextField);
            return;
        }
        if (birthdateDatePicker.getValue().isAfter(LocalDate.now())) {
            showFieldError("Dátum narodenia nesmie byť v budúcnosti.", birthdateDatePicker);
            return;
        }

        List<LicenceCategory> selected = List.copyOf(drivingLicenceComboBox.getCheckModel().getCheckedItems());
        if (selected.isEmpty()) {
            showFieldError("Vyberte aspoň jedno vodičské oprávnenie.", drivingLicenceComboBox);
            return;
        }

        User existing = usersDao.findByEmail(email);
        if (existing != null && !existing.uuid().equals(userId)) {
            showFieldError("Účet s týmto e-mailom už existuje.", emailTextField);
            return;
        }

        usersDao.update(new User(userId, email, firstName, lastName, roleChoiceBox.getValue(),
                null, userActive, Date.valueOf(birthdateDatePicker.getValue())));


        //odstranime stare license categories
        drivingLicenceRightsDao.removeForUser(userId);

        //nacitanie novych lincense categories
        for (LicenceCategory licenceCategory : selected) {
            drivingLicenceRightsDao.create(new DrivingLicenseRights(UUID.randomUUID(), licenceCategory, userId));
        }

        if (!FieldUtil.isMissing(generatedPasswordField)) {
            usersDao.resetPassword(userId,  generatedPasswordField.getText());
        }

        Activity logActivity = new Activity(UUID.randomUUID(), "Uprava pouzivatela:" + userFirstNameTextField.getText(), AuthUtils.getUUID(), ActivityStatus.CREATED.name(), Timestamp.valueOf(LocalDateTime.now()));
        activityDao.create(logActivity);

        Stage stage = (Stage) saveItem.getScene().getWindow();
        stage.close();
    }

    private void showFieldError(String message, Control field) {
        errorMessage.setText(message);
        errorMessage.setVisible(true);
        field.requestFocus();
    }

    @FXML
    void generatePassword(ActionEvent event) {
        StringBuilder password = new StringBuilder();
        for (int i = 0; i < 8; i++) {
            password.append(RandomStringUtils.random(1, "abefprqABCDEFGHQ12690"));
        }
        generatedPasswordField.setText(password.toString());
    }

    // changuje to visible value v fxml je to cez bind v fxml subore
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

        //vytvorenie textfieldu a nastavenie polohy
        visiblePasswordField = new TextField();
        visiblePasswordField.setFont(generatedPasswordField.getFont());
        visiblePasswordField.textProperty().bindBidirectional(generatedPasswordField.textProperty());
        visiblePasswordField.setVisible(false);
        GridPane.setConstraints(visiblePasswordField, 1, GridPane.getRowIndex(generatedPasswordField));
        formGridPane.getChildren().add(visiblePasswordField);
    }

    public void setData(UserData userData) {
        userNameLabel.setText("Používateľ: " + userData.name() + " " + userData.last_name());
        fillData(userData);
        userActive = userData.is_active();
        FieldUtil.setDisabled(!userActive, 0.9, userFirstNameTextField, userLastNameTextField, emailTextField,
                birthdateDatePicker, roleChoiceBox, drivingLicenceComboBox,
                generatedPasswordField, visiblePasswordField);
        FieldUtil.setAvailable(userActive, saveItem, generatePasswordButton, passwordVisibilityButton, deactivateUserButton);
    }

    void fillData(UserData userData) {
        userId = userData.uuid();
        userFirstNameTextField.setText(userData.name());
        userLastNameTextField.setText(userData.last_name());
        birthdateDatePicker.setValue(userData.birthdate());
        roleChoiceBox.setValue(userData.role());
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

