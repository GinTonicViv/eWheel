package org.upjs.ewheel.users.driving_licence_rights;


import java.util.List;
import java.util.UUID;

public interface DrivingLicenceRightsDao {

    void create(DrivingLicenseRights rights);

    List<DrivingLicenseRights> findUsersRights(UUID id);

    void removeForUser(UUID id);

}
