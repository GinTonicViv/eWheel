package org.upjs.ewheel.vehicles;

import org.junit.jupiter.api.DisplayNameGeneration;
import org.junit.jupiter.api.Test;
import org.upjs.ewheel.testing.Description;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayNameGeneration(Description.Generator.class)
class OilChangeScheduleTest {

    @Test
    @Description("adds two years and fifteen thousand kilometres to an oil change")
    void calculatesThresholds() {
        // arrange
        var date = LocalDate.of(2025, 12, 2);
        var odometer = new BigDecimal("84250.5");

        // act
        var schedule = OilChangeSchedule.fromService(date, odometer);

        // assert
        assertEquals(LocalDate.of(2027, 12, 2), schedule.dueDate());
        assertEquals(new BigDecimal("99250.5"), schedule.dueOdometer());
    }

    @Test
    @Description("uses the last day of february when the due year is not a leap year")
    void handlesLeapDay() {
        // arrange
        var serviceDate = LocalDate.of(2024, 2, 29);

        // act
        var schedule = OilChangeSchedule.fromService(serviceDate, BigDecimal.ZERO);

        // assert
        assertEquals(LocalDate.of(2026, 2, 28), schedule.dueDate());
    }

    @Test
    @Description("marks oil service due on the date threshold even below the mileage threshold")
    void dueOnDate() {
        // arrange
        var date = LocalDate.of(2027, 12, 2);
        var schedule = new OilChangeSchedule(date, new BigDecimal("90000.0"));

        // act
        boolean due = schedule.isDue(date, new BigDecimal("89999.9"));

        // assert
        assertTrue(due);
    }

    @Test
    @Description("marks oil service due at the mileage threshold even before the due date")
    void dueAtMileage() {
        // arrange
        var date = LocalDate.of(2027, 12, 2);
        var schedule = new OilChangeSchedule(date, new BigDecimal("90000.0"));

        // act
        boolean due = schedule.isDue(date.minusDays(1), new BigDecimal("90000"));

        // assert
        assertTrue(due);
    }

    @Test
    @Description("keeps oil service current when both thresholds are still ahead")
    void notDueBeforeThresholds() {
        // arrange
        var date = LocalDate.of(2027, 12, 2);
        var schedule = new OilChangeSchedule(date, new BigDecimal("90000.0"));

        // act
        boolean due = schedule.isDue(date.minusDays(1), new BigDecimal("89999.9"));

        // assert
        assertFalse(due);
    }

    @Test
    @Description("does not mark oil service due when both thresholds are missing")
    void noSchedule() {
        // arrange
        var schedule = new OilChangeSchedule(null, null);

        // act
        boolean due = schedule.isDue(LocalDate.of(2027, 12, 2), new BigDecimal("90000"));

        // assert
        assertFalse(due);
    }

    @Test
    @Description("keeps an overdue date effective when the mileage threshold is missing")
    void pastDateWithoutMileage() {
        // arrange
        var dueDate = LocalDate.of(2027, 12, 2);
        var schedule = new OilChangeSchedule(dueDate, null);

        // act
        boolean due = schedule.isDue(dueDate.plusDays(1), BigDecimal.ZERO);

        // assert
        assertTrue(due);
    }
}
