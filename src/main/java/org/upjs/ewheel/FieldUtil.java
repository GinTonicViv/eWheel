package org.upjs.ewheel;

import javafx.scene.Node;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Control;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextInputControl;

public final class FieldUtil {

    private FieldUtil() {
    }

    public static boolean isUserNameLengthValid(String name) {
        return name.length() <= 50;
    }

    public static boolean isEmailValid(String email) {
        return email.length() <= 100 && email.matches("[^\\s@]+@[^\\s@]+");
    }

    public static boolean isVehicleModelLengthValid(String model) {
        return model.length() <= 50;
    }

    public static boolean isLicencePlateLengthValid(String plate) {
        return plate.length() <= 7;
    }

    public static boolean isMaintenanceTitleLengthValid(String title) {
        return title.length() <= 50;
    }

    public static boolean isMaintenanceDescriptionLengthValid(String description) {
        return description.length() <= 500;
    }

    public static boolean isMissing(Control field) {
        if (field instanceof TextInputControl text) {
            return text.getText() == null || text.getText().isBlank();
        }
        if (field instanceof ChoiceBox<?> choice) {
            return choice.getValue() == null;
        }
        if (field instanceof DatePicker date) {
            return date.getValue() == null;
        }

        throw new IllegalArgumentException("Unsupported field type: " + field.getClass().getName());
    }

    public static void setDisabled(boolean disabled, double disabledOpacity, Control... fields) {
        for (Control field : fields) {
            field.setDisable(disabled);
            field.setOpacity(disabled ? disabledOpacity : 1.0);
        }
    }

    public static void setAvailable(boolean available, Node... controls) {
        for (Node control : controls) {
            control.setDisable(!available);
            control.setVisible(available);
            control.setManaged(available);
        }
    }
}
