package database;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * Opens database connections with the login in db_config.properties.
 * Git ignores that file. db_config.example.properties is the template for it.
 */
final class DbConfig {

    private static final String FILE_NAME = "db_config.properties";

    private DbConfig() {
    }

    static Connection connect() throws SQLException {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            throw new SQLException(FILE_NAME + " not found in " + new File("").getAbsolutePath()
                    + ". Copy db_config.example.properties to " + FILE_NAME
                    + " and fill in your MySQL login.");
        }

        Properties config = new Properties();
        try (FileInputStream in = new FileInputStream(file)) {
            config.load(in);
        } catch (IOException e) {
            throw new SQLException("Could not read " + FILE_NAME + ": " + e.getMessage(), e);
        }

        return DriverManager.getConnection(
                config.getProperty("db.url", "jdbc:mysql://localhost:3306/SmartRent"),
                config.getProperty("db.username", ""),
                config.getProperty("db.password", ""));
    }
}
