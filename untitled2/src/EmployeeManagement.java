import java.sql.*;

public class EmployeeManagement {
    // Database credentials
    private static final String URL = "jdbc:mysql://localhost:3306/TEST";
    private static final String USER = "root"; // Replace with your username
    private static final String PASS = "root"; // Replace with your password

    public static void main(String[] args) {
        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            // 1. Connect to TEST database
            conn = DriverManager.getConnection(URL, USER, PASS);
            System.out.println("Connected to database successfully!");

            // 2. Insert two employee records
            String insertSQL = "INSERT INTO employee (id, name, department, salary) VALUES (?, ?, ?, ?)";
            pstmt = conn.prepareStatement(insertSQL);

            // Record 1
            pstmt.setInt(1, 101);
            pstmt.setString(2, "Alice");
            pstmt.setString(3, "IT");
            pstmt.setInt(4, 70000);
            pstmt.executeUpdate();

            // Record 2
            pstmt.setInt(1, 102);
            pstmt.setString(2, "Bob");
            pstmt.setString(3, "HR");
            pstmt.setInt(4, 55000);
            pstmt.executeUpdate();
            System.out.println("Records inserted successfully.");

            // 3. Update salary of one employee
            String updateSQL = "UPDATE employee SET salary = ? WHERE id = ?";
            pstmt = conn.prepareStatement(updateSQL);
            pstmt.setInt(1, 75000);
            pstmt.setInt(2, 101);
            pstmt.executeUpdate();
            System.out.println("Salary updated successfully.");

            // 4. Retrieve and display all employees
            String selectSQL = "SELECT * FROM employee";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(selectSQL);

            System.out.println("\n--- Employee List ---");
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id") +
                        ", Name: " + rs.getString("name") +
                        ", Dept: " + rs.getString("department") +
                        ", Salary: " + rs.getInt("salary"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            // 5. Close all connections and statements
            try {
                if (pstmt != null) pstmt.close();
                if (conn != null) conn.close();
                System.out.println("\nConnections closed.");
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
    }
}
