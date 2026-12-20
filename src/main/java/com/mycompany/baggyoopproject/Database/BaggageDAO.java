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

    public String findBaggageInformation(String tagNumber) throws SQLException {
        String sql = """
            SELECT b.tagNumber,
                   b.status AS baggageStatus,
                   p.contactNo,
                   l.locationName,
                   l.locationCode,
                   tr.status AS latestStatus,
                   tr.timestamp AS latestTimestamp,
                   f.flightNumber,
                   a.airlineName,
                   bf.sequenceNumber,
                   destination.airportName AS destinationAirport,
                   destination.city AS destinationCity,
                   destination.country AS destinationCountry
            FROM Baggage b
            LEFT JOIN Passenger passenger ON passenger.passengerID = b.passengerID
            LEFT JOIN Person p ON p.personID = passenger.personID
            LEFT JOIN TrackingRecord tr ON tr.trackingID = (
                SELECT latest.trackingID
                FROM TrackingRecord latest
                WHERE latest.baggageTagNumber = b.tagNumber
                ORDER BY latest.timestamp DESC
                LIMIT 1
            )
            LEFT JOIN Location l
                ON l.locationID = COALESCE(tr.locationID, b.currentLocationID)
            LEFT JOIN BaggageFlight bf ON bf.baggageTagNumber = b.tagNumber
            LEFT JOIN Flight f ON f.flightID = bf.flightID
            LEFT JOIN Airline a ON a.airlineID = f.airlineID
            LEFT JOIN Airport destination
                ON destination.airportID = f.arrivalAirportID
               AND bf.sequenceNumber = (
                   SELECT MAX(lastFlight.sequenceNumber)
                   FROM BaggageFlight lastFlight
                   WHERE lastFlight.baggageTagNumber = b.tagNumber
               )
            WHERE b.tagNumber = ?
            ORDER BY bf.sequenceNumber ASC
            """;

        StringBuilder information = new StringBuilder();
        String destination = "Not assigned";
        String location = "Not recorded";
        String passengerContact = "Not provided";
        String lastStatus = "Not recorded";
        String lastUpdatedAt = null;
        boolean baggageFound = false;
        boolean hasFlightSequence = false;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, tagNumber);

            try (ResultSet result = statement.executeQuery()) {
                while (result.next()) {
                    baggageFound = true;

                    String destinationAirport = result.getString("destinationAirport");
                    if (destinationAirport != null) {
                        String city = result.getString("destinationCity");
                        String country = result.getString("destinationCountry");
                        destination = destinationAirport
                                + (city == null || city.isBlank() ? "" : " — " + city)
                                + (country == null || country.isBlank() ? "" : ", " + country);
                    }

                    String locationName = result.getString("locationName");
                    String locationCode = result.getString("locationCode");
                    if (locationName != null || locationCode != null) {
                        location = locationName == null ? locationCode : locationName;
                        if (locationName != null && locationCode != null
                                && !locationCode.equals(locationName)) {
                            location += " (" + locationCode + ")";
                        }
                    }

                    String contact = result.getString("contactNo");
                    if (contact != null && !contact.isBlank()) {
                        passengerContact = contact;
                    }

                    String trackingStatus = result.getString("latestStatus");
                    String baggageStatus = result.getString("baggageStatus");
                    if (trackingStatus != null && !trackingStatus.isBlank()) {
                        lastStatus = trackingStatus;
                        lastUpdatedAt = result.getString("latestTimestamp");
                    } else if (baggageStatus != null && !baggageStatus.isBlank()) {
                        lastStatus = baggageStatus;
                    }

                    String flightNumber = result.getString("flightNumber");
                    if (flightNumber != null && !flightNumber.isBlank()) {
                        if (!hasFlightSequence) {
                            information.append("Flight sequence:\n");
                            hasFlightSequence = true;
                        }
                        String airline = result.getString("airlineName");
                        Object sequenceNumber = result.getObject("sequenceNumber");
                        information.append("  ")
                                .append(sequenceNumber == null ? "?" : sequenceNumber)
                                .append(". ")
                                .append(airline == null || airline.isBlank()
                                        ? flightNumber : airline + " — " + flightNumber)
                                .append("\n");
                    }
                }
            }
        }

        if (!baggageFound) {
            return null;
        }

        String sequence = hasFlightSequence
                ? information.toString() : "Flight sequence: Not assigned\n";
        return "BAGGAGE INFORMATION\n"
                + "Tag number: " + tagNumber + "\n"
                + "Destination: " + destination + "\n"
                + "Last updated location: " + location + "\n"
                + sequence
                + "Passenger contact: " + passengerContact + "\n"
                + "Last updated status: " + lastStatus
                + (lastUpdatedAt == null ? "" : " (" + lastUpdatedAt + ")");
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
