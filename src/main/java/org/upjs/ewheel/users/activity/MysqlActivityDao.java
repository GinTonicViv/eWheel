package org.upjs.ewheel.users.activity;

import org.springframework.jdbc.core.JdbcTemplate;
import org.upjs.ewheel.UuidUtil;
import org.upjs.ewheel.vehicles.Sorting;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

public class MysqlActivityDao implements ActivityDao {

    private static final String FROM_ACTIVITY = """
            FROM activity_logging AS act
            JOIN user AS u ON u.uuid = act.user_id
            """;

    private static final String SELECT_ACTIVITY_DATA = """
            SELECT  act.uuid as activity_id,
                    act.user_id as user_id,
                    CONCAT(u.name, ' ', u.last_name) as user_full_name,
                    u.role as user_role,
                    act.created_at as created_at,
                    act.status as status,
                    act.body as body
            """ + FROM_ACTIVITY;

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
    public Activity findById(UUID id) {
        return null;
    }

    @Override
    public List<ActivityData> findByStatus(List<ActivityStatus> actions, Sorting sorting) {
        return findAll(null, null, null, actions, sorting);
    }

    @Override
    public List<ActivityData> findByUser(List<UUID> users, Sorting sorting) {
        return findAll(null, null, users, null, sorting);
    }

    @Override
    public List<ActivityData> findAll(Integer limit, Integer offset, List<UUID> users,
                                      List<ActivityStatus> actions, Sorting sorting) {
        var query = new StringBuilder(SELECT_ACTIVITY_DATA).append("WHERE 1=1");
        List<Object> args = new ArrayList<>();

        appendFilters(query, args, users, actions);

        query.append(" ORDER BY ");
        if (sorting != null) {
            query.append("u.last_name ").append(sorting.name())
                    .append(", u.name ").append(sorting.name()).append(", ");
        }
        query.append("act.created_at DESC, act.uuid");

        if (limit != null) {
            query.append(" LIMIT ?");
            args.add(limit);
        } else if (offset != null) {
            query.append(" LIMIT 18446744073709551615");
        }
        if (offset != null) {
            query.append(" OFFSET ?");
            args.add(offset);
        }

        return jdbc.query(query.toString(), new ActivityDataRowMapper(), args.toArray());
    }

    @Override
    public int countAll(List<UUID> users, List<ActivityStatus> actions) {
        var query = new StringBuilder("SELECT COUNT(*) ").append(FROM_ACTIVITY).append("WHERE 1=1");
        List<Object> args = new ArrayList<>();
        appendFilters(query, args, users, actions);
        return jdbc.queryForObject(query.toString(), Integer.class, args.toArray());
    }

    private void appendFilters(StringBuilder query, List<Object> args,
                               List<UUID> users, List<ActivityStatus> actions) {
        if (users != null && !users.isEmpty()) {
            query.append(" AND act.user_id IN (")
                    .append(String.join(", ", Collections.nCopies(users.size(), "?")))
                    .append(")");
            users.forEach(userId -> args.add(UuidUtil.toBytes(userId)));
        }

        if (actions != null && !actions.isEmpty()) {
            query.append(" AND act.status IN (")
                    .append(String.join(", ", Collections.nCopies(actions.size(), "?")))
                    .append(")");
            actions.forEach(status -> args.add(status.name()));
        }
    }
}
