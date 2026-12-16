package org.upjs.ewheel.cells;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.ListCell;
import javafx.scene.input.MouseButton;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * A generic ListCell implementation for displaying
 * custom FXML-based cells in a JavaFX ListView.
 * <p>
 * Each cell loads its FXML layout and associated controller
 * only once. When JavaFX reuses the cell, its displayed
 * data is updated without reloading the FXML.
 * <p>
 * The associated FXML controller must implement
 * {@link CellDataController} for the corresponding data type.
 * <p>
 * A callback can be provided to define the action performed
 * when the user double-clicks a non-empty cell.
 *
 * @param <T> the type of data displayed by the cell
 */
public class EWheelListCell<T> extends ListCell<T> {

    /**
     * The root node of the loaded FXML layout.
     * Represents the visual content of the cell.
     */
    private final Parent root;

    /**
     * The controller responsible for displaying
     * the currently assigned data.
     */
    private final CellDataController<T> controller;

    /**
     * Callback executed when the cell is double-clicked.
     * Receives the currently displayed data object.
     */
    private final Consumer<T> onOpen;

    /**
     * Creates a reusable FXML-based list cell.
     * <p>
     * Loads the specified FXML layout, retrieves its
     * associated controller and registers a mouse event handler.
     * <p>
     * The FXML layout and controller are loaded only once
     * per cell instance.
     *
     * @param fxmlPath path to the FXML resource
     * @param onOpen   callback executed when the cell is double-clicked;
     *                 must not be null
     * @throws UncheckedIOException if the FXML resource cannot be loaded
     *                              due to an I/O error
     */
    public EWheelListCell(String fxmlPath, Consumer<T> onOpen) {
        this.onOpen = onOpen;


        try {
            FXMLLoader loader = new FXMLLoader(Objects.requireNonNull(getClass().getResource(fxmlPath)));
            loader.getNamespace().put("listCell", this);
            root = loader.load();
            controller = loader.getController();
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }

        // clicking on item handler
        setOnMouseClicked(event -> {
            if (!isEmpty()
                    && getItem() != null
                    && event.getButton() == MouseButton.PRIMARY
                    && event.getClickCount() == 2) {

                this.onOpen.accept(getItem());
            }
        });
    }

    public EWheelListCell(String fxmlPath, Consumer<T> onOpen, Consumer<CellDataController<T>> configureController) {
        this.onOpen = onOpen;

        try {
            FXMLLoader loader = new FXMLLoader(Objects.requireNonNull(getClass().getResource(fxmlPath)));
            loader.getNamespace().put("listCell", this);
            root = loader.load();
            controller = loader.getController();

            //nastavenie callbacku
            configureController.accept(controller);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }

        // clicking on item handler
        setOnMouseClicked(event -> {
            if (!isEmpty()
                    && getItem() != null
                    && event.getButton() == MouseButton.PRIMARY
                    && event.getClickCount() == 2) {

                this.onOpen.accept(getItem());
            }
        });
    }

    /**
     * Updates the visual content of the cell whenever
     * JavaFX assigns a new item or changes its empty state.
     * <p>
     * If the cell is empty, its graphical content is removed.
     * Otherwise, the current item is passed to the FXML
     * controller and the previously loaded layout is displayed.
     * <p>
     * This method supports cell reuse and avoids unnecessary
     * FXML loading during scrolling or list updates.
     *
     * @param item  the data object assigned to the cell
     * @param empty whether the cell represents an empty row
     */
    @Override
    protected void updateItem(T item, boolean empty) {
        super.updateItem(item, empty);

        if (empty || item == null) {
            setGraphic(null);
        } else {
            controller.setData(item);
            setGraphic(root);
        }
    }

}
