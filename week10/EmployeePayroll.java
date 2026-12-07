import java.sql.*;
import java.util.Scanner;
public class EmployeePayroll {
    static final String URL = "jdbc:mysql://localhost:3306/employee_db";
    static final String USER = "Harshad";
    static final String PASSWORD = "root";

    public static void main(String[] args) {
        try {
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
            Scanner sc = new Scanner(System.in);

            PreparedStatement ps = con.prepareStatement(
                "CREATE TABLE IF NOT EXISTS employee (" +
                "emp_id INT PRIMARY KEY AUTO_INCREMENT, " +
                "emp_name VARCHAR(50), designation VARCHAR(50), " +
                "salary DECIMAL(10,2), department VARCHAR(50))");
            ps.executeUpdate();

            int choice;
            do {
                System.out.println("\n1. Insert 5 Employees");
                System.out.println("2. Display Salary > 50000");
                System.out.println("3. Increase IT Salary by 10%");
                System.out.println("4. Delete Employees Without Department");
                System.out.println("5. Display All Employees");
                System.out.println("6. Exit");
                System.out.print("Enter choice: ");
                choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        ps = con.prepareStatement(
                            "INSERT INTO employee(emp_name,designation,salary,department) VALUES(?,?,?,?)");

                        String[][] e = {
                            {"Arun", "Manager", "75000", "HR"},
                            {"Priya", "Engineer", "55000", "IT"},
                            {"Kumar", "Analyst", "50000", "Finance"},
                            {"Anita", "Technician", "40000", "Operations"},
                            {"Ravi", "Developer", "60000", null}
                        };

                        for (String[] x : e) {
                            ps.setString(1, x[0]);
                            ps.setString(2, x[1]);
                            ps.setDouble(3, Double.parseDouble(x[2]));

                            if (x[3] == null)
                                ps.setNull(4, Types.VARCHAR);
                            else
                                ps.setString(4, x[3]);

                            ps.executeUpdate();
                        }

                        System.out.println("5 records inserted.");
                        break;

                    case 2:
                        ps = con.prepareStatement(
                            "SELECT * FROM employee WHERE salary > ?");
                        ps.setDouble(1, 50000);
                        ResultSet rs = ps.executeQuery();

                        while (rs.next())
                            System.out.printf("%-5d %-12s %-15s %-10.2f %-15s%n",
                                rs.getInt(1), rs.getString(2), rs.getString(3),
                                rs.getDouble(4), rs.getString(5));
                        break;

                    case 3:
                        ps = con.prepareStatement(
                            "UPDATE employee SET salary=salary*? WHERE department=?");
                        ps.setDouble(1, 1.10);
                        ps.setString(2, "IT");
                        System.out.println("Updated employees: " + ps.executeUpdate());
                        break;

                    case 4:
                        ps = con.prepareStatement(
                            "DELETE FROM employee WHERE department IS NULL");
                        System.out.println("Deleted employees: " + ps.executeUpdate());
                        break;

                    case 5:
                        ps = con.prepareStatement("SELECT * FROM employee");
                        rs = ps.executeQuery();

                        while (rs.next())
                            System.out.printf("%-5d %-12s %-15s %-10.2f %-15s%n",
                                rs.getInt(1), rs.getString(2), rs.getString(3),
                                rs.getDouble(4), rs.getString(5));
                        break;

                    case 6:
                        System.out.println("Exiting...");
                        break;

                    default:
                        System.out.println("Invalid choice.");
                }
            } while (choice != 6);

            con.close();
            sc.close();

        } catch (SQLException ex) {
            System.out.println("Database error: " + ex.getMessage());
        }
    }
}