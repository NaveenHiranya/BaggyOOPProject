/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.baggyoopproject.Database;

/**
 *
 * @author navee
 */
import com.mycompany.baggyoopproject.Models.Employee;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class EmployeeDAO {

    public String generateEmployeeID() throws SQLException {
        String sql = """
            SELECT employeeID
            FROM Employee
            WHERE employeeID LIKE 'E%'
            ORDER BY CAST(SUBSTRING(employeeID, 2) AS UNSIGNED) DESC
            LIMIT 1
            """;

        try (Connection connection = DatabaseConnection.getConnection(); PreparedStatement statement = connection.prepareStatement(sql); ResultSet result = statement.executeQuery()) {

            if (result.next()) {
                String lastID = result.getString("employeeID");
                int number = Integer.parseInt(lastID.substring(1));
                return String.format("E%03d", number + 1);
            }

            return "E001";
        }
    }

    public boolean saveEmployee(Employee employee) throws SQLException {
        String roleSql = "SELECT roleID FROM Role WHERE roleName = ?";

        try (Connection connection = DatabaseConnection.getConnection(); PreparedStatement roleStatement
                = connection.prepareStatement(roleSql)) {

            roleStatement.setString(1, employee.getRoleName());

            try (ResultSet roleResult = roleStatement.executeQuery()) {
                if (!roleResult.next()) {
                    throw new SQLException(
                            "Role not found: " + employee.getRoleName()
                    );
                }

                String roleID = roleResult.getString("roleID");
                String insertSql = """
                    INSERT INTO Employee
                        (employeeID, personID, roleID, shift)
                    VALUES (?, ?, ?, ?)
                    """;

                try (PreparedStatement insertStatement
                        = connection.prepareStatement(insertSql)) {
                    insertStatement.setString(1, employee.getEmployeeID());
                    insertStatement.setString(2, employee.getPersonID());
                    insertStatement.setString(3, roleID);
                    insertStatement.setString(4, employee.getShift());

                    return insertStatement.executeUpdate() > 0;
                }
            }
        }
    }

    public Employee findByPersonID(String personID) throws SQLException {
        String sql = """
        SELECT e.employeeID, e.personID, e.shift, r.roleName
        FROM Employee e
        JOIN Role r ON e.roleID = r.roleID
        WHERE e.personID = ?
        """;

        try (Connection connection = DatabaseConnection.getConnection(); PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, personID);

            try (ResultSet result = statement.executeQuery()) {
                if (!result.next()) {
                    return null;
                }

                return new Employee(
                        result.getString("employeeID"),
                        result.getString("personID"),
                        result.getString("roleName"),
                        result.getString("shift")
                );
            }
        }
    }

}
