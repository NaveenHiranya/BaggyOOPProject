/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.baggyoopproject.Models;

/**
 *
 * @author navee
 */

public class Flight {
    private String flightID;
    private String flightNumber;
    private String airlineID;
    private String departureAirportID;
    private String arrivalAirportID;
    private String departureDate;
    private String departureTime;
    private String arrivalDate;
    private String arrivalTime;

    public Flight(String flightID, String flightNumber, String airlineID,
                  String departureAirportID, String arrivalAirportID,
                  String departureDate, String departureTime,
                  String arrivalDate, String arrivalTime) {
        this.flightID = flightID;
        this.flightNumber = flightNumber;
        this.airlineID = airlineID;
        this.departureAirportID = departureAirportID;
        this.arrivalAirportID = arrivalAirportID;
        this.departureDate = departureDate;
        this.departureTime = departureTime;
        this.arrivalDate = arrivalDate;
        this.arrivalTime = arrivalTime;
    }

    public String getFlightID() { return flightID; }
    public String getFlightNumber() { return flightNumber; }
    public String getAirlineID() { return airlineID; }
    public String getDepartureAirportID() { return departureAirportID; }
    public String getArrivalAirportID() { return arrivalAirportID; }
    public String getDepartureDate() { return departureDate; }
    public String getDepartureTime() { return departureTime; }
    public String getArrivalDate() { return arrivalDate; }
    public String getArrivalTime() { return arrivalTime; }
}