package org.upjs.ewheel.controllers.activity;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import org.upjs.ewheel.cells.CellDataController;
import org.upjs.ewheel.users.activity.ActivityData;

import java.time.format.DateTimeFormatter;

public class ActivityItemController implements CellDataController<ActivityData> {

    final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd.MM.yyyy hh:mm:ss");

    @FXML
    private Label activityTimestamp;

    @FXML
    private Label userFullName;

    @FXML
    private Label userRole;

    @FXML
    private Label activityType;

    @FXML
    private void initialize() {

    }

    @Override
    public void setData(ActivityData data) {
        activityTimestamp.setText(data.created_at().format(DATE_FORMAT));
        userFullName.setText(data.user_full_name());
        userRole.setText(data.user_role().toString());
        activityType.setText(data.activityStatus().toString());
    }
}
