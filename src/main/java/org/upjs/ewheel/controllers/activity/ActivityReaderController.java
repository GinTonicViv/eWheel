package org.upjs.ewheel.controllers.activity;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.util.StringConverter;
import org.controlsfx.control.CheckComboBox;
import org.upjs.ewheel.DaoFactory;
import org.upjs.ewheel.cells.EWheelListCell;
import org.upjs.ewheel.users.UserData;
import org.upjs.ewheel.users.activity.Activity;
import org.upjs.ewheel.users.activity.ActivityDao;
import org.upjs.ewheel.users.activity.ActivityData;
import org.upjs.ewheel.users.activity.ActivityStatus;
import org.upjs.ewheel.vehicles.Sorting;

import java.io.IOException;
import java.util.*;

public class ActivityReaderController {

    private final ActivityDao activityDao = DaoFactory.INSTANCE.getActivityDao();

    private static final int PAGE_SIZE = 10;
    private int page = 1;
    private int totalPages = 1;
    private Sorting appliedSorting;
    private List<UUID> appliedUserIds = List.of();
    private List<ActivityStatus> appliedStatuses = List.of();

    private HashMap<UUID, String> userNamesById;

    @FXML
    private VBox root;

    @FXML
    private CheckComboBox<Map.Entry<UUID, String>> userSelection;

    @FXML
    private CheckComboBox<ActivityStatus> activitySelection;

    @FXML
    private ChoiceBox<Sorting> sortChoiceBox;

    @FXML
    private ListView<ActivityData> activityListView;

    @FXML
    private GridPane activityListHeader;

    @FXML
    private StackPane previousPageStackPaneButton;

    @FXML
    private StackPane nextPageStackPaneButton;

    @FXML
    private Label currentPage;

    @FXML
    private Label pageCount;

    @FXML
    private void initialize() {
        activityListView.setCellFactory(lv ->
                new EWheelListCell<ActivityData>(
                        "/org/upjs/ewheel/view/items/activityItem.fxml",
                        this::openDetials
                ) {
                    @Override
                    protected void layoutChildren() {
                        if (getGraphic() instanceof Region row) {
                            row.setPrefWidth(Math.max(0, getWidth() - snappedLeftInset() - snappedRightInset()));
                        }
                        super.layoutChildren();
                        if (getGraphic() instanceof Region row && row.getWidth() > 0) {
                            double left = activityListView.getInsets().getLeft() + row.getLayoutX();
                            double right = Math.max(0, activityListView.getWidth() - left - row.getWidth());
                            var padding = new Insets(0, right, 0, left);
                            if (!padding.equals(activityListHeader.getPadding())) {
                                activityListHeader.setPadding(padding);
                            }
                        }
                    }
                });

        sortChoiceBox.setItems(FXCollections.observableArrayList(Sorting.values()));
        activitySelection.getItems().setAll(FXCollections.observableArrayList(ActivityStatus.values()));

        //
        List<ActivityData> activities = activityDao.findAll(null, null, null, null, null);
        userNamesById = new HashMap<>();
        activities.forEach(activity -> userNamesById.put(activity.user_id(), activity.user_full_name()));

        userSelection.setConverter(new StringConverter<Map.Entry<UUID, String>>() {
            @Override
            public String toString(Map.Entry<UUID, String> user) {
                return user == null ? "" : user.getValue();
            }

            @Override
            public Map.Entry<UUID, String> fromString(String string) {
                return null;
            }
        });

        userSelection.getItems().setAll(userNamesById.entrySet());


        loadPage();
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
        appliedUserIds = userSelection.getCheckModel().getCheckedItems().stream()
                .map(Map.Entry::getKey)
                .toList();
        appliedStatuses = List.copyOf(activitySelection.getCheckModel().getCheckedItems());
        appliedSorting = sortChoiceBox.getValue();
        page = 1;
        loadPage();
    }

    @FXML
    private void onPreviousPage(MouseEvent event) {
        if (page > 1) {
            page--;
            loadPage();
        }
    }

    @FXML
    private void onNextPage(MouseEvent event) {
        if (page < totalPages) {
            page++;
            loadPage();
        }
    }

    private void loadPage() {
        int records = activityDao.countAll(appliedUserIds, appliedStatuses);
        totalPages = Math.max(1, (records + PAGE_SIZE - 1) / PAGE_SIZE);
        page = Math.min(page, totalPages);

        int offset = (page - 1) * PAGE_SIZE;
        activityListView.getItems().setAll(
                activityDao.findAll(PAGE_SIZE, offset, appliedUserIds, appliedStatuses, appliedSorting));

        currentPage.setText(String.valueOf(page));
        pageCount.setText(String.valueOf(totalPages));
        previousPageStackPaneButton.setDisable(page == 1);
        nextPageStackPaneButton.setDisable(page == totalPages);
    }
}
