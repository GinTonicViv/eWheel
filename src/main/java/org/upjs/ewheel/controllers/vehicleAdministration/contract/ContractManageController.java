package org.upjs.ewheel.controllers.vehicleAdministration.contract;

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
import org.springframework.dao.DuplicateKeyException;
import org.upjs.ewheel.DaoFactory;
import org.upjs.ewheel.FieldUtil;
import org.upjs.ewheel.vehicles.contracts.ContractData;
import org.upjs.ewheel.vehicles.contracts.ContractDao;
import org.upjs.ewheel.vehicles.contracts.ContractType;

import java.math.BigDecimal;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.List;
import java.util.UUID;

public class ContractManageController {

    private static final DateTimeFormatter DATE_FORMAT =
            DateTimeFormatter.ofPattern("dd.MM.uuuu").withResolverStyle(ResolverStyle.STRICT);

    private final ContractDao contractDao = DaoFactory.INSTANCE.getContractDao();
    private UUID contractId;

    @FXML
    private TextField contractNumberTextField;

    @FXML
    private TextField providerTextField;

    @FXML
    private ChoiceBox<ContractType> contractTypeChoiceBox;

    @FXML
    private DatePicker contractValidFromDatePicker;

    @FXML
    private DatePicker contractValidToDatePicker;

    @FXML
    private TextField priceTextField;

    @FXML
    private TextField odometerValueAtPurchaseTextField;

    @FXML
    private TextField odometerValueAtSellTextField;

    @FXML
    private Label errorMessage;

    @FXML
    private Button saveButton;

    @FXML
    void initialize() {
        contractTypeChoiceBox.getItems().setAll(ContractType.values());
        contractValidFromDatePicker.setConverter(new LocalDateStringConverter(DATE_FORMAT, DATE_FORMAT));
        contractValidToDatePicker.setConverter(new LocalDateStringConverter(DATE_FORMAT, DATE_FORMAT));
        errorMessage.setVisible(false);
    }

    public void setData(ContractData contract, boolean vehicleActive) {
        FieldUtil.setDisabled(!vehicleActive, 0.9, contractNumberTextField, providerTextField,
                contractTypeChoiceBox, contractValidFromDatePicker, contractValidToDatePicker,
                priceTextField, odometerValueAtPurchaseTextField, odometerValueAtSellTextField);
        FieldUtil.setAvailable(vehicleActive, saveButton);
        contractId = contract.uuid();
        contractNumberTextField.setText(contract.contract_number());
        providerTextField.setText(contract.provider());
        contractTypeChoiceBox.setValue(contract.contractType());
        contractValidFromDatePicker.setValue(contract.start_date());
        contractValidToDatePicker.setValue(contract.end_date());
        priceTextField.setText(contract.price().toPlainString());
        odometerValueAtPurchaseTextField.setText(contract.start_kilometers().toPlainString());
        odometerValueAtSellTextField.setText(contract.end_kilometers() == null
                ? "" : contract.end_kilometers().toPlainString());
    }

    @FXML
    void onSaveContract() {
        errorMessage.setVisible(false);
        try {
            contractValidFromDatePicker.commitValue();
            contractValidToDatePicker.commitValue();

            var firstMissing = List.<Control>of(
                    contractNumberTextField, providerTextField, contractTypeChoiceBox,
                    contractValidFromDatePicker, priceTextField, odometerValueAtPurchaseTextField
            ).stream().filter(FieldUtil::isMissing).findFirst();
            if (firstMissing.isPresent()) {
                showError("Vyplňte všetky povinné polia.");
                firstMissing.get().requestFocus();
                return;
            }
            if (contractId == null) {
                showError("Zmluvu sa nepodarilo uložiť.");
                return;
            }

            var start = contractValidFromDatePicker.getValue();
            var end = contractValidToDatePicker.getValue();
            var type = contractTypeChoiceBox.getValue();
            String number = contractNumberTextField.getText().strip();
            String provider = providerTextField.getText().strip();
            String priceText = priceTextField.getText().strip();
            String startKmText = odometerValueAtPurchaseTextField.getText().strip();
            String endKmText = odometerValueAtSellTextField.getText().strip();

            if (end != null && end.isBefore(start)) {
                showError("Koniec platnosti nesmie byť pred začiatkom.");
                return;
            }

            var price = new BigDecimal(priceText.replace(',', '.'));
            var startKm = new BigDecimal(startKmText.replace(',', '.'));
            var endKm = endKmText.isEmpty() ? null : new BigDecimal(endKmText.replace(',', '.'));
            var contract = new ContractData(contractId, number, type, provider,
                    start, end, price, startKm, endKm);
            if (contractDao.update(contract) != 1) {
                showError("Zmluvu sa nepodarilo uložiť.");
                return;
            }

            ((Stage) saveButton.getScene().getWindow()).close();
        } catch (DateTimeParseException e) {
            showError("Zadajte platný dátum vo formáte DD.MM.RRRR.");
        } catch (NumberFormatException e) {
            showError("Zadajte platnú cenu a hodnoty odometra.");
        } catch (DuplicateKeyException e) {
            showError("Zmluva s týmto číslom už existuje.");
        } catch (DataAccessException e) {
            showError("Zmluvu sa nepodarilo uložiť.");
        }
    }

    private void showError(String message) {
        errorMessage.setText(message);
        errorMessage.setVisible(true);
    }
}
