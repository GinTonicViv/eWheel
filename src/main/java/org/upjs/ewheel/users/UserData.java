package org.upjs.ewheel.users;

import org.upjs.ewheel.users.driving_licence_rights.DrivingLicenseRights;

import java.util.Date;
import java.util.List;
import java.util.UUID;

public record UserData(
        UUID uuid,
        String email,
        String name,
        String last_name,
        Role role,
        String password,
        Boolean is_active,
        Date birthdate,
        List<DrivingLicenseRights> drivingLicenseRights
) {
}
