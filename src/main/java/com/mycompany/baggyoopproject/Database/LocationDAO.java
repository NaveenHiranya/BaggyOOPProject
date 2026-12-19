/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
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