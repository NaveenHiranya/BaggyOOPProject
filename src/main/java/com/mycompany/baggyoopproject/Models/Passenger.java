package com.mycompany.baggyoopproject.Models;

/**
 *
 * @author navee
 */
public class Passenger extends Person {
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

    public Passenger(String passengerID, String personID, String passport, String nationality,
                     String firstName, String lastName, String address, String role,
                     String contactNumber, String userName, String password) {
        super(personID, firstName, lastName, address, role, contactNumber, userName, password);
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
