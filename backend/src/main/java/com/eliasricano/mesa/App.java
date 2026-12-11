package com.eliasricano.mesa;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class App {
    public static void main(String[] args) {
        /* String user = System.getenv("POSTGRES_USER");
        String pass = System.getenv("POSTGRES_PASSWORD"); */

        String dbURL = "jdbc:postgresql://localhost:5432/mesa";

        try (Connection conn = DriverManager.getConnection(dbURL, "mesa", "mesa_dev")) {
            addTestItem(conn, "Paola");
            List<String> testNames = getTestItems(conn);
            for (String name : testNames) {
                System.out.println(name);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void addTestItem(Connection connection, String value) throws SQLException {
        try (
            PreparedStatement insert = connection.prepareStatement("INSERT into test_item (name) VALUES (?);")
        ) {
            insert.setString(1, value);
            int rowsInserted = insert.executeUpdate();
            if (rowsInserted == 0) {
                throw new SQLException("Expected 1 row inserted, got " + rowsInserted);
            }
        }
    }

    public static List<String> getTestItems(Connection connection) throws SQLException {
        try (
            PreparedStatement statement = connection.prepareStatement("SELECT * from test_item;");
            ResultSet result = statement.executeQuery();
        ) {
            List<String> names = new ArrayList<>();

            while (result.next()) {
                String testItemName = result.getString("name");
                names.add(testItemName);
            }
            return names;
        }
    }
}
