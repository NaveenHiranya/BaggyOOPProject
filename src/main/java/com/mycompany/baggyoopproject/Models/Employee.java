/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.baggyoopproject.Models;

/**
 *
 * @author navee
 */
public class Employee {
    private String employeeID;
    private String personID;
    private String roleName; // e.g. "Administrator"
    private String shift;

    public Employee(String employeeID, String personID,
                    String roleName, String shift) {
        this.employeeID = employeeID;
        this.personID = personID;
        this.roleName = roleName;
        this.shift = shift;
    }

    public String getEmployeeID() {
        return employeeID;
    }

    public String getPersonID() {
        return personID;
    }

    public String getRoleName() {
        return roleName;
    }

    public String getShift() {
        return shift;
    }
}