import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import javafx.scene.Scene;

public class DashboardController {
    @FXML private StackPane contentArea;
    private int studentId;

    public void setStudentId(int id) {
        this.studentId = id;
        // load home by default
        showHome();
    }

    private void loadIntoContent(String fxmlPath) {
        try {
            Parent p = FXMLLoader.load(getClass().getResource(fxmlPath));
            contentArea.getChildren().clear();
            contentArea.getChildren().add(p);
            // if controllers need studentId, they can fetch via a static holder or via custom loader pattern
            // We'll use a simple holder approach below when needed.
            if (p.getUserData() == null) {} // no-op
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML public void showHome() { loadIntoContent("/views/HomePage.fxml"); }
    @FXML public void showEditSkills() { loadIntoContent("/views/EditSkills.fxml"); }
    @FXML public void showFindMatches() { loadIntoContent("/views/FindMatches.fxml"); }
    @FXML public void showRequests() { loadIntoContent("/views/RequestsPage.fxml"); }
    @FXML public void showNotifications() { loadIntoContent("/views/NotificationsPage.fxml"); }
    @FXML public void showSessions() { loadIntoContent("/views/StudySessions.fxml"); }

    @FXML
    public void logout() {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/views/Login.fxml"));
            Stage stage = (Stage) contentArea.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Login - PeerLearn");
        } catch (Exception e) { e.printStackTrace(); }
    }

    // optional getter for controllers to read current studentId via DashboardController reference:
    public int getStudentId() { return this.studentId; }
}
