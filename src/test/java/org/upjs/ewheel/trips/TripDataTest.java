package org.upjs.ewheel.trips;

import org.junit.jupiter.api.DisplayNameGeneration;
import org.junit.jupiter.api.Test;
import org.upjs.ewheel.testing.Description;

import org.upjs.ewheel.trips.addresses.Address;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayNameGeneration(Description.Generator.class)
class TripDataTest {

    @Test
    @Description("creates a copy with the new status and preserves the original trip")
    void copiesOnlyStatus() {
        // arrange
        var tripId = new UUID(0, 1);
        var vehicleId = new UUID(0, 2);
        var userId = new UUID(0, 3);
        var start = LocalDateTime.of(2026, 1, 5, 8, 0);
        var end = start.plusHours(2);
        var requested = start.minusDays(1);
        var address = new Address(new UUID(0, 4), "Hlavná", "1A", "Košice", "04001", null);
        var original = new TripData(tripId, TripReason.BUSINESS_TRIP, null, TripStatus.PENDING,
                vehicleId, userId, start, end, address, address, "test user", "test vehicle", requested);
        var expected = new TripData(tripId, TripReason.BUSINESS_TRIP, null, TripStatus.APPROVED,
                vehicleId, userId, start, end, address, address, "test user", "test vehicle", requested);

        // act
        var changed = original.withStatus(TripStatus.APPROVED);

        // assert
        assertEquals(expected, changed);
        assertEquals(TripStatus.PENDING, original.status());
    }
}
