package org.upjs.ewheel.dao;

import com.mysql.cj.jdbc.MysqlDataSource;
import org.springframework.jdbc.core.JdbcTemplate;
import org.testcontainers.mysql.MySQLContainer;
import org.testcontainers.utility.MountableFile;

public enum TestFactory {
    INSTANCE;

    private MySQLContainer mysql;

    private synchronized MySQLContainer getMysql() {
        if (mysql == null) {
            var container = new MySQLContainer("mysql:9.7.2")
                    .withDatabaseName("ewheel_test")
                    .withCommand("--lower-case-table-names=1")
                    .withCopyFileToContainer(MountableFile.forClasspathResource("ewheel_ddl.sql"),
                            "/docker-entrypoint-initdb.d/01-schema.sql")
                    .withCopyFileToContainer(MountableFile.forClasspathResource("test-seed.sql"),
                            "/docker-entrypoint-initdb.d/02-test-seed.sql");
            container.start();
            mysql = container;
        }
        return mysql;
    }

    public JdbcTemplate getJdbcOperations() {
        var container = getMysql();
        var dataSource = new MysqlDataSource();
        dataSource.setUrl(container.getJdbcUrl());
        dataSource.setUser(container.getUsername());
        dataSource.setPassword(container.getPassword());
        return new JdbcTemplate(dataSource);
    }
}
