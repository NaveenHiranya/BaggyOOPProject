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

    public java.util.List<Flight> findAll() throws SQLException {
        String sql = """
            SELECT flightID, flightNumber, airlineID,
                   departureAirportID, arrivalAirportID,
                   departureDate, departureTime, arrivalDate, arrivalTime
            FROM Flight
            ORDER BY departureDate, departureTime, flightNumber
            """;
        java.util.List<Flight> flights = new java.util.ArrayList<>();
        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet result = statement.executeQuery()) {
            while (result.next()) {
                flights.add(new Flight(
                        result.getString("flightID"),
                        result.getString("flightNumber"),
                        result.getString("airlineID"),
                        result.getString("departureAirportID"),
                        result.getString("arrivalAirportID"),
                        result.getString("departureDate"),
                        result.getString("departureTime"),
                        result.getString("arrivalDate"),
                        result.getString("arrivalTime")));
            }
        }
        return flights;
    }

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
