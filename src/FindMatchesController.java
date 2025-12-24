import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.collections.FXCollections;

public class FindMatchesController {

    @FXML private ChoiceBox<String> subjectChoice;
    @FXML private ListView<String> matchesList;
    @FXML private Label statusLabel;

    private MatchDAO matchDAO = new MatchDAO();
    private SkillDAO skillDAO = new SkillDAO();

    @FXML
    public void initialize() {
        subjectChoice.setItems(FXCollections.observableArrayList(skillDAO.getAllSubjectNames()));
        if (!subjectChoice.getItems().isEmpty())
            subjectChoice.setValue(subjectChoice.getItems().get(0));
    }

    @FXML
    public void onFind() {
        try {
            int studentId = CurrentSession.getStudentId();
            int subjectId = skillDAO.getSubjectIdByName(subjectChoice.getValue());

            matchesList.getItems().clear();

            // FIXED METHOD NAME + TYPE
            var results = matchDAO.findMatches(studentId, subjectId);

            if (results.isEmpty()) {
                matchesList.getItems().add("❌ No matches found.");
                return;
            }

            for (MatchDAO.MatchResult r : results) {
                String line =
                        r.name + "  | Skill: " + r.skill +
                        " | Interest: " + r.interest +
                        " | Score: " + String.format("%.2f", r.score) +
                        "  [id:" + r.studentId + "]";

                matchesList.getItems().add(line);
            }

        } catch (Exception e) {
            e.printStackTrace();
            statusLabel.setText("Error finding matches.");
        }
    }

    @FXML
    public void sendRequest() {
        try {
            String sel = matchesList.getSelectionModel().getSelectedItem();

            if (sel == null || sel.startsWith("❌")) {
                statusLabel.setText("Select a real match.");
                return;
            }

            // extract id from "[id:NN]"
            int idx = sel.lastIndexOf("[id:");
            if (idx == -1) {
                statusLabel.setText("Invalid selection.");
                return;
            }

            String tail = sel.substring(idx + 4).replace("]", "").trim();
            int receiverId = Integer.parseInt(tail);

            // FIXED METHOD NAME
            boolean ok = new MatchRequestDAO()
                    .sendRequest(CurrentSession.getStudentId(), receiverId, 0.0);

            statusLabel.setText(ok ? "Request sent!" : "Request failed.");

        } catch (Exception e) {
            e.printStackTrace();
            statusLabel.setText("Error sending request.");
        }
    }
}
