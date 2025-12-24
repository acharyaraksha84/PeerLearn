import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.util.List;

public class StudySessionsController {
    @FXML private ListView<String> sessionsList;
    @FXML private Label statusLabel;
    private StudySessionDAO dao = new StudySessionDAO();

    @FXML public void initialize() { refresh(); }

    @FXML public void refresh() {
        List<String> rows = dao.getSessionsFor(CurrentSession.getStudentId());
        sessionsList.getItems().setAll(rows);
    }

    @FXML public void openSchedule() {
        // Simple scheduling UI can be a dialog; implement later
        statusLabel.setText("Scheduling feature coming soon.");
    }
}
