package org.upjs.ewheel.users.activity;

import org.springframework.jdbc.core.JdbcTemplate;
import org.upjs.ewheel.DaoFactory;
import org.upjs.ewheel.UuidUtil;
import org.upjs.ewheel.users.User;

import java.util.List;
import java.util.UUID;

public class MysqlActivityDao implements ActivityDao {

    private JdbcTemplate jdbc;
    public MysqlActivityDao(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public Activity create(Activity activity) {
        String sql = "INSERT INTO activity_logging(uuid, body, user_id, status, created_at) VALUES (?, ?, ?, ?, ?)";
        jdbc.update(sql, UuidUtil.toBytes(activity.uuid()), activity.body(), UuidUtil.toBytes(activity.user_id()), activity.status(), activity.created_at());
        return null;
    }

    @Override
    public Activity update(Activity activity) {
        return null;
    }

    @Override
    public Activity findById(UUID id) {
        return null;
    }

    @Override
    public List<Activity> findByAction(String action) {
        return List.of();
    }

    @Override
    public List<Activity> findByUser(User user) {
        return List.of();
    }

    @Override
    public List<Activity> findByActivityStatus(ActivityStatus activityStatus) {
        return List.of();
    }

    @Override
    public List<Activity> findAll(Integer limit, Integer offset, UUID user_id) {
        return List.of();
    }

}
