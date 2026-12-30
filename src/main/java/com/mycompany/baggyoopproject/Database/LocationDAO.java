package com.mycompany.baggyoopproject.Database;

/**
 *
 * @author navee
 */

import com.mycompany.baggyoopproject.Models.Location;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LocationDAO {

    public java.util.List<Location> findAll() throws SQLException {
        String sql = """
            SELECT locationID, locationCode, locationName, airportID
            FROM Location
            ORDER BY locationCode
            """;
        java.util.List<Location> locations = new java.util.ArrayList<>();
        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet result = statement.executeQuery()) {
            while (result.next()) {
                locations.add(new Location(
                        result.getString("locationID"),
                        result.getString("locationCode"),
                        result.getString("locationName"),
                        result.getString("airportID")));
            }
        }
        return locations;
    }

    public Location findByLocationCode(String locationCode)
            throws SQLException {

        String sql = """
            SELECT locationID, locationCode, locationName, airportID
            FROM Location
            WHERE locationCode = ?
            """;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, locationCode);

            try (ResultSet result = statement.executeQuery()) {
                if (!result.next()) {
                    return null;
                }

                return new Location(
                    result.getString("locationID"),
                    result.getString("locationCode"),
                    result.getString("locationName"),
                    result.getString("airportID")
                );
            }
        }
    }
}
