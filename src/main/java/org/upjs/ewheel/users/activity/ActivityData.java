package org.upjs.ewheel.users.activity;

import org.upjs.ewheel.users.Role;

import java.time.LocalDateTime;
import java.util.UUID;

public record ActivityData(
        UUID uuid,
        UUID user_id,
        String user_full_name,
        Role user_role,
        LocalDateTime created_at,
        ActivityStatus activityStatus,
        String body
) {
}
