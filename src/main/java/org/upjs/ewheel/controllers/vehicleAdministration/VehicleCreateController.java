package org.upjs.ewheel.controllers.vehicleAdministration;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Control;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.util.converter.LocalDateStringConverter;
import org.springframework.dao.DataAccessException;
import org.springframework.transaction.TransactionException;
import org.upjs.ewheel.DaoFactory;
import org.upjs.ewheel.FieldUtil;
import org.upjs.ewheel.vehicles.Vehicle;
import org.upjs.ewheel.vehicles.VehicleCategory;
import org.upjs.ewheel.vehicles.VehiclesDao;

import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.List;
import java.util.UUID;

public class VehicleCreateController {

    private static final DateTimeFormatter DATE_FORMAT =
            DateTimeFormatter.ofPattern("dd.MM.uuuu").withResolverStyle(ResolverStyle.STRICT);

    private final VehiclesDao vehiclesDao = DaoFactory.INSTANCE.getVehiclesDao();

    @FXML
    private TextField vehicleModelTextField;

    @FXML
    private TextField licencePlateTextField;

    @FXML
    private ChoiceBox<VehicleCategory> vehicleCategoryChoiceBox;

    @FXML
    private TextField currentKm;

    @FXML
    private DatePicker latestSTKDate;

    @FXML
    private DatePicker latestOilChangeDate;

    @FXML
    private Label errorMessage;

    @FXML
    private Button saveButton;

    @FXML
    void initialize() {
        vehicleCategoryChoiceBox.getItems().setAll(VehicleCategory.values());
        for (DatePicker picker : List.of(latestSTKDate, latestOilChangeDate)) {
            picker.setConverter(new LocalDateStringConverter(DATE_FORMAT, DATE_FORMAT));
        }
        errorMessage.setVisible(false);
    }

    @FXML
    void onAddVehicle() {
        errorMessage.setVisible(false);
        try {
            latestSTKDate.commitValue();
            latestOilChangeDate.commitValue();

            var firstMissing = List.<Control>of(vehicleModelTextField, licencePlateTextField,
                    vehicleCategoryChoiceBox, currentKm, latestSTKDate)
                    .stream().filter(FieldUtil::isMissing).findFirst();

            if (firstMissing.isPresent()) {
                showError("Vyplňte všetky povinné polia.");
                firstMissing.get().requestFocus();
                return;
            }

            String name = vehicleModelTextField.getText().strip();
            String plate = licencePlateTextField.getText().strip();
            if (!FieldUtil.isVehicleModelLengthValid(name) || !FieldUtil.isLicencePlateLengthValid(plate)) {
                showError("Model môže mať najviac 50 znakov a EČV najviac 7 znakov.");
                return;
            }

            var vehicle = new Vehicle(UUID.randomUUID(), name, plate, vehicleCategoryChoiceBox.getValue(),
                    true, Vehicle.parseOdometer(currentKm.getText()), latestSTKDate.getValue(), null, null);
            if (vehiclesDao.create(vehicle, latestOilChangeDate.getValue()) == null) {
                showError("Vozidlo sa nepodarilo uložiť.");
                return;
            }

            ((Stage) saveButton.getScene().getWindow()).close();
        } catch (DateTimeParseException e) {
            showError("Zadajte platný dátum vo formáte DD.MM.RRRR.");
        } catch (NumberFormatException e) {
            showError("Zadajte kilometre od 0 do 999999,9 s najviac jedným desatinným miestom.");
        } catch (DataAccessException | TransactionException e) {
            showError("Vozidlo sa nepodarilo uložiť.");
        }
    }

    private void showError(String message) {
        errorMessage.setText(message);
        errorMessage.setVisible(true);
    }
}
