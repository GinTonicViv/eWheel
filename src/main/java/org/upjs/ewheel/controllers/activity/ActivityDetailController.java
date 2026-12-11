package org.upjs.ewheel.controllers.activity;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import org.upjs.ewheel.FieldUtil;
import org.upjs.ewheel.users.activity.ActivityData;

import java.time.format.DateTimeFormatter;

public class ActivityDetailController {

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
    private TextArea bodyMessage;

    @FXML
    private void initialize() {
    }

    public void setData(ActivityData activityData) {
        activityTimestamp.setText(activityData.created_at().format(DATE_FORMAT));
        userFullName.setText(activityData.user_full_name());
        userRole.setText(activityData.user_role().toString());
        activityType.setText(activityData.activityStatus().toString());
        bodyMessage.setText(activityData.body());
        FieldUtil.setDisabled(true, 0.9, bodyMessage);
    }
}
