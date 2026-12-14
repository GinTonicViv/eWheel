package org.upjs.ewheel.trips;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public interface TripsDao {
    Trip create(Trip trip);

    Trip update(Trip trip);

    int updateStatus(UUID uuid, TripStatus tripStatus);

    List<TripData> findAll(Integer limit, Integer offset, UUID userId, UUID vehicleId, TripStatus status, LocalDate from, LocalDate to, String query);

    List<TripData> listTripsOfVehicleAnalytics(UUID vehicleId, Integer limit);

    public List<Trip> listCarTrips(Integer limit, UUID id);

    public List<TripData> listTripRequests(Integer limit, Integer offset, UUID userID, UUID vehicleID, LocalDate from, LocalDate to, String query, TripStatus status);

    public int countAll(UUID userId, UUID vehicleId, TripStatus status, LocalDate from, LocalDate to,  String query);

}
