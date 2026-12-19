/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.baggyoopproject.Database;

/**
 *
 * @author navee
 */
import com.mycompany.baggyoopproject.Models.Passenger;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PassengerDAO {

    public String generatePassengerID() throws SQLException {
        String sql = """
            SELECT passengerID
            FROM passenger
            WHERE passengerID LIKE 'PA%'
            ORDER BY CAST(SUBSTRING(passengerID, 3) AS UNSIGNED) DESC
            LIMIT 1
            """;

        try (Connection connection = DatabaseConnection.getConnection(); PreparedStatement statement = connection.prepareStatement(sql); ResultSet result = statement.executeQuery()) {

            if (result.next()) {
                String lastID = result.getString("passengerID");
                int number = Integer.parseInt(lastID.substring(2));
                return String.format("PA%03d", number + 1);
            }

            return "PA001";
        }
    }

    public boolean savePassenger(Passenger passenger) throws SQLException {
        String sql = """
            INSERT INTO passenger
                (passengerID, personID, passportNumber, nationality)
            VALUES (?, ?, ?, ?)
            """;

        try (Connection connection = DatabaseConnection.getConnection(); PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, passenger.getPassengerID());
            statement.setString(2, passenger.getPersonID());
            statement.setString(3, passenger.getPassport());
            statement.setString(4, passenger.getNationality());

            return statement.executeUpdate() > 0;
        }
    }

    public Passenger findByPersonID(String personID) throws SQLException {
        String sql = """
        SELECT passengerID, personID, passportNumber, nationality
        FROM Passenger
        WHERE personID = ?
        """;

        try (Connection connection = DatabaseConnection.getConnection(); PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, personID);

            try (ResultSet result = statement.executeQuery()) {
                if (!result.next()) {
                    return null;
                }

                return new Passenger(
                        result.getString("passengerID"),
                        result.getString("personID"),
                        result.getString("passportNumber"),
                        result.getString("nationality")
                );
            }
        }
    }
}
