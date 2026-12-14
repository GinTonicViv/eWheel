package org.upjs.ewheel.trips;

import org.junit.jupiter.api.DisplayNameGeneration;
import org.junit.jupiter.api.Test;
import org.upjs.ewheel.testing.Description;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

@DisplayNameGeneration(Description.Generator.class)
class TripEnumTest {

    @Test
    @Description("reads a lowercase trip status as its uppercase enum constant")
    void readsLegacyStatus() {
        // arrange
        String storedStatus = "approved";

        // act
        var status = TripStatus.fromDatabase(storedStatus);

        // assert
        assertSame(TripStatus.APPROVED, status);
    }

    @Test
    @Description("reads a lowercase reason containing an underscore")
    void readsTripReason() {
        // arrange
        String storedReason = "service_maintenance";

        // act
        var reason = TripReason.fromDatabase(storedReason);

        // assert
        assertSame(TripReason.SERVICE_MAINTENANCE, reason);
    }

    @Test
    @Description("keeps the slovak status label separate from the database code")
    void separatesDisplayFromStorage() {
        // arrange
        var status = TripStatus.APPROVED;

        // act
        String label = status.toString();
        String code = status.name();

        // assert
        assertEquals("Schválený", label);
        assertEquals("APPROVED", code);
    }
}
