package org.upjs.ewheel.trips;

import org.upjs.ewheel.trips.addresses.Address;

import java.time.LocalDateTime;
import java.util.UUID;

public record TripData(
        UUID uuid,
        TripReason reason,
        String note,
        TripStatus status,
        UUID vehicleId,
        UUID userId,
        LocalDateTime startDate,
        LocalDateTime endDate,
        Address startAddress,
        Address destinationAddress,
        String userFullName,
        String vehicleName,
        LocalDateTime request_time
) {
    public TripData withStatus(TripStatus status) {
        return new TripData(uuid, reason, note, status, vehicleId, userId, startDate, endDate, startAddress,
                destinationAddress, userFullName, vehicleName, request_time);
    }
}
