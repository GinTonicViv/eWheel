package org.upjs.ewheel.controllers.userAdministration;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import javafx.util.StringConverter;
import javafx.util.converter.LocalDateStringConverter;
import org.apache.commons.lang3.RandomStringUtils;
import org.controlsfx.control.CheckComboBox;
import org.upjs.ewheel.AuthUtils;
import org.upjs.ewheel.DaoFactory;
import org.upjs.ewheel.FieldUtil;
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
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.List;
import java.util.ResourceBundle;
import java.util.UUID;

public class CreateUserController {

    private static final DateTimeFormatter DATE_FORMAT =
            DateTimeFormatter.ofPattern("dd.MM.uuuu").withResolverStyle(ResolverStyle.STRICT);

    private final UsersDao usersDao = DaoFactory.INSTANCE.getUsersDao();
    private final DrivingLicenceRightsDao drivingLicenceRightsDao = DaoFactory.INSTANCE.getDrivingLicenseRightsDao();
    private final ActivityDao activityDao = DaoFactory.INSTANCE.getActivityDao();

    @FXML
    private Button addUserButton;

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
    private PasswordField generatedPasswordField;

    @FXML
    private ChoiceBox<Role> roleChoiceBox;
    private TextField visiblePasswordField;

    @FXML
    private Label sceneLabel;

    @FXML
    void addNewUser(ActionEvent event) {
        errorMessage.setVisible(false);
        try {
            birthdateDatePicker.commitValue();
        } catch (DateTimeParseException e) {
            showFieldError("Zadajte platný dátum narodenia vo formáte DD.MM.RRRR.", birthdateDatePicker);
            return;
        }

        var firstMissing = List.<Control>of(nameTextField, lastNameTextField, birthdateDatePicker,
                roleChoiceBox, emailTextField,
                visiblePasswordField.isVisible() ? visiblePasswordField : generatedPasswordField).stream().filter(FieldUtil::isMissing).findFirst();
        if (firstMissing.isPresent()) {
            showFieldError("Vyplňte prosím všetky povinné polia.", firstMissing.get());
            return;
        }

        String firstName = nameTextField.getText().strip();
        String lastName = lastNameTextField.getText().strip();
        String email = emailTextField.getText().strip();
        if (firstName.length() > 50 || lastName.length() > 50) {
            showFieldError("Meno aj priezvisko môžu mať najviac 50 znakov.",
                    firstName.length() > 50 ? nameTextField : lastNameTextField);
            return;
        }
        if (email.length() > 100 || !email.matches("[^\\s@]+@[^\\s@]+")) {
            showFieldError("Zadajte platnú e-mailovú adresu s najviac 100 znakmi.", emailTextField);
            return;
        }
        if (birthdateDatePicker.getValue().isAfter(LocalDate.now())) {
            showFieldError("Dátum narodenia nesmie byť v budúcnosti.", birthdateDatePicker);
            return;
        }

        List<LicenceCategory> selected = List.copyOf(drivingLicencesCheckComboBox.getCheckModel().getCheckedItems());
        if (selected.isEmpty()) {
            showFieldError("Vyberte aspoň jedno vodičské oprávnenie.", drivingLicencesCheckComboBox);
            return;
        }

        User existing = usersDao.findByEmail(email);
        if (existing != null) {
            showFieldError("Účet s týmto e-mailom už existuje.", emailTextField);
            return;
        }

        UUID generatedUUID = UUID.randomUUID();
        usersDao.create(new User(generatedUUID, email, firstName, lastName, roleChoiceBox.getValue(), generatedPasswordField.getText(), true, Date.valueOf(birthdateDatePicker.getValue())));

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
        GridPane.setConstraints(visiblePasswordField, 1, GridPane.getRowIndex(generatedPasswordField));
        formGridPane.getChildren().add(visiblePasswordField);

        roleChoiceBox.setItems(FXCollections.observableArrayList(Role.values()));

    }

}

