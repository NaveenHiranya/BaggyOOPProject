package com.mycompany.baggyoopproject.Models;

/**
 *
 * @author navee
 */

public class LostBaggageReport {
    private final String reportID;
    private final String tagNumber;
    private final String passengerID;
    private final String officerID;
    private final String reason;
    private final String status;
    private final java.sql.Timestamp reportDate;
    private final java.sql.Timestamp resolvedDate;
    private final String passengerContactNumber;
    private final String officerContactNumber;
    private final String officerName;

    public LostBaggageReport(String reportID, String tagNumber,
                             String passengerID, String officerID,
                             String reason, String status) {
        this(reportID, tagNumber, passengerID, officerID,
             reason, status, null, null, null);
    }

    public LostBaggageReport(String reportID, String tagNumber,
                             String passengerID, String officerID,
                             String reason, String status,
                             java.sql.Timestamp reportDate,
                             java.sql.Timestamp resolvedDate) {
        this(reportID, tagNumber, passengerID, officerID, reason, status,
                reportDate, resolvedDate, null, null);
    }

    public LostBaggageReport(String reportID, String tagNumber,
                             String passengerID, String officerID,
                             String reason, String status,
                             java.sql.Timestamp reportDate,
                             java.sql.Timestamp resolvedDate,
                             String passengerContactNumber) {
        this(reportID, tagNumber, passengerID, officerID, reason, status,
                reportDate, resolvedDate, passengerContactNumber, null);
    }

    public LostBaggageReport(String reportID, String tagNumber,
                             String passengerID, String officerID,
                             String reason, String status,
                             java.sql.Timestamp reportDate,
                             java.sql.Timestamp resolvedDate,
                             String passengerContactNumber,
                             String officerContactNumber) {
        this(reportID, tagNumber, passengerID, officerID, reason, status,
                reportDate, resolvedDate, passengerContactNumber,
                officerContactNumber, null);
    }

    public LostBaggageReport(String reportID, String tagNumber,
                             String passengerID, String officerID,
                             String reason, String status,
                             java.sql.Timestamp reportDate,
                             java.sql.Timestamp resolvedDate,
                             String passengerContactNumber,
                             String officerContactNumber,
                             String officerName) {
        this.reportID = reportID;
        this.tagNumber = tagNumber;
        this.passengerID = passengerID;
        this.officerID = officerID;
        this.reason = reason;
        this.status = status;
        this.reportDate = reportDate;
        this.resolvedDate = resolvedDate;
        this.passengerContactNumber = passengerContactNumber;
        this.officerContactNumber = officerContactNumber;
        this.officerName = officerName;
    }

    public String getReportID() { return reportID; }
    public String getTagNumber() { return tagNumber; }
    public String getPassengerID() { return passengerID; }
    public String getOfficerID() { return officerID; }
    public String getReason() { return reason; }
    public String getStatus() { return status; }
    public java.sql.Timestamp getReportDate() { return reportDate; }
    public java.sql.Timestamp getResolvedDate() { return resolvedDate; }
    public String getPassengerContactNumber() { return passengerContactNumber; }
    public String getOfficerContactNumber() { return officerContactNumber; }
    public String getOfficerName() { return officerName; }
}
