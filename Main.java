package application;

import java.sql.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/week10_labwork_semir";
        String user = "root";
        String password = "Test@123"; // change if needed

        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            System.out.println("✅ Connected to Database!");

            String sql = "INSERT INTO employment_applications (full_name, address, contact_number, email, education, gender, date_available, desired_position, desired_salary, authorized_work, relatives_working, explanation) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(sql);

            Scanner input = new Scanner(System.in);

            System.out.print("Enter Full Name: ");
            pstmt.setString(1, input.nextLine());

            System.out.print("Enter Address: ");
            pstmt.setString(2, input.nextLine());

            System.out.print("Enter Contact Number: ");
            pstmt.setString(3, input.nextLine());

            System.out.print("Enter Email: ");
            pstmt.setString(4, input.nextLine());

            System.out.print("Enter Education: ");
            pstmt.setString(5, input.nextLine());

            System.out.print("Enter Gender (Male/Female): ");
            pstmt.setString(6, input.nextLine());

            System.out.print("Enter Date Available (YYYY-MM-DD): ");
            pstmt.setString(7, input.nextLine());

            System.out.print("Enter Desired Position: ");
            pstmt.setString(8, input.nextLine());

            System.out.print("Enter Desired Salary: ");
            pstmt.setString(9, input.nextLine());

            System.out.print("Authorized to work (Yes/No): ");
            pstmt.setString(10, input.nextLine());

            System.out.print("Relatives working here (Yes/No): ");
            pstmt.setString(11, input.nextLine());

            System.out.print("Explanation: ");
            pstmt.setString(12, input.nextLine());

            pstmt.executeUpdate();
            System.out.println("✅ Record inserted successfully!");

            // Verify
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM employment_applications");

            System.out.println("\n--- All Applications ---");
            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + " | " +
                    rs.getString("full_name") + " | " +
                    rs.getString("email") + " | " +
                    rs.getString("desired_position")
                );
            }
            input.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
