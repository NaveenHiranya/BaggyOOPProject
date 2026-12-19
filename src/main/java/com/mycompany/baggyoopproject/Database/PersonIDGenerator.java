/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.baggyoopproject.Database;

/**
 *
 * @author navee
 */
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PersonIDGenerator {

    public static String generateNextPersonID() throws SQLException {
        String sql = """
            SELECT personID
            FROM Person
            WHERE personID LIKE 'P%'
            ORDER BY CAST(SUBSTRING(personID, 2) AS UNSIGNED) DESC
            LIMIT 1
            """;

        try (Connection connection = DatabaseConnection.getConnection(); PreparedStatement statement = connection.prepareStatement(sql); ResultSet result = statement.executeQuery()) {

            if (result.next()) {
                String lastID = result.getString("personID");
                int lastNumber = Integer.parseInt(lastID.substring(1));
                return String.format("P%03d", lastNumber + 1);
            }

            // First ID, used when the table has no person IDs yet
            return "P001";
        }
    }
}
