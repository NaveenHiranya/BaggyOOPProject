/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.baggyoopproject.Models;

/**
 *
 * @author navee
 */
public class Person {
    private String passengerID;
    private String firstName;
    private String lastName;
    private String address;
    private String role;
    private String contactNumber;
    private String userName;
    private String password;
    private String accountStatus;

    // Default constructor
    public Person() {
    }

    // Parameterized constructor
    public Person(String passengerID, String firstName, String lastName, String address,
                  String role, String contactNumber, String userName, String password) {
        this.passengerID = passengerID;
        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
        this.role = role;
        this.contactNumber = contactNumber;
        this.userName = userName;
        this.password = password;
        this.accountStatus = "registered as passenger";
    }

    // Getters and Setters
    public String getPassengerID() {
        return passengerID;
    }
    
    public String getAccountStatus() {
        return accountStatus;
    }
    
    public void setAccountStatus(String status){
        this.accountStatus = status;
    }

    public void setPassengerID(String passengerID) {
        
        this.passengerID = passengerID;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
    
    public String GetName(){
        return firstName + " " + lastName;
    }
}