/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.baggyoopproject.Database;

/**
 *
 * @author navee
 */
import com.mycompany.baggyoopproject.Models.TrackingRecord;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TrackingRecordDAO {

    public List<TrackingRecord> findByBaggageTag(String tagNumber)
            throws SQLException {

        String sql = """
            SELECT tr.trackingID, tr.baggageTagNumber, tr.updaterID,
                   tr.flightID, tr.timestamp, tr.status, tr.locationID,
                   tr.remarks, l.locationName, f.flightNumber, a.airlineName
            FROM TrackingRecord tr
            LEFT JOIN Location l ON tr.locationID = l.locationID
            LEFT JOIN Flight f ON tr.flightID = f.flightID
            LEFT JOIN Airline a ON f.airlineID = a.airlineID
            WHERE tr.baggageTagNumber = ?
            ORDER BY tr.timestamp DESC
            """;

        List<TrackingRecord> records = new ArrayList<>();

        try (Connection connection = DatabaseConnection.getConnection(); PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, tagNumber);

            try (ResultSet result = statement.executeQuery()) {
                while (result.next()) {
                    records.add(new TrackingRecord(
                            result.getString("trackingID"),
                            result.getString("baggageTagNumber"),
                            result.getString("updaterID"),
                            result.getString("flightID"),
                            result.getString("timestamp"),
                            result.getString("status"),
                            result.getString("locationID"),
                            result.getString("remarks"),
                            result.getString("locationName"),
                            result.getString("flightNumber"),
                            result.getString("airlineName")
                    ));
                }
            }
        }

        return records;
    }

    public String generateTrackingID() throws SQLException {
        String sql = """
            SELECT trackingID
            FROM TrackingRecord
            WHERE trackingID LIKE 'T%'
            ORDER BY CAST(SUBSTRING(trackingID, 2) AS UNSIGNED) DESC
            LIMIT 1
            """;

        try (Connection connection = DatabaseConnection.getConnection(); PreparedStatement statement = connection.prepareStatement(sql); ResultSet result = statement.executeQuery()) {

            if (result.next()) {
                String lastID = result.getString("trackingID");
                int number = Integer.parseInt(lastID.substring(1));
                return String.format("T%03d", number + 1);
            }

            return "T001";
        }
    }

    public boolean save(TrackingRecord record) throws SQLException {
        String sql = """
            INSERT INTO TrackingRecord
                (trackingID, baggageTagNumber, updaterID, flightID,
                 timestamp, status, locationID, remarks)
            VALUES (?, ?, ?, ?, CURRENT_TIMESTAMP, ?, ?, ?)
            """;

        try (Connection connection = DatabaseConnection.getConnection(); PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, record.getTrackingID());
            statement.setString(2, record.getBaggageTagNumber());
            statement.setString(3, record.getUpdaterID());
            statement.setString(4, record.getFlightID());
            statement.setString(5, record.getStatus());
            statement.setString(6, record.getLocationID());
            statement.setString(7, record.getRemarks());

            return statement.executeUpdate() > 0;
        }
    }
}
