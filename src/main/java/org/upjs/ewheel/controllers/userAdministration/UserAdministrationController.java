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
import javafx.scene.layout.StackPane;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.util.StringConverter;
import org.upjs.ewheel.DaoFactory;
import org.upjs.ewheel.cells.EWheelListCell;
import org.upjs.ewheel.users.Role;
import org.upjs.ewheel.users.UserData;
import org.upjs.ewheel.users.UsersDao;
import org.upjs.ewheel.users.driving_licence_rights.Category;
import org.upjs.ewheel.vehicles.Sorting;

import java.io.IOException;
import java.io.UncheckedIOException;

public class UserAdministrationController {

    private final UsersDao usersDao = DaoFactory.INSTANCE.getUsersDao();
    private ObservableList<UserData> usersData = FXCollections.observableArrayList();

    private Integer limit = 20;
    private Integer offset = 0;
    private Integer page = 1;
    private int allRecords = 0;
    private int totalPages = 1;

    @FXML
    private Label currentPage;

    @FXML
    private TextField drivingLicencesTextField;

    @FXML
    private Button filterButton;

    @FXML
    private StackPane nextPageStackPaneBUtton;

    @FXML
    private Label pageCount;

    @FXML
    private StackPane previousPageStackPaneButton;

    @FXML
    private ChoiceBox<Sorting> sortChoiceBox;

    @FXML
    private Button addUserButton;

    @FXML
    private ChoiceBox<Role> userChoiceBox;

    @FXML
    private TextField userSearchTextField;

    @FXML
    private ListView<UserData> usersListView;

    @FXML
    private ChoiceBox<Category> vehicleChoiceBox;

    @FXML
    void initialize() {
        //inicializacia listview zamestnancov
        usersListView.setCellFactory(lv ->
                new EWheelListCell<>(
                        "/org/upjs/ewheel/view/items/userItem.fxml",
                        this::openUserDetails)
        );

        usersListView.setItems(usersData);

        //zle pomenovanie userChoiceBox...malo bzt role
        userChoiceBox.setConverter(new StringConverter<Role>() {
            @Override
            public String toString(Role role) {
                return role == null ? "" : role.name();
            }

            @Override
            public Role fromString(String string) {
                return null;
            }
        });
        userChoiceBox.setItems(FXCollections.observableArrayList(Role.values()));

        //inicializacia select vodicske opravnenie
        vehicleChoiceBox.setConverter(new StringConverter<Category>() {
            @Override
            public String toString(Category category) {
                return category == null ? "" : category.name();
            }

            @Override
            public Category fromString(String string) {
                return null;
            }
        });
        vehicleChoiceBox.setItems(FXCollections.observableArrayList(Category.values()));

        //inicializacia select usporiadanie
        sortChoiceBox.setConverter(new StringConverter<Sorting>() {
            @Override
            public String toString(Sorting s) {
                if (s == null) return "";
                return switch (s) {
                    case ASC -> "Vzostupne";
                    case DESC -> "Zostupne";
                };
            }

            @Override
            public Sorting fromString(String string) {
                return null;
            }
        });
        sortChoiceBox.setItems(FXCollections.observableArrayList(Sorting.values()));

        //prve nacitanie dat a stranokovania (az po naplneni choiceboxov)
        loadPage();
    }

    //nacitanie jednej strany podla aktualnych filtrov + prepocet stranokovania
    private void loadPage() {
        Role selectedRole = userChoiceBox.getValue();
        Category selectedCategory = vehicleChoiceBox.getValue();
        Sorting selectedSort = sortChoiceBox.getValue();

        // celkovy pocet zaznamov s rovnakymi filtrami ako pri datach
        allRecords = usersDao.countAll(selectedRole, selectedCategory, selectedSort);
        totalPages = Math.max(1, (allRecords + limit - 1) / limit);

        // po zmene filtra nesmie strana presiahnut pocet stran
        page = Math.min(Math.max(1, page), totalPages);
        offset = (page - 1) * limit;

        usersData.setAll(usersDao.findAll(limit, offset, selectedRole, selectedCategory, selectedSort));

        currentPage.setText(String.valueOf(page));
        pageCount.setText(String.valueOf(totalPages));
    }

    //aplikovanie filtrov
    @FXML
    void onUseFilters(ActionEvent event) {
        page = 1;
        loadPage();
    }

    @FXML
    void onNextPage(MouseEvent event) {
        if (page >= totalPages) {
            return;
        }
        page++;
        loadPage();
    }

    @FXML
    void onPreviousPage(MouseEvent event) {
        if (page <= 1) {
            return;
        }
        page--;
        loadPage();
    }

    @FXML
    void onSearch(MouseEvent event) {
        // TODO: textove vyhladavanie (meno) - UsersDao zatial nepodporuje text filter
    }

    @FXML
    void onAddNewUser(ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/org/upjs/ewheel/view/forms/user.fxml"));
            Stage dialog = new Stage();
            dialog.initOwner(addUserButton.getScene().getWindow());
            dialog.initModality(Modality.APPLICATION_MODAL);
            dialog.setTitle("Nový používateľ");
            dialog.setScene(new Scene(root));
            dialog.showAndWait();
            loadPage();

        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    @FXML
    void onSaveChanges(ActionEvent actionEvent) {
        // TODO: ulozenie zmien
    }

    void openUserDetails(UserData userData) {
        // todo:
        // Load detail FXML
        // Retrieve detail controller
        // Pass user data to detail controller
        // Open new window
    }
}
