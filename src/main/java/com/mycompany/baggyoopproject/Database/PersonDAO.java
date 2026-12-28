package com.mycompany.baggyoopproject.Database;

import com.mycompany.baggyoopproject.Models.Person;
import com.mycompany.baggyoopproject.Models.Employee;
import com.mycompany.baggyoopproject.Models.Passenger;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * @author navee
 */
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

            statement.setString(1, person.getPersonID());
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

                String[] nameParts = result.getString("name").split(" ", 2);
                String personID = result.getString("personID");
                String role = result.getString("role");
                String firstName = nameParts[0];
                String lastName = nameParts.length > 1 ? nameParts[1] : "";
                String address = result.getString("address");
                String contactNo = result.getString("contactNo");
                String userName = result.getString("username");
                String passwordHash = result.getString("passwordHash");
                Person person;
                if ("Passenger".equalsIgnoreCase(role)) {
                    person = new Passenger(null, personID, null, null, firstName, lastName,
                            address, role, contactNo, userName, passwordHash);
                } else if ("Employee".equalsIgnoreCase(role)) {
                    person = new Employee(null, personID, null, null, firstName, lastName,
                            address, role, contactNo, userName, passwordHash);
                } else {
                    return null;
                }
                person.setAccountStatus(result.getString("accountStatus"));
                return person;
            }
        }
    }
}
