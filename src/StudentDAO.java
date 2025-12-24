import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class StudentDAO {

    // ------------------------------------------------------
    // 1. Register Student WITH PASSWORD
    // ------------------------------------------------------
    public boolean registerStudent(String name, String email, String dept, int year, String password) {

        String sql = "INSERT INTO Students (name, email, dept, year, password) VALUES (?, ?, ?, ?, ?)";

        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, name.trim());
            ps.setString(2, email.trim());
            ps.setString(3, dept.trim());
            ps.setInt(4, year);
            ps.setString(5, password.trim());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }



    // ------------------------------------------------------
    // 2. Validate Login (email + password)
    // Removes hidden characters from JavaFX fields
    // ------------------------------------------------------
    public int validateLogin(String email, String password) {

        // 🔥 Clean ALL invisible Unicode control characters (zero-width space, etc.)
        String cleanEmail = email.replaceAll("\\p{C}", "").trim();
        String cleanPassword = password.replaceAll("\\p{C}", "").trim();

        // Debug:
        System.out.println("Email from UI = [" + cleanEmail + "]");
        System.out.println("Password from UI = [" + cleanPassword + "]");

        String sql = "SELECT student_id FROM Students WHERE email = ? AND password = ?";

        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, cleanEmail);
            ps.setString(2, cleanPassword);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt("student_id");  // SUCCESS
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return -1;  // FAILED LOGIN
    }

}