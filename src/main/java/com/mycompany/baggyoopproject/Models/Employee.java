package com.mycompany.baggyoopproject.Models;

/**
 *
 * @author navee
 */
public class Employee extends Person {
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

    public Employee(String employeeID, String personID, String roleName, String shift,
                    String firstName, String lastName, String address, String role,
                    String contactNumber, String userName, String password) {
        super(personID, firstName, lastName, address, role, contactNumber, userName, password);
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
