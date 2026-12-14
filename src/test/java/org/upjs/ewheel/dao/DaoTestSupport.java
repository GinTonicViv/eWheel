package org.upjs.ewheel.dao;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.transaction.support.TransactionTemplate;

import java.util.function.Supplier;

final class DaoTestSupport {

    private DaoTestSupport() {
    }

    static <T> T inRolledBackTransaction(JdbcTemplate jdbc, Supplier<T> action) {
        var transaction = new TransactionTemplate(new DataSourceTransactionManager(jdbc.getDataSource()));
        return transaction.execute(status -> {
            status.setRollbackOnly();
            return action.get();
        });
    }
}
