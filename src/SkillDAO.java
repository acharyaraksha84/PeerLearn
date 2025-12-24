import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SkillDAO {

    // ---------------------------------------------------------
    // 1. Get all subject names from Subjects table
    // ---------------------------------------------------------
    public List<String> getAllSubjectNames() {
        List<String> list = new ArrayList<>();

        String sql = "SELECT subject_name FROM Subjects ORDER BY subject_name";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(rs.getString("subject_name"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // ---------------------------------------------------------
    // 2. Convert subject name → subject_id
    // ---------------------------------------------------------
    public int getSubjectIdByName(String name) {
        String sql = "SELECT subject_id FROM Subjects WHERE subject_name = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, name);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) return rs.getInt("subject_id");

        } catch (Exception e) {
            e.printStackTrace();
        }

        return -1; // NOT FOUND
    }

    // ---------------------------------------------------------
    // 3. Insert OR Update skill rating (UPSERT)
    // ---------------------------------------------------------
    public boolean upsertSkill(int studentId, int subjectId, int skill, int interest) {

        String checkSql = "SELECT skill_id FROM SkillRatings WHERE student_id = ? AND subject_id = ?";
        String updateSql = "UPDATE SkillRatings SET skill_level=?, interest_level=? WHERE student_id=? AND subject_id=?";
        String insertSql = "INSERT INTO SkillRatings(student_id, subject_id, skill_level, interest_level) VALUES (?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection()) {

            // Check if row exists
            PreparedStatement checkPs = conn.prepareStatement(checkSql);
            checkPs.setInt(1, studentId);
            checkPs.setInt(2, subjectId);

            ResultSet rs = checkPs.executeQuery();

            if (rs.next()) {
                // UPDATE
                PreparedStatement ps = conn.prepareStatement(updateSql);
                ps.setInt(1, skill);
                ps.setInt(2, interest);
                ps.setInt(3, studentId);
                ps.setInt(4, subjectId);
                return ps.executeUpdate() > 0;

            } else {
                // INSERT
                PreparedStatement ps = conn.prepareStatement(insertSql);
                ps.setInt(1, studentId);
                ps.setInt(2, subjectId);
                ps.setInt(3, skill);
                ps.setInt(4, interest);
                return ps.executeUpdate() > 0;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}
