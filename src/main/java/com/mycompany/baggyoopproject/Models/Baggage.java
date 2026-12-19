/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.baggyoopproject.Models;

/**
 *
 * @author navee
 */
public class Baggage {
    private String tagNumber;
    private String passengerID;
    private double weight;
    private String status;
    private String currentLocationID;

    public Baggage(String tagNumber, String passengerID, double weight,
                   String status, String currentLocationID) {
        this.tagNumber = tagNumber;
        this.passengerID = passengerID;
        this.weight = weight;
        this.status = status;
        this.currentLocationID = currentLocationID;
    }

    public String getTagNumber() {
        return tagNumber;
    }

    public String getPassengerID() {
        return passengerID;
    }

    public double getWeight() {
        return weight;
    }

    public String getStatus() {
        return status;
    }

    public String getCurrentLocationID() {
        return currentLocationID;
    }
    @Override
    public String toString() {
        return "Tag: " + tagNumber
                + " | Weight: " + weight + " kg"
                + " | Status: " + status
                + " | Location: " + currentLocationID;
    }

    public String getLocationCode() {
        return currentLocationID;
    }
}