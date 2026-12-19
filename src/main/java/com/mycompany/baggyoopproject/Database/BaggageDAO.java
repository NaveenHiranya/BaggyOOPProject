/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.baggyoopproject.Database;

/**
 *
 * @author navee
 */
import com.mycompany.baggyoopproject.Models.Baggage;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import com.mycompany.baggyoopproject.Models.Flight;

public class BaggageDAO {

    public String generateTagNumber() throws SQLException {
        String sql = """
            SELECT tagNumber
            FROM Baggage
            WHERE tagNumber LIKE 'BG%'
            ORDER BY CAST(SUBSTRING(tagNumber, 3) AS UNSIGNED) DESC
            LIMIT 1
            """;

        try (Connection connection = DatabaseConnection.getConnection(); PreparedStatement statement = connection.prepareStatement(sql); ResultSet result = statement.executeQuery()) {

            if (result.next()) {
                String lastTag = result.getString("tagNumber");
                int number = Integer.parseInt(lastTag.substring(2));
                return String.format("BG%05d", number + 1);
            }

            return "BG10001";
        }
    }

    public boolean saveBaggage(Baggage baggage) throws SQLException {
        String sql = """
            INSERT INTO Baggage
                (tagNumber, passengerID, weight, status, currentLocationID)
            VALUES (?, ?, ?, ?, ?)
            """;

        try (Connection connection = DatabaseConnection.getConnection(); PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, baggage.getTagNumber());
            statement.setString(2, baggage.getPassengerID());
            statement.setDouble(3, baggage.getWeight());
            statement.setString(4, baggage.getStatus());
            statement.setString(5, baggage.getCurrentLocationID());

            return statement.executeUpdate() > 0;
        }
    }

    public void saveBaggageFlights(
            String baggageTagNumber, java.util.List<Flight> flights)
            throws SQLException {

        String sql = """
        INSERT INTO BaggageFlight
            (baggageTagNumber, flightID, sequenceNumber)
        VALUES (?, ?, ?)
        """;

        try (Connection connection = DatabaseConnection.getConnection(); PreparedStatement statement = connection.prepareStatement(sql)) {

            for (int i = 0; i < flights.size(); i++) {
                statement.setString(1, baggageTagNumber);
                statement.setString(2, flights.get(i).getFlightID());
                statement.setInt(3, i + 1);
                statement.addBatch();
            }

            statement.executeBatch();
        }
    }

    public java.util.List<Baggage> findAllByPassengerID(String passengerID)
            throws SQLException {

        String sql = """
        SELECT b.tagNumber, b.passengerID, b.weight, b.status,
               l.locationCode
        FROM Baggage b
        LEFT JOIN Location l ON l.locationID = b.currentLocationID
        WHERE b.passengerID = ?
        ORDER BY b.tagNumber DESC
        """;

        java.util.List<Baggage> bags = new java.util.ArrayList<>();

        try (Connection connection = DatabaseConnection.getConnection(); PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, passengerID);

            try (ResultSet result = statement.executeQuery()) {
                while (result.next()) {
                    bags.add(new Baggage(
                            result.getString("tagNumber"),
                            result.getString("passengerID"),
                            result.getDouble("weight"),
                            result.getString("status"),
                            result.getString("locationCode")
                    ));
                }
            }
        }

        return bags;
    }

    public Baggage findByTagNumber(String tagNumber) throws SQLException {
        String sql = """
        SELECT b.tagNumber, b.passengerID, b.weight, b.status,
               l.locationCode
        FROM Baggage b
        LEFT JOIN Location l ON l.locationID = b.currentLocationID
        WHERE b.tagNumber = ?
        """;

        try (Connection connection = DatabaseConnection.getConnection(); PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, tagNumber);

            try (ResultSet result = statement.executeQuery()) {
                if (!result.next()) {
                    return null;
                }

                return new Baggage(
                        result.getString("tagNumber"),
                        result.getString("passengerID"),
                        result.getDouble("weight"),
                        result.getString("status"),
                        result.getString("locationCode")
                );
            }
        }
    }


    public boolean deleteBaggage(String tagNumber) throws SQLException {

        String deleteReports
                = "DELETE FROM LostBaggageReport WHERE tagNumber = ?";

        String deleteTracking
                = "DELETE FROM TrackingRecord WHERE baggageTagNumber = ?";

        String deleteFlights
                = "DELETE FROM BaggageFlight WHERE baggageTagNumber = ?";

        String deleteBaggage
                = "DELETE FROM Baggage WHERE tagNumber = ?";

        try (Connection con = DatabaseConnection.getConnection()) {

            con.setAutoCommit(false);

            try {

                try (PreparedStatement ps = con.prepareStatement(deleteReports)) {
                    ps.setString(1, tagNumber);
                    ps.executeUpdate();
                }

                try (PreparedStatement ps = con.prepareStatement(deleteTracking)) {
                    ps.setString(1, tagNumber);
                    ps.executeUpdate();
                }

                try (PreparedStatement ps = con.prepareStatement(deleteFlights)) {
                    ps.setString(1, tagNumber);
                    ps.executeUpdate();
                }

                int rowsDeleted;

                try (PreparedStatement ps = con.prepareStatement(deleteBaggage)) {
                    ps.setString(1, tagNumber);
                    rowsDeleted = ps.executeUpdate();
                }

                if (rowsDeleted != 1) {
                    throw new SQLException("Baggage record was not found.");
                }

                con.commit();
                return true;

            } catch (SQLException e) {

                con.rollback();
                throw e;

            } finally {
                con.setAutoCommit(true);
            }
        }
    }
    

}
