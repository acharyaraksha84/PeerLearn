import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MatchDAO {

    public static class MatchResult {
        public int studentId;
        public String name;
        public int skill;
        public int interest;
        public double score;

        public MatchResult(int id, String n, int s, int i, double score) {
            this.studentId = id;
            this.name = n;
            this.skill = s;
            this.interest = i;
            this.score = score;
        }
    }

    // ---------------------------------------------------------
    // Execute Stored Procedure FindTopMatches
    // ---------------------------------------------------------
    public List<MatchResult> findMatches(int studentId, int subjectId) {
        List<MatchResult> list = new ArrayList<>();

        String sql = "{CALL FindTopMatches(?, ?)}";

        try (Connection conn = DBConnection.getConnection();
             CallableStatement cs = conn.prepareCall(sql)) {

            cs.setInt(1, studentId);
            cs.setInt(2, subjectId);

            ResultSet rs = cs.executeQuery();

            while (rs.next()) {
                list.add(new MatchResult(
                        rs.getInt("candidate_id"),
                        rs.getString("candidate_name"),
                        rs.getInt("candidate_skill"),
                        rs.getInt("candidate_interest"),
                        rs.getDouble("match_score")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
