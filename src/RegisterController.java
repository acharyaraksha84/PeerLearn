import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class RegisterController {

    @FXML private TextField nameField, emailField, deptField, yearField;
    @FXML private PasswordField passwordField;
    @FXML private Label statusLabel;

    @FXML
    public void register() {
        try {
            String name = nameField.getText();
            String email = emailField.getText();
            String dept = deptField.getText();
            int year = Integer.parseInt(yearField.getText());
            String password = passwordField.getText();

            boolean ok = new StudentDAO()
                    .registerStudent(name, email, dept, year, password);

            statusLabel.setText(ok ? "Registered Successfully!" : "Failed to register.");
        }
        catch (Exception e) {
            e.printStackTrace();
            statusLabel.setText("Error registering student.");
        }
    }

    @FXML
    public void goLogin() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("views/Login.fxml"));
            Parent root = loader.load();

            Stage stage = (Stage) statusLabel.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Login");
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
