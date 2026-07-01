package databases.configurations;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import databases.exceptions.DatabaseConfigException;

import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

@Slf4j
public class DatabaseConfig {
    private static HikariDataSource dataSource;

    private DatabaseConfig() {}

    public static HikariDataSource getDataSource() throws DatabaseConfigException {
        if (dataSource == null) {
            try {
                Properties props = loadProperties();
                dataSource = createDataSource(props);
                log.info("Database connection pool initialized successfully");
            } catch (IOException e) {
                throw new DatabaseConfigException("Failed to load database configuration", e);
            }
        }
        return dataSource;
    }

    private static Properties loadProperties() throws IOException {
        Properties props = new Properties();

        try (InputStream input =
                DatabaseConfig.class
                        .getClassLoader()
                        .getResourceAsStream("application.properties")) {
            if (input != null) {
                props.load(input);
            }
        }

        String host = System.getenv("DB_HOST");
        if (host != null) props.setProperty("db.host", host);

        String port = System.getenv("DB_PORT");
        if (port != null) props.setProperty("db.port", port);

        String name = System.getenv("DB_NAME");
        if (name != null) props.setProperty("db.name", name);

        String user = System.getenv("DB_USER");
        if (user != null) props.setProperty("db.user", user);

        String password = System.getenv("DB_PASSWORD");
        if (password != null) props.setProperty("db.password", password);

        return props;
    }

    private static HikariDataSource createDataSource(Properties props) {
        HikariConfig config = new HikariConfig();

        String host = props.getProperty("db.host", "localhost");
        String port = props.getProperty("db.port", "5432");
        String name = props.getProperty("db.name", "clients");
        String user = props.getProperty("db.user", "postgres");
        String password = props.getProperty("db.password");

        if (password == null || password.isEmpty()) {
            throw new IllegalArgumentException("DB_PASSWORD environment variable is required");
        }

        String jdbcUrl = String.format("jdbc:postgresql://%s:%s/%s", host, port, name);
        config.setJdbcUrl(jdbcUrl);
        config.setUsername(user);
        config.setPassword(password);

        config.setMaximumPoolSize(10);
        config.setMinimumIdle(2);

        log.info("Connecting to database: {}", jdbcUrl);
        return new HikariDataSource(config);
    }

    public static void closeDataSource() {
        if (dataSource != null && !dataSource.isClosed()) {
            dataSource.close();
            log.info("Database connection pool closed");
        }
    }
}
