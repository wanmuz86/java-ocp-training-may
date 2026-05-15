package org.example;

import java.sql.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        String url =
                "jdbc:postgresql://dpg-d82robbbc2fs73bg5qd0-a.singapore-postgres.render.com/schooldb";

        String username =
                "wanmuz";

        String password =
                "Z9Ds5jEjQAYMzgC9VWb6bxbSzltmnSP2";

        try {
        Connection connection =
                DriverManager.getConnection(
                        url,
                        username,
                        password
                );
        System.out.println(
                "Database connected successfully."
        );
            String insertSql =
                    "INSERT INTO students(name, age) VALUES (?, ?)";

            PreparedStatement insertStatement =
                    connection.prepareStatement(
                            insertSql
                    );

            insertStatement.setString(
                    1,
                    "Ali"
            );

            insertStatement.setInt(
                    2,
                    20
            );

            int rowsInserted =
                    insertStatement.executeUpdate();

            System.out.println(
                    rowsInserted
                            + " record inserted."
            );
            String selectSql =
                    "SELECT * FROM students";
            PreparedStatement selectStatement =
                    connection.prepareStatement(
                            selectSql
                    );
            ResultSet resultSet =
                    selectStatement.executeQuery();
            System.out.println(
                    "\n=== Student Records ==="
            );
            while (resultSet.next()) {
                System.out.println(
                        resultSet.getInt("id")
                                + " | "
                                + resultSet.getString("name")
                                + " | "
                                + resultSet.getInt("age")
                );
            }
            String updateSql =
                    "UPDATE students SET age = ? WHERE name = ?";
            PreparedStatement updateStatement =
                    connection.prepareStatement(
                            updateSql
                    );
            updateStatement.setInt(
                    1,
                    21
            );
            updateStatement.setString(
                    2,
                    "Ali"
            );
            int rowsUpdated =
                    updateStatement.executeUpdate();
            System.out.println(
                    rowsUpdated
                            + " record updated."
            );
            String deleteSql =
                    "DELETE FROM students WHERE name = ?";

            PreparedStatement deleteStatement =
                    connection.prepareStatement(
                            deleteSql
                    );

            deleteStatement.setString(
                    1,
                    "Ali"
            );

            int rowsDeleted =
                    deleteStatement.executeUpdate();

            System.out.println(
                    rowsDeleted
                            + " record deleted."
            );




        } catch (SQLException e) {
            throw new RuntimeException(e);
        }



    }

}