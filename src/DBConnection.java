import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    private static Connection conn;

    public static Connection getConnection() {
        try {
            if (conn == null || conn.isClosed()) {

                String url = "jdbc:mysql://localhost:3306/peerlearn";
                String user = "root";          // OR your DB user
                String pass = "84_raksha_2005"; // CHANGE THIS

                conn = DriverManager.getConnection(url, user, pass);
                System.out.println("Connected to MySQL!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return conn;
    }
}
