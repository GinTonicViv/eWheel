package org.upjs.ewheel.vehicles;

import org.junit.jupiter.api.DisplayNameGeneration;
import org.junit.jupiter.api.Test;
import org.upjs.ewheel.testing.Description;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayNameGeneration(Description.Generator.class)
class VehicleStkTest {

    @Test
    @Description("sets the next technical inspection two years after the last inspection")
    void usesLastInspectionDate() {
        // arrange
        var lastStk = LocalDate.of(2024, 6, 30);
        var vehicle = vehicleWithLastStk(lastStk);

        // act
        var nextStk = vehicle.nextStkDate();

        // assert
        assertEquals(LocalDate.of(2026, 6, 30), nextStk);
    }

    @Test
    @Description("marks technical inspection due on the scheduled date")
    void dueOnInspectionDate() {
        // arrange
        var vehicle = vehicleWithLastStk(LocalDate.of(2024, 6, 30));

        // act
        boolean due = vehicle.isStkDue(LocalDate.of(2026, 6, 30));

        // assert
        assertTrue(due);
    }

    @Test
    @Description("keeps technical inspection current until the scheduled date")
    void notDueBeforeInspectionDate() {
        // arrange
        var vehicle = vehicleWithLastStk(LocalDate.of(2024, 6, 30));

        // act
        boolean due = vehicle.isStkDue(LocalDate.of(2026, 6, 29));

        // assert
        assertFalse(due);
    }

    @Test
    @Description("leaves the next technical inspection date unset when history is missing")
    void missingInspectionDate() {
        // arrange
        var vehicle = vehicleWithLastStk(null);

        // act
        var nextStk = vehicle.nextStkDate();

        // assert
        assertNull(nextStk);
    }

    private VehicleData vehicleWithLastStk(LocalDate lastStk) {
        return new VehicleData(new UUID(0, 1), "test vehicle", "BA101AA", VehicleCategory.OSO,
                true, BigDecimal.ZERO, lastStk, null, null, null, 0, false);
    }
}
