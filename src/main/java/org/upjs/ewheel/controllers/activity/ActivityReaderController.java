package org.upjs.ewheel.controllers.activity;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import org.controlsfx.control.CheckComboBox;
import org.upjs.ewheel.cells.EWheelListCell;
import org.upjs.ewheel.users.UserData;
import org.upjs.ewheel.users.activity.ActivityData;
import org.upjs.ewheel.users.activity.ActivityStatus;
import org.upjs.ewheel.vehicles.Sorting;

import java.io.IOException;

public class ActivityReaderController {

    @FXML
    private VBox root;

    @FXML
    private CheckComboBox<UserData> userSelection;

    @FXML
    private CheckComboBox<ActivityStatus> activitySelection;

    @FXML
    private ChoiceBox<Sorting> sortChoiceBox;

    @FXML
    private ListView<ActivityData> activityListView;

    @FXML
    private StackPane previousPageStackPaneButton;

    @FXML
    private StackPane nextPageStackPaneBUtton;

    @FXML
    private Label currentPage;

    @FXML
    private Label pageCount;

    @FXML
    private void initialize() {
        activityListView.setCellFactory(lv ->
                new EWheelListCell<>(
                        "/org/upjs/ewheel/view/items/activityItem.fxml",
                        this::openDetials
                ));
    }

    private void openDetials(ActivityData activityData) {
        try {
            var loader = new FXMLLoader(getClass().getResource("/org/upjs/ewheel/view/forms/activity.fxml"));
            Parent root = loader.load();

            ActivityDetailController controller = loader.getController();

            controller.setData(activityData);

            Stage dialog = new Stage();
            dialog.initOwner(activityListView.getScene().getWindow());
            dialog.initModality(Modality.APPLICATION_MODAL);
            dialog.setAlwaysOnTop(true);
            dialog.setResizable(false);
            dialog.setTitle("Detaily aktivity");
            dialog.setScene(new Scene(root));
            dialog.showAndWait();

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    private void onApplyFilters(ActionEvent event) {
    }

    @FXML
    private void onPreviousPage(MouseEvent event) {
    }

    @FXML
    private void onNextPage(MouseEvent event) {
    }


}
