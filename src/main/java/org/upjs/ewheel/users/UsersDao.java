package org.upjs.ewheel.users;

import org.upjs.ewheel.users.driving_licence_rights.LicenceCategory;
import org.upjs.ewheel.vehicles.Sorting;

import java.util.List;
import java.util.UUID;

public interface UsersDao {
    User create(User user);

    User update(User user);

    User findById(UUID id);

    User findByEmail(String email);

    void resetPassword(UUID user_id, String password);

    List<User> findByFullName(String firstName, String lastName);

    List<User> findByFirstName(String firstName);

    List<User> findByLastName(String lastName);

    List<User> findByRole(Role role);

    List<UserData> searchUser(Integer limit, Integer offset, String query);

    List<UserData> findAll(Integer limit, Integer offset, Role role, LicenceCategory licenceCategory, Sorting sort, String query);

    void deactivate(UUID id);

    User reactivate(UUID id);

    int countAll(Role role, LicenceCategory licenceCategory, Sorting sort, String query);
}
