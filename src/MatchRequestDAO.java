import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MatchRequestDAO {

    // FETCH ALL INCOMING REQUESTS FOR A USER
    public List<String> getIncomingRequestsFor(int studentId) {
        List<String> list = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection()) {

            String sql = """
                SELECT mr.request_id, s.name, mr.match_score
                FROM MatchRequests mr
                JOIN Students s ON s.student_id = mr.requester_id
                WHERE mr.receiver_id = ?
                  AND mr.status = 'Pending'
            """;

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, studentId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                int reqId = rs.getInt("request_id");
                String name = rs.getString("name");
                double score = rs.getDouble("match_score");

                list.add(name + " | Score: " + score + "  [req:" + reqId + "]");
            }

            if (list.isEmpty())
                list.add("❌ No incoming requests.");

        } catch (Exception e) {
            e.printStackTrace();
            list.add("❌ Error loading requests.");
        }

        return list;
    }

    // EXTRACT REQUEST ID FROM "[req:NN]"
    public int parseRequestId(String text) {
        try {
            int idx = text.lastIndexOf("[req:");
            if (idx == -1) return -1;
            String num = text.substring(idx + 5).replace("]", "").trim();
            return Integer.parseInt(num);
        } catch (Exception e) {
            return -1;
        }
    }

    // ACCEPT / DECLINE
    public boolean respondToMatchRequest(int requestId, String newStatus) {
        try (Connection conn = DBConnection.getConnection()) {

            String sql = "UPDATE MatchRequests SET status = ? WHERE request_id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, newStatus);
            ps.setInt(2, requestId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // SEND REQUEST
    public boolean sendRequest(int requesterId, int receiverId, double score) {
        try (Connection conn = DBConnection.getConnection()) {

            String sql = """
                INSERT INTO MatchRequests(requester_id, receiver_id, match_score)
                VALUES (?, ?, ?)
            """;

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, requesterId);
            ps.setInt(2, receiverId);
            ps.setDouble(3, score);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}