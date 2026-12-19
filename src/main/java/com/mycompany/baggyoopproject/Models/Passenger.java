package com.mycompany.baggyoopproject.Models;

/**
 *
 * @author navee
 */
public class Passenger {
    private String passengerID; // e.g., PA001
    private String personID;    // e.g., P006
    private String passport;    // e.g., N1234567
    private String nationality; // e.g., Sri Lankan

    public Passenger(String passengerID, String personID, String passport, String nationality) {
        this.passengerID = passengerID;
        this.personID = personID;
        this.passport = passport;
        this.nationality = nationality;
    }

    // Getters
    public String getPassengerID() { return passengerID; }
    public String getPersonID() { return personID; }
    public String getPassport() { return passport; }
    public String getNationality() { return nationality; }
}