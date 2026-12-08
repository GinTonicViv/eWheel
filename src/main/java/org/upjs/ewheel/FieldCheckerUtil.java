package org.upjs.ewheel;

import javafx.scene.control.*;

public class FieldCheckerUtil {

    //cheking if field is empty based on Class component
    public boolean isMissing(Control field) {
        if (field instanceof TextField text) {
            return text.getText().isBlank() || text.getText() == null;
        }
        if (field instanceof ChoiceBox<?> choice) {
            return choice.getValue() == null;
        }
        if (field instanceof DatePicker date) {
            return date.getValue() == null;
        }
        if (field instanceof TextArea textArea) {
            return textArea.getText().isBlank() || textArea.getText() == null;
        }

        //ak sa nasiel iny komponent ktory tu nie je obsiahnuty
        throw new IllegalArgumentException("Unsupported field type: " + field.getClass().getName());
    }
}
