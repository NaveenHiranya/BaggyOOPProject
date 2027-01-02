package com.mycompany.baggyoopproject.Database;

/**
 *
 * @author navee
 */
import com.mycompany.baggyoopproject.Models.LostBaggageReport;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LostBaggageReportDAO {

    public String generateReportID() throws SQLException {
        String sql = """
            SELECT reportID
            FROM LostBaggageReport
            WHERE reportID LIKE 'LR%'
            ORDER BY CAST(SUBSTRING(reportID, 3) AS UNSIGNED) DESC
            LIMIT 1
            """;

        try (Connection connection = DatabaseConnection.getConnection(); PreparedStatement statement = connection.prepareStatement(sql); ResultSet result = statement.executeQuery()) {

            if (result.next()) {
                String lastID = result.getString("reportID");
                int number = Integer.parseInt(lastID.substring(2));
                return String.format("LR%03d", number + 1);
            }

            return "LR001";
        }
    }

    public boolean save(LostBaggageReport report) throws SQLException {
        String sql = """
            INSERT INTO LostBaggageReport
                (reportID, tagNumber, passengerID, officerID, reason,
                 status, reportDate, resolvedDate)
            VALUES (?, ?, ?, ?, ?, ?, CURRENT_TIMESTAMP, NULL)
            """;

        try (Connection connection = DatabaseConnection.getConnection(); PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, report.getReportID());
            statement.setString(2, report.getTagNumber());
            statement.setString(3, report.getPassengerID());

            if (report.getOfficerID() == null) {
                statement.setNull(4, java.sql.Types.VARCHAR);
            } else {
                statement.setString(4, report.getOfficerID());
            }

            statement.setString(5, report.getReason());
            statement.setString(6, report.getStatus());

            return statement.executeUpdate() > 0;
        }
    }

    public java.util.List<LostBaggageReport> findAll() throws SQLException {
        String sql = """
        SELECT r.reportID, r.tagNumber, r.passengerID, r.officerID,
               r.reason, r.status, r.reportDate, r.resolvedDate,
               passengerPerson.contactNo AS passengerContactNumber,
               officerPerson.contactNo AS officerContactNumber,
               officerPerson.name AS officerName
        FROM LostBaggageReport r
        LEFT JOIN Passenger pa ON pa.passengerID = r.passengerID
        LEFT JOIN Person passengerPerson ON passengerPerson.personID = pa.personID
        LEFT JOIN Employee officer ON officer.employeeID = r.officerID
        LEFT JOIN Person officerPerson ON officerPerson.personID = officer.personID
        ORDER BY r.reportDate DESC
        """;

        java.util.List<LostBaggageReport> reports = new java.util.ArrayList<>();

        try (Connection connection = DatabaseConnection.getConnection(); PreparedStatement statement = connection.prepareStatement(sql); ResultSet result = statement.executeQuery()) {

            while (result.next()) {
                reports.add(new LostBaggageReport(
                        result.getString("reportID"),
                        result.getString("tagNumber"),
                        result.getString("passengerID"),
                        result.getString("officerID"),
                        result.getString("reason"),
                        result.getString("status"),
                        result.getTimestamp("reportDate"),
                        result.getTimestamp("resolvedDate"),
                        result.getString("passengerContactNumber"),
                        result.getString("officerContactNumber"),
                        result.getString("officerName")
                ));
            }
        }

        return reports;
    }

    public java.util.List<LostBaggageReport> findByPassengerID(String passengerID)
            throws SQLException {

        String sql = """
        SELECT r.reportID, r.tagNumber, r.passengerID, r.officerID,
               r.reason, r.status, r.reportDate, r.resolvedDate,
               officerPerson.contactNo AS officerContactNumber,
               officerPerson.name AS officerName
        FROM LostBaggageReport r
        LEFT JOIN Employee officer ON officer.employeeID = r.officerID
        LEFT JOIN Person officerPerson ON officerPerson.personID = officer.personID
        WHERE r.passengerID = ?
        ORDER BY r.tagNumber, r.reportDate DESC
        """;

        java.util.List<LostBaggageReport> reports = new java.util.ArrayList<>();

        try (Connection connection = DatabaseConnection.getConnection(); PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, passengerID);

            try (ResultSet result = statement.executeQuery()) {
                while (result.next()) {
                    reports.add(new LostBaggageReport(
                            result.getString("reportID"),
                            result.getString("tagNumber"),
                            result.getString("passengerID"),
                            result.getString("officerID"),
                            result.getString("reason"),
                            result.getString("status"),
                            result.getTimestamp("reportDate"),
                            result.getTimestamp("resolvedDate"),
                            null,
                            result.getString("officerContactNumber"),
                            result.getString("officerName")
                    ));
                }
            }
        }

        return reports;
    }

    public boolean updateReport(String reportID, String officerID,
            String status) throws SQLException {
        boolean resolved = "Resolved".equalsIgnoreCase(status);

        String sql = """
        UPDATE LostBaggageReport
        SET officerID = ?,
            status = ?,
            resolvedDate = ?
        WHERE reportID = ?
        """;

        try (Connection connection = DatabaseConnection.getConnection(); PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, officerID);
            statement.setString(2, status);

            if (resolved) {
                statement.setTimestamp(
                        3, new java.sql.Timestamp(System.currentTimeMillis())
                );
            } else {
                statement.setNull(3, java.sql.Types.TIMESTAMP);
            }

            statement.setString(4, reportID);
            return statement.executeUpdate() > 0;
        }
    }
}
