package org.upjs.ewheel.users.activity;

import java.sql.Timestamp;
import java.util.UUID;

public record Activity(
        UUID uuid,
        String body,
        UUID user_id,
        String status,
        Timestamp created_at
) {

}
