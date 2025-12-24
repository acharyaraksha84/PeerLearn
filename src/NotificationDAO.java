import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class NotificationDAO {

    public List<String> getNotificationsFor(int studentId) {
        List<String> notifs = new ArrayList<>();

        String sql = "SELECT message, notif_date FROM Notifications " +
                     "WHERE student_id = ? ORDER BY notif_date DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, studentId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                String msg = rs.getString("message");
                String date = rs.getString("notif_date");

                notifs.add("🔔 " + msg + " (" + date + ")");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return notifs;
    }
}
