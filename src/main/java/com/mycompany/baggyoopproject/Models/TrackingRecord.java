package com.mycompany.baggyoopproject.Models;

/**
 *
 * @author navee
 */

public class TrackingRecord {
    private final String trackingID;
    private final String baggageTagNumber;
    private final String updaterID;
    private final String flightID;
    private final String timestamp;
    private final String status;
    private final String locationID;
    private final String remarks;
    private final String locationName;
    private final String flightNumber;
    private final String airlineName;
    private final String updaterContact;

    public TrackingRecord(String trackingID, String baggageTagNumber,
                          String updaterID, String flightID, String timestamp,
                          String status, String locationID, String remarks) {
        this.trackingID = trackingID;
        this.baggageTagNumber = baggageTagNumber;
        this.updaterID = updaterID;
        this.flightID = flightID;
        this.timestamp = timestamp;
        this.status = status;
        this.locationID = locationID;
        this.remarks = remarks;
        this.locationName = null;
        this.flightNumber = null;
        this.airlineName = null;
        this.updaterContact = null;
    }

    public TrackingRecord(String trackingID, String baggageTagNumber,
                          String updaterID, String flightID, String timestamp,
                          String status, String locationID, String remarks,
                          String locationName, String flightNumber,
                          String airlineName, String updaterContact) {
        this.trackingID = trackingID;
        this.baggageTagNumber = baggageTagNumber;
        this.updaterID = updaterID;
        this.flightID = flightID;
        this.timestamp = timestamp;
        this.status = status;
        this.locationID = locationID;
        this.remarks = remarks;
        this.locationName = locationName;
        this.flightNumber = flightNumber;
        this.airlineName = airlineName;
        this.updaterContact = updaterContact;
    }
    public TrackingRecord(String trackingID, String baggageTagNumber,
                          String updaterID, String flightID, 
                          String status, String locationID, String remarks) {
        this.trackingID = trackingID;
        this.baggageTagNumber = baggageTagNumber;
        this.updaterID = updaterID;
        this.flightID = flightID;
        this.status = status;
        this.locationID = locationID;
        this.remarks = remarks;
        this.timestamp = "";
        this.locationName = null;
        this.flightNumber = null;
        this.airlineName = null;
        this.updaterContact = null;
    }

    public String getTrackingID() { return trackingID; }
    public String getBaggageTagNumber() { return baggageTagNumber; }
    public String getUpdaterID() { return updaterID; }
    public String getFlightID() { return flightID; }
    public String getTimestamp() { return timestamp; }
    public String getStatus() { return status; }
    public String getLocationID() { return locationID; }
    public String getRemarks() { return remarks; }
    public String getLocationName() { return locationName; }
    public String getFlightNumber() { return flightNumber; }
    public String getAirlineName() { return airlineName; }
    public String getUpdaterContact() { return updaterContact; }
}
