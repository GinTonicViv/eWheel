package org.upjs.ewheel.vehicles;

import org.junit.jupiter.api.DisplayNameGeneration;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;
import org.upjs.ewheel.testing.Description;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@DisplayNameGeneration(Description.Generator.class)
class VehicleOdometerTest {

    @Test
    @Description("accepts a decimal comma and surrounding whitespace")
    void acceptsDecimalComma() {
        // arrange
        String input = " 84250,5 ";

        // act
        var kilometers = Vehicle.parseOdometer(input);

        // assert
        assertEquals(new BigDecimal("84250.5"), kilometers);
    }

    @Test
    @Description("accepts zero kilometres for a new vehicle")
    void acceptsZero() {
        // arrange
        String input = "0";

        // act
        var kilometers = Vehicle.parseOdometer(input);

        // assert
        assertEquals(BigDecimal.ZERO, kilometers);
    }

    @Test
    @Description("accepts the largest odometer reading that fits the schema")
    void acceptsMaximum() {
        // arrange
        String input = "999999.9";

        // act
        var kilometers = Vehicle.parseOdometer(input);

        // assert
        assertEquals(new BigDecimal("999999.9"), kilometers);
    }

    @Test
    @Description("rejects a negative odometer reading")
    void rejectsNegative() {
        // arrange
        String input = "-0.1";

        // act
        Executable parse = () -> Vehicle.parseOdometer(input);

        // assert
        assertThrows(NumberFormatException.class, parse);
    }

    @Test
    @Description("rejects an odometer reading above the database limit")
    void rejectsOverflow() {
        // arrange
        String input = "1000000.0";

        // act
        Executable parse = () -> Vehicle.parseOdometer(input);

        // assert
        assertThrows(NumberFormatException.class, parse);
    }

    @Test
    @Description("rejects a reading with more than one significant decimal place")
    void rejectsExcessPrecision() {
        // arrange
        String input = "12.34";

        // act
        Executable parse = () -> Vehicle.parseOdometer(input);

        // assert
        assertThrows(NumberFormatException.class, parse);
    }
}
