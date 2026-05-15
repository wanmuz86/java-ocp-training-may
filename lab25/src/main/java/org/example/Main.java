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
            // Connect to database
            // Connection - Interface
            // DriverManager.getConnection -> connection to database
            // Example of singleton -> to ensure that there is only one connection to database

            // In singleton -> constructor is private to prevent external class to initialize it
            // and ensure only one instance available


            Connection connection =
                    DriverManager.getConnection(
                            url,
                            username,
                            password
                    );
            System.out.println(
                    "Database connected successfully."

            );

            String insertSql = "INSERT INTO students(name,age) VALUES (?,?)";
            // Using preparestatement to call SQL Insert Query
            // Why we use PreparedStatement -> Security slide -> To avoid SQL injection
            PreparedStatement insertStatement =
                    connection.prepareStatement(insertSql);

            // parameter 1 -> first ? -> name
            // parameter 2 -> second ? => age
            insertStatement.setString(1, "Wan");
            insertStatement.setInt(2,20);
            int rowInserted = insertStatement.executeUpdate();
            System.out.println(
                    rowInserted + " record inserted"
            );

            String selectSql = "SELECT * FROM students";
            PreparedStatement selectStatement = connection.prepareStatement(selectSql);
            ResultSet resultSet = selectStatement.executeQuery();
            System.out.println("\n === Student records ===");
            while (resultSet.next()){
                System.out.println(resultSet.getInt("id")+
                        " | "+ resultSet.getString("name")+ "| "+
                        resultSet.getInt("age"));
            }
            String updateSql = "Update students SET age = ? WHERE id = ?";
            PreparedStatement updateStatement =
                    connection.prepareStatement(updateSql);
            updateStatement.setInt(1, 21);
            updateStatement.setInt(2, 23);

            // the number of rows affected by the statement
            int rowsUpdated = updateStatement.executeUpdate();
            System.out.println(rowsUpdated + " record updated");

            String deleteSql = "DELETE FROM students WHERE id= ?";
            PreparedStatement deleteStatement =
                    connection.prepareStatement(deleteSql);
            deleteStatement.setInt(1,23);
            int rowsDeleted = deleteStatement.executeUpdate();
            System.out.println(rowsDeleted + " record has been deleted");

            connection.close();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }



    }
}