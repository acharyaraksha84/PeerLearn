import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.collections.FXCollections;

public class EditSkillsController {
    @FXML private ChoiceBox<String> subjectChoice;
    @FXML private Slider skillSlider, interestSlider;
    @FXML private Label statusLabel;

    private SkillDAO skillDAO = new SkillDAO();

    @FXML
    public void initialize() {
        // load subjects (simple names). Replace with actual Subject objects if you prefer.
        subjectChoice.setItems(FXCollections.observableArrayList(skillDAO.getAllSubjectNames()));
        if (!subjectChoice.getItems().isEmpty()) subjectChoice.setValue(subjectChoice.getItems().get(0));
    }

    @FXML
    public void saveSkill() {
        try {
            String subject = subjectChoice.getValue();
            int subjectId = skillDAO.getSubjectIdByName(subject);
            int skill = (int)Math.round(skillSlider.getValue());
            int interest = (int)Math.round(interestSlider.getValue());

            boolean ok = skillDAO.upsertSkill(CurrentSession.getStudentId(), subjectId, skill, interest);
            statusLabel.setText(ok ? "Saved." : "Save failed.");
        } catch (Exception e) {
            e.printStackTrace();
            statusLabel.setText("Error saving.");
        }
    }
}
