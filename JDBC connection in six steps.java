using Statement:-


import java.sql.*;

public class EmployeeInsertStatement {
    public static void main(String[] args) {
        try {
            // Step 1: Load Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Step 2: Create Connection
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/your_db", "root", "password");

            // Step 3: Create Statement
            Statement stmt = con.createStatement();

            // Step 4: Execute Insert
            int result = stmt.executeUpdate(
                "INSERT INTO Employee(emp_id, emp_name, emp_salary) VALUES(101, 'Ravi', 50000)"
            );

            // Step 5: Process Result
            if (result > 0) {
                System.out.println("Record inserted successfully!");
            }

            // Step 6: Close resources
            stmt.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}


Convert to PreparedStatement (PS) CRUD:-

import java.sql.*;

public class EmployeeInsertPS {
    public static void main(String[] args) {
        try {
            // Step 1: Load Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Step 2: Create Connection
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/your_db", "root", "password");

            // Step 3: Create PreparedStatement
            String sql = "INSERT INTO Employee(emp_id, emp_name, emp_salary) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            // Set parameters
            ps.setInt(1, 102); // emp_id
            ps.setString(2, "Sita"); // emp_name
            ps.setDouble(3, 60000); // emp_salary

            // Step 4: Execute Update
            int result = ps.executeUpdate();

            // Step 5: Process Result
            if (result > 0) {
                System.out.println("Record inserted successfully using PreparedStatement!");
            }

            // Step 6: Close resources
            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}





