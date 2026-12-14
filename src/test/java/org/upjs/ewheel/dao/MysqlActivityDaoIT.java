package org.upjs.ewheel.dao;

import org.junit.jupiter.api.DisplayNameGeneration;
import org.junit.jupiter.api.Test;
import org.upjs.ewheel.testing.Description;
import org.upjs.ewheel.users.activity.Activity;
import org.upjs.ewheel.users.activity.ActivityDao;
import org.upjs.ewheel.users.activity.ActivityStatus;
import org.upjs.ewheel.users.activity.MysqlActivityDao;

import java.sql.Timestamp;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayNameGeneration(Description.Generator.class)
class MysqlActivityDaoIT {

    @Test
    @Description("combines user and status filters before applying pagination")
    void filtersBeforePaging() {
        // arrange
        ActivityDao dao = new MysqlActivityDao(TestFactory.INSTANCE.getJdbcOperations());
        var users = List.of(UUID.fromString("00000000-0000-0000-0000-000000000202"));
        var statuses = List.of(ActivityStatus.CREATED);
        UUID expectedId = UUID.fromString("00000000-0000-0000-0000-000000000803");

        // act
        var page = dao.findAll(1, 1, users, statuses, null);
        int count = dao.countAll(users, statuses);

        // assert
        assertEquals(2, count);
        assertEquals(1, page.size());
        assertEquals(expectedId, page.get(0).uuid());
        assertEquals("Jana Nováková", page.get(0).user_full_name());
    }

    @Test
    @Description("writes an activity and reads it back with its status")
    void createsActivity() {
        // arrange
        var jdbc = TestFactory.INSTANCE.getJdbcOperations();
        ActivityDao dao = new MysqlActivityDao(jdbc);
        UUID userId = UUID.fromString("00000000-0000-0000-0000-000000000205");
        var activity = new Activity(UUID.randomUUID(), "Zmena údajov", userId,
                ActivityStatus.UPDATED.name(), Timestamp.valueOf("2026-02-01 09:00:00"));

        // act
        var entries = DaoTestSupport.inRolledBackTransaction(jdbc, () -> {
            dao.create(activity);
            return dao.findByUser(List.of(userId), null);
        });

        // assert
        assertEquals(1, entries.size());
        var entry = entries.get(0);
        assertEquals(activity.uuid(), entry.uuid());
        assertEquals(activity.body(), entry.body());
        assertEquals(ActivityStatus.UPDATED, entry.activityStatus());
        assertEquals(activity.created_at().toLocalDateTime(), entry.created_at());
    }
}
