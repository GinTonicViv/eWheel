package org.upjs.ewheel.dao;

import org.junit.jupiter.api.DisplayNameGeneration;
import org.junit.jupiter.api.Test;
import org.upjs.ewheel.testing.Description;
import org.upjs.ewheel.trips.MysqlTripsDao;
import org.upjs.ewheel.trips.TripStatus;
import org.upjs.ewheel.trips.TripsDao;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

@DisplayNameGeneration(Description.Generator.class)
class MysqlTripsDaoIT {

    @Test
    @Description("reads an overnight trip with both addresses and its request time")
    void readsOvernightTrip() {
        // arrange
        TripsDao dao = new MysqlTripsDao(TestFactory.INSTANCE.getJdbcOperations());
        UUID vehicleId = UUID.fromString("00000000-0000-0000-0000-000000000103");

        // act
        var trips = dao.listTripsOfVehicleAnalytics(vehicleId, 10);

        // assert
        assertEquals(1, trips.size());
        var trip = trips.get(0);
        assertEquals("Prešov", trip.startAddress().city());
        assertEquals("Čičmany", trip.destinationAddress().city());
        assertEquals("27", trip.destinationAddress().number());
        assertNull(trip.destinationAddress().street());
        assertEquals(LocalDateTime.of(2026, 1, 3, 6, 0), trip.request_time());
        assertEquals(LocalDateTime.of(2026, 1, 5, 1, 15), trip.endDate());
    }

    @Test
    @Description("returns a newly approved trip through the filtered trip list")
    void updatesTripStatus() {
        // arrange
        var jdbc = TestFactory.INSTANCE.getJdbcOperations();
        TripsDao dao = new MysqlTripsDao(jdbc);
        UUID tripId = UUID.fromString("00000000-0000-0000-0000-000000000708");
        UUID userId = UUID.fromString("00000000-0000-0000-0000-000000000202");
        UUID vehicleId = UUID.fromString("00000000-0000-0000-0000-000000000101");

        // act
        var statuses = DaoTestSupport.inRolledBackTransaction(jdbc, () -> {
            dao.updateStatus(tripId, TripStatus.APPROVED);
            return dao.findAll(10, 0, userId, vehicleId, TripStatus.APPROVED, null, null, null)
                    .stream().filter(trip -> trip.uuid().equals(tripId)).map(trip -> trip.status()).toList();
        });

        // assert
        assertEquals(List.of(TripStatus.APPROVED), statuses);
    }
}
