package org.upjs.ewheel.controllers.userAdministration;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import org.upjs.ewheel.cells.CellDataController;
import org.upjs.ewheel.users.UserData;

import java.util.stream.Collectors;

public class UserItemController implements CellDataController<UserData> {

    @FXML
    private Label drivingLicencesLabel;

    @FXML
    private Label userFirstNameLabel;

    @FXML
    private Label userLastNameLabel;

    @FXML
    private Label userRole;

    private UserData userData;

    @Override
    public void setData(UserData data) {
        userData = data;
        userFirstNameLabel.setText(userData.name());
        userLastNameLabel.setText(userData.last_name());
        userRole.setText(userData.role().name().equals("ADMIN") ? "Administrator" : "Zamestnanec");
        drivingLicencesLabel.setText(userData.drivingLicenseRights().stream()
                .map(right -> right.category().name())
                .collect(Collectors.joining(", ")));
    }
}
