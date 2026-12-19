/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.baggyoopproject.Database;

import com.mycompany.baggyoopproject.Models.Person;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PersonDAO {

    public void storePerson(Person person, String passwordHash)
            throws SQLException {

        String sql = """
            INSERT INTO Person
                (personID, username, passwordHash, name, address,
                 contactNo, accountStatus,role)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?)
            """;

        try (Connection connection = DatabaseConnection.getConnection(); PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, person.getPassengerID());
            statement.setString(2, person.getUserName());
            statement.setString(3, passwordHash);
            statement.setString(4, person.GetName());
            statement.setString(5, person.getAddress());
            statement.setString(6, person.getContactNumber());
            statement.setString(7, person.getAccountStatus());
            statement.setString(8, person.getRole());

            statement.executeUpdate();
        }
    }

    public boolean loginExists(String username, String password)
            throws SQLException {

        String sql = """
        SELECT 1
        FROM Person
        WHERE username = ?
          AND passwordHash = ?
        LIMIT 1
        """;

        try (Connection connection = DatabaseConnection.getConnection(); PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, username);
            statement.setString(2, password);

            try (ResultSet result = statement.executeQuery()) {
                return result.next(); // true if a matching row exists
            }
        }

    }

    public Person findPersonForLogin(String username, String password)
            throws SQLException {

        String sql = """
        SELECT personID, username, passwordHash, name,
               address, contactNo, accountStatus, role
        FROM Person
        WHERE username = ?
          AND passwordHash = ?
        LIMIT 1
        """;

        try (Connection connection = DatabaseConnection.getConnection(); PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, username);
            statement.setString(2, password);

            try (ResultSet result = statement.executeQuery()) {
                if (!result.next()) {
                    return null;
                }

                Person person = new Person();
                person.setPassengerID(result.getString("personID"));
                person.setUserName(result.getString("username"));
                person.setPassword(result.getString("passwordHash"));
                person.setAddress(result.getString("address"));
                person.setContactNumber(result.getString("contactNo"));
                person.setAccountStatus(result.getString("accountStatus"));
                person.setRole(result.getString("role"));

                String[] nameParts = result.getString("name").split(" ", 2);
                person.setFirstName(nameParts[0]);
                person.setLastName(nameParts.length > 1 ? nameParts[1] : "");

                return person;
            }
        }
    }
}
