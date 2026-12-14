package org.upjs.ewheel.controllers.vehicleAdministration.maintenance;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Control;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.util.converter.LocalDateStringConverter;
import org.springframework.dao.DataAccessException;
import org.springframework.transaction.TransactionException;
import org.upjs.ewheel.DaoFactory;
import org.upjs.ewheel.FieldUtil;
import org.upjs.ewheel.vehicles.repairs.Repair;
import org.upjs.ewheel.vehicles.repairs.RepairDao;
import org.upjs.ewheel.vehicles.repairs.RepairData;
import org.upjs.ewheel.vehicles.repairs.Title;

import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.List;
import java.util.UUID;

public class MaintenanceManageController {

    private static final DateTimeFormatter DATE_FORMAT =
            DateTimeFormatter.ofPattern("dd.MM.uuuu").withResolverStyle(ResolverStyle.STRICT);

    private final RepairDao repairDao = DaoFactory.INSTANCE.getRepairDao();
    private UUID vehicleId;
    private UUID repairId;

    @FXML
    private TextArea descriptionTextArea;

    @FXML
    private Label errorMessage;

    @FXML
    private ChoiceBox<Title> maintenanceChoiceBox;

    @FXML
    private TextField otherMaintenanceTextField;

    @FXML
    private DatePicker maintenanceDatePicker;

    @FXML
    private Button saveButton;

    @FXML
    void initialize() {
        maintenanceChoiceBox.getItems().setAll(Title.values());
        maintenanceDatePicker.setConverter(new LocalDateStringConverter(DATE_FORMAT, DATE_FORMAT));
        errorMessage.setVisible(false);
    }

    public void setData(UUID vehicleId, RepairData repair, boolean vehicleActive) {
        FieldUtil.setDisabled(!vehicleActive, 0.9, maintenanceChoiceBox, maintenanceDatePicker,
                otherMaintenanceTextField, descriptionTextArea);
        FieldUtil.setAvailable(vehicleActive, saveButton);
        this.vehicleId = vehicleId;
        repairId = repair.uuid();
        maintenanceChoiceBox.setValue(repair.title());
        otherMaintenanceTextField.setText(repair.title_optional() == null ? "" : repair.title_optional());
        descriptionTextArea.setText(repair.info());
        maintenanceDatePicker.setValue(repair.repair_date());
    }

    @FXML
    void onSaveMaintenance() {
        errorMessage.setVisible(false);
        try {
            maintenanceDatePicker.commitValue();
            var firstMissing = List.<Control>of(maintenanceChoiceBox, maintenanceDatePicker, descriptionTextArea)
                    .stream().filter(FieldUtil::isMissing).findFirst();
            if (firstMissing.isPresent()) {
                showError("Vyplňte všetky povinné polia.");
                firstMissing.get().requestFocus();
                return;
            }

            String otherTitle = otherMaintenanceTextField.getText().strip();
            String description = descriptionTextArea.getText().strip();
            if (!FieldUtil.isMaintenanceTitleLengthValid(otherTitle)
                    || !FieldUtil.isMaintenanceDescriptionLengthValid(description)) {
                showError("Iný názov môže mať najviac 50 znakov a popis najviac 500 znakov.");
                return;
            }
            if (vehicleId == null || repairId == null) {
                showError("Servisný záznam sa nepodarilo uložiť.");
                return;
            }

            var title = maintenanceChoiceBox.getValue();
            var repair = new Repair(repairId, vehicleId, title,
                    otherTitle.isEmpty() ? null : otherTitle, description, maintenanceDatePicker.getValue());
            if (repairDao.update(repair) != 1) {
                showError("Servisný záznam sa nepodarilo uložiť.");
                return;
            }

            ((Stage) saveButton.getScene().getWindow()).close();
        } catch (DateTimeParseException e) {
            showError("Zadajte platný dátum vo formáte DD.MM.RRRR.");
        } catch (DataAccessException | TransactionException e) {
            showError("Servisný záznam sa nepodarilo uložiť.");
        }
    }

    private void showError(String message) {
        errorMessage.setText(message);
        errorMessage.setVisible(true);
    }
}
