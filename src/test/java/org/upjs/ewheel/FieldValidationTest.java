package org.upjs.ewheel;

import org.junit.jupiter.api.DisplayNameGeneration;
import org.junit.jupiter.api.Test;
import org.upjs.ewheel.testing.Description;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayNameGeneration(Description.Generator.class)
class FieldValidationTest {

    @Test
    @Description("accepts a user name at the character limit")
    void acceptsUserNameAtLimit() {
        // arrange
        String input = "á".repeat(50);

        // act
        boolean valid = FieldUtil.isUserNameLengthValid(input);

        // assert
        assertTrue(valid);
    }

    @Test
    @Description("rejects a user name one character over the limit")
    void rejectsUserNameOverLimit() {
        // arrange
        String input = "á".repeat(51);

        // act
        boolean valid = FieldUtil.isUserNameLengthValid(input);

        // assert
        assertFalse(valid);
    }

    @Test
    @Description("accepts a vehicle model at the character limit")
    void acceptsVehicleModelAtLimit() {
        // arrange
        String input = "A".repeat(50);

        // act
        boolean valid = FieldUtil.isVehicleModelLengthValid(input);

        // assert
        assertTrue(valid);
    }

    @Test
    @Description("rejects a vehicle model one character over the limit")
    void rejectsVehicleModelOverLimit() {
        // arrange
        String input = "A".repeat(51);

        // act
        boolean valid = FieldUtil.isVehicleModelLengthValid(input);

        // assert
        assertFalse(valid);
    }

    @Test
    @Description("accepts a licence plate at the character limit")
    void acceptsLicencePlateAtLimit() {
        // arrange
        String input = "BA123AB";

        // act
        boolean valid = FieldUtil.isLicencePlateLengthValid(input);

        // assert
        assertTrue(valid);
    }

    @Test
    @Description("rejects a licence plate one character over the limit")
    void rejectsLicencePlateOverLimit() {
        // arrange
        String input = "BA123ABC";

        // act
        boolean valid = FieldUtil.isLicencePlateLengthValid(input);

        // assert
        assertFalse(valid);
    }

    @Test
    @Description("accepts a maintenance title at the character limit")
    void acceptsMaintenanceTitleAtLimit() {
        // arrange
        String input = "T".repeat(50);

        // act
        boolean valid = FieldUtil.isMaintenanceTitleLengthValid(input);

        // assert
        assertTrue(valid);
    }

    @Test
    @Description("rejects a maintenance title one character over the limit")
    void rejectsMaintenanceTitleOverLimit() {
        // arrange
        String input = "T".repeat(51);

        // act
        boolean valid = FieldUtil.isMaintenanceTitleLengthValid(input);

        // assert
        assertFalse(valid);
    }

    @Test
    @Description("accepts a maintenance description at the character limit")
    void acceptsMaintenanceDescriptionAtLimit() {
        // arrange
        String input = "d".repeat(500);

        // act
        boolean valid = FieldUtil.isMaintenanceDescriptionLengthValid(input);

        // assert
        assertTrue(valid);
    }

    @Test
    @Description("rejects a maintenance description one character over the limit")
    void rejectsMaintenanceDescriptionOverLimit() {
        // arrange
        String input = "d".repeat(501);

        // act
        boolean valid = FieldUtil.isMaintenanceDescriptionLengthValid(input);

        // assert
        assertFalse(valid);
    }

    @Test
    @Description("accepts an email address at the character limit")
    void acceptsEmailAtLimit() {
        // arrange
        String input = "a".repeat(88) + "@example.com";

        // act
        boolean valid = FieldUtil.isEmailValid(input);

        // assert
        assertTrue(valid);
    }

    @Test
    @Description("rejects an email address one character over the limit")
    void rejectsEmailOverLimit() {
        // arrange
        String input = "a".repeat(89) + "@example.com";

        // act
        boolean valid = FieldUtil.isEmailValid(input);

        // assert
        assertFalse(valid);
    }

    @Test
    @Description("rejects an email address without an at sign")
    void rejectsEmailWithoutAtSign() {
        // arrange
        String input = "name.example.com";

        // act
        boolean valid = FieldUtil.isEmailValid(input);

        // assert
        assertFalse(valid);
    }

    @Test
    @Description("rejects an email address containing a space")
    void rejectsEmailWithWhitespace() {
        // arrange
        String input = "first last@example.com";

        // act
        boolean valid = FieldUtil.isEmailValid(input);

        // assert
        assertFalse(valid);
    }

    @Test
    @Description("rejects an email address with two at signs")
    void rejectsEmailWithMultipleAtSigns() {
        // arrange
        String input = "first@last@example.com";

        // act
        boolean valid = FieldUtil.isEmailValid(input);

        // assert
        assertFalse(valid);
    }

    @Test
    @Description("rejects an email address with an empty domain")
    void rejectsEmailWithoutDomain() {
        // arrange
        String input = "name@";

        // act
        boolean valid = FieldUtil.isEmailValid(input);

        // assert
        assertFalse(valid);
    }
}
