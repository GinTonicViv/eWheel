package org.upjs.ewheel.users.activity;

import org.upjs.ewheel.vehicles.Sorting;

import java.util.List;
import java.util.UUID;

public interface ActivityDao {
    Activity create(Activity activity);

    Activity findById(UUID id);

    List<ActivityData> findByStatus(List<ActivityStatus> actions, Sorting sorting);

    List<ActivityData> findByUser(List<UUID> users, Sorting sorting);

    List<ActivityData> findAll(Integer limit, Integer offset, List<UUID> users,
                               List<ActivityStatus> actions, Sorting sorting);

    default int countAll() {
        return countAll(List.of(), List.of());
    }

    int countAll(List<UUID> users, List<ActivityStatus> actions);
}
