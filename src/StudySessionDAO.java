import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudySessionDAO {

    // ---------------------------------------------------------
    // Get all study sessions for a given student
    // ---------------------------------------------------------
    public List<String> getSessionsFor(int studentId) {
        List<String> list = new ArrayList<>();

        String sql =
            "SELECT ss.session_id, " +
            "       s1.name AS student1, " +
            "       s2.name AS student2, " +
            "       subj.subject_name, " +
            "       ss.session_date, " +
            "       ss.feedback_score " +
            "FROM StudySessions ss " +
            "JOIN Students s1 ON ss.student1_id = s1.student_id " +
            "JOIN Students s2 ON ss.student2_id = s2.student_id " +
            "JOIN Subjects subj ON ss.subject_id = subj.subject_id " +
            "WHERE ss.student1_id = ? OR ss.student2_id = ? " +
            "ORDER BY ss.session_date DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, studentId);
            ps.setInt(2, studentId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                String line =
                    "Session #" + rs.getInt("session_id") +
                    " | With: " + getPartnerName(studentId, rs.getString("student1"), rs.getString("student2")) +
                    " | Subject: " + rs.getString("subject_name") +
                    " | Date: " + rs.getDate("session_date") +
                    " | Feedback: " + (rs.getObject("feedback_score") == null ? "N/A" : rs.getDouble("feedback_score"));

                list.add(line);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // Helper function — show OTHER student's name
    private String getPartnerName(int loggedUserId, String s1, String s2) {
        return s1.equals(s2) ? s1 : ( // both names same? unlikely
                loggedUserId ==  Integer.parseInt(s1) ? s2 : s1
        );
    }
}
