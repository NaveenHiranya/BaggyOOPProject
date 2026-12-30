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

    public java.util.List<Employee> findAll() throws SQLException {
        String sql = """
        SELECT e.employeeID, e.personID, e.shift, r.roleName, p.name, p.address,
               p.contactNo, p.username, p.role
        FROM Employee e
        JOIN Role r ON r.roleID = e.roleID
        JOIN Person p ON p.personID = e.personID
        ORDER BY p.name, e.employeeID
        """;
        java.util.List<Employee> employees = new java.util.ArrayList<>();
        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet result = statement.executeQuery()) {
            while (result.next()) {
                String fullName = result.getString("name");
                String[] nameParts = fullName == null ? new String[]{"", ""} : fullName.split(" ", 2);
                employees.add(new Employee(
                        result.getString("employeeID"),
                        result.getString("personID"),
                        result.getString("roleName"),
                        result.getString("shift"),
                        nameParts[0],
                        nameParts.length > 1 ? nameParts[1] : "",
                        result.getString("address"),
                        result.getString("role"),
                        result.getString("contactNo"),
                        result.getString("username"),
                        null
                ));
            }
        }
        return employees;
    }

}
