package com.mycompany.baggyoopproject.Models;

/**
 *
 * @author navee
 */

public class Location {
    private String locationID;
    private String locationCode;
    private String locationName;
    private String airportID;

    public Location(String locationID, String locationCode,
                    String locationName, String airportID) {
        this.locationID = locationID;
        this.locationCode = locationCode;
        this.locationName = locationName;
        this.airportID = airportID;
    }

    public String getLocationID() {
        return locationID;
    }

    public String getLocationCode() {
        return locationCode;
    }

    public String getLocationName() {
        return locationName;
    }

    public String getAirportID() {
        return airportID;
    }
}