package org.upjs.ewheel.controllers.mainPage;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;

import org.springframework.security.core.context.SecurityContextHolder;
import org.upjs.ewheel.AuthUtils;
import org.upjs.ewheel.DaoFactory;
import org.upjs.ewheel.trips.TripsDao;
import org.upjs.ewheel.users.Role;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.Objects;

public class MainPageController {

    private final TripsDao tripsDao = DaoFactory.INSTANCE.getTripsDao();

    @FXML
    private StackPane contentPane;

    @FXML
    private StackPane dashboardButton;

    @FXML
    private StackPane tripsApprovalsButton;

    @FXML
    private StackPane tripsBookButton;

    @FXML
    private StackPane vehicleAdministrationButton;

    @FXML
    private StackPane userAdministrationButton;

    @FXML
    private StackPane activitiesButton;

    @FXML
    private StackPane userIcon;

    @FXML
    private HBox dashboardNavButton;

    @FXML
    private Label fullNameLabel;

    @FXML
    private Label sceneNameTitle;

    @FXML
    private HBox menuBar;

    @FXML
    private HBox tripAprovalNavButton;

    @FXML
    private HBox tripsBookNavButton;

    @FXML
    private ImageView userAvatarImage;

    @FXML
    private HBox vehicleAdministrationNavButton;

    public void showDashboard() {
        setContent("dashboard.fxml");
        sceneNameTitle.setText("Prehľad");
    }

    public void showVehicleAdministration() {
        setContent("vehicleAdministration.fxml");
        sceneNameTitle.setText("Administrácia vozidiel");
    }

    public void showTripsBook() {
        setContent("tripsBook.fxml");
        sceneNameTitle.setText("Kniha výjazdov");
    }

    public void showTripApproval() {
        setContent("tripApprovals.fxml");
        sceneNameTitle.setText("Schvaľovanie výjazdov");
    }

    public void showUserAdministration() {
        setContent("userAdministration.fxml");
        sceneNameTitle.setText("Správa používateľov");
    }

    public void showActivities() {
        setContent("activityReader.fxml");
        sceneNameTitle.setText("Aktivity");
    }

    // Handlery na vnútorných HBox-och; event konzumujeme, aby sa nespustil aj handler vonkajšieho StackPane
    @FXML
    void showDashboard(MouseEvent event) {
        showDashboard();
    }

    @FXML
    void showTripApproval(MouseEvent event) {
        showTripApproval();
    }

    @FXML
    void showTripsBook(MouseEvent event) {
        showTripsBook();
    }

    @FXML
    void showVehicleAdministration(MouseEvent event) {
        showVehicleAdministration();
    }

    // Handlery na vonkajších StackPane tlačidlách (klik mimo vnútorného HBox, napr. na okraji)
    @FXML
    void onDashBoard(MouseEvent event) {
        showDashboard();
    }

    @FXML
    void onTripApprovals(MouseEvent event) {
        showTripApproval();
    }

    @FXML
    void onTripsBook(MouseEvent event) {
        showTripsBook();
    }

    @FXML
    void onVehicleAdministration(MouseEvent event) {
        showVehicleAdministration();
    }

    @FXML
    void onUserAdministration(MouseEvent event) {
        showUserAdministration();
    }

    @FXML
    void onActivities(MouseEvent event) {
        showActivities();
    }

    @FXML
    void initialize() {
        boolean isAdmin = AuthUtils.hasRole(Role.ADMIN);

        //pokial prihlaseny pouzivatel nie je admin nema prisup k admin casti
        if (!isAdmin) {
            tripsApprovalsButton.setVisible(false);
            vehicleAdministrationButton.setVisible(false);
            userAdministrationButton.setVisible(false);
            activitiesButton.setVisible(false);
            activitiesButton.setVisible(false);
        }

        fullNameLabel.setText(AuthUtils.getUsername());
    }

    public void setContent(String fxmlName) {
        try {
            Parent view = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/org/upjs/ewheel/view/" + fxmlName)));
            contentPane.getChildren().setAll(view);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
