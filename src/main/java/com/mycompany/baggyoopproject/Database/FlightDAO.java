/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.baggyoopproject.Database;

/**
 *
 * @author navee
 */


import com.mycompany.baggyoopproject.Models.Flight;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class FlightDAO {

    public Flight findByFlightNumber(String flightNumber)
            throws SQLException {

        String sql = """
            SELECT flightID, flightNumber, airlineID,
                   departureAirportID, arrivalAirportID,
                   departureDate, departureTime, arrivalDate, arrivalTime
            FROM Flight
            WHERE flightNumber = ?
            """;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, flightNumber);

            try (ResultSet result = statement.executeQuery()) {
                if (!result.next()) {
                    return null;
                }

                return new Flight(
                    result.getString("flightID"),
                    result.getString("flightNumber"),
                    result.getString("airlineID"),
                    result.getString("departureAirportID"),
                    result.getString("arrivalAirportID"),
                    result.getString("departureDate"),
                    result.getString("departureTime"),
                    result.getString("arrivalDate"),
                    result.getString("arrivalTime")
                );
            }
        }
    }
}