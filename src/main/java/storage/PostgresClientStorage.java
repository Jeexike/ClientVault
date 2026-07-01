package storage;

import databases.configurations.DatabaseConfig;
import databases.exceptions.DatabaseConfigException;

import lombok.extern.slf4j.Slf4j;

import model.Client;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

@Slf4j
public class PostgresClientStorage {

    private PostgresClientStorage() {}

    public static Client get(int id) throws SQLException, DatabaseConfigException {
        String sql = "SELECT id, name, sex, age, aov FROM clients WHERE id = ?";

        try (Connection conn = DatabaseConfig.getDataSource().getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);

            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                Client client =
                        new Client(
                                rs.getInt("id"),
                                rs.getString("name"),
                                rs.getString("sex"),
                                rs.getInt("age"),
                                rs.getInt("aov"));
                log.info("GET: Client found with id {}", id);
                return client;
            } else {
                log.warn("GET: Client with id {} not found", id);
                return null;
            }
        }
    }

    public static boolean put(Client client) throws SQLException, DatabaseConfigException {
        String checkSql = "SELECT id FROM clients WHERE id = ?";
        String insertSql = "INSERT INTO clients (id, name, sex, age, aov) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConfig.getDataSource().getConnection()) {
            try (PreparedStatement checkStmt = conn.prepareStatement(checkSql)) {
                checkStmt.setInt(1, client.getId());
                ResultSet rs = checkStmt.executeQuery();
                if (rs.next()) {
                    log.warn("PUT: Client with id {} already exists", client.getId());
                    return false;
                }
            }

            try (PreparedStatement insertStmt = conn.prepareStatement(insertSql)) {
                insertStmt.setInt(1, client.getId());
                insertStmt.setString(2, client.getName());
                insertStmt.setString(3, client.getSex());
                insertStmt.setInt(4, client.getAge());
                insertStmt.setInt(5, client.getAov());

                int affectedRows = insertStmt.executeUpdate();
                if (affectedRows > 0) {
                    log.info("PUT: Added new client with id {}", client.getId());
                    return true;
                }
                return false;
            }
        }
    }

    public static boolean update(Client client) throws SQLException, DatabaseConfigException {
        String sql = "UPDATE clients SET name = ?, sex = ?, age = ?, aov = ? WHERE id = ?";

        try (Connection conn = DatabaseConfig.getDataSource().getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, client.getName());
            pstmt.setString(2, client.getSex());
            pstmt.setInt(3, client.getAge());
            pstmt.setInt(4, client.getAov());
            pstmt.setInt(5, client.getId());

            int affectedRows = pstmt.executeUpdate();
            if (affectedRows > 0) {
                log.info("UPDATE: Updated client with id {}", client.getId());
                return true;
            } else {
                log.warn("UPDATE: Client with id {} not found", client.getId());
                return false;
            }
        }
    }

    public static boolean delete(int id) throws SQLException, DatabaseConfigException {
        String sql = "DELETE FROM clients WHERE id = ?";

        try (Connection conn = DatabaseConfig.getDataSource().getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            int affectedRows = pstmt.executeUpdate();

            if (affectedRows > 0) {
                log.info("DELETE: Removed client with id {}", id);
                return true;
            } else {
                log.warn("DELETE: Client with id {} not found", id);
                return false;
            }
        }
    }

    public static boolean create(String fileName) throws SQLException, DatabaseConfigException {
        String sql = "SELECT id, name, sex, age, aov FROM clients ORDER BY id";

        try (Connection conn = DatabaseConfig.getDataSource().getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql);
                java.io.PrintWriter writer =
                        new java.io.PrintWriter(new java.io.FileWriter(fileName))) {

            writer.println("id,name,sex,age,aov");
            int count = 0;

            while (rs.next()) {
                writer.printf(
                        "%d,%s,%s,%d,%d%n",
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("sex"),
                        rs.getInt("age"),
                        rs.getInt("aov"));
                count++;
            }

            log.info("CREATE: Exported {} records to {}", count, fileName);
            return true;

        } catch (java.io.IOException e) {
            log.error("CREATE: Error writing to file", e);
            return false;
        }
    }

    public static void printAll() throws SQLException, DatabaseConfigException {
        String sql = "SELECT id, name, sex, age, aov FROM clients ORDER BY id";

        try (Connection conn = DatabaseConfig.getDataSource().getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {

            if (!rs.isBeforeFirst()) {
                System.out.println("Database is empty");
                log.info("PRINT: Database is empty");
                return;
            }

            System.out.println("\nБаза данных");
            while (rs.next()) {
                System.out.printf(
                        "ID: %d | Name: %s | Sex: %s | Age: %d | AOV: %d%n",
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("sex"),
                        rs.getInt("age"),
                        rs.getInt("aov"));
            }
            System.out.println();

            try (Statement countStmt = conn.createStatement();
                    ResultSet countRs = countStmt.executeQuery("SELECT COUNT(*) FROM clients")) {
                if (countRs.next()) {
                    log.info("PRINT: Displayed {} records", countRs.getInt(1));
                }
            }
        }
    }
}
