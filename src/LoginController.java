import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class LoginController {

    @FXML private TextField emailField;
    @FXML private PasswordField passwordField;
    @FXML private Label errorLabel;
    @FXML private Button loginButton;

    @FXML
    public void login() {

        String email = emailField.getText().trim();
        String password = passwordField.getText().trim();

        if (email.isEmpty() || password.isEmpty()) {
            errorLabel.setText("Email and password cannot be empty!");
            return;
        }

        StudentDAO dao = new StudentDAO();
        int id = dao.validateLogin(email, password);

        System.out.println("Email from UI = [" + email + "]");
        System.out.println("Password from UI = [" + password + "]");

        if (id != -1) {
            CurrentSession.setStudentId(id);
            loadDashboard();
        } else {
            errorLabel.setText("Invalid email or password!");
        }
    }

    // -------------------------
    // LOAD DASHBOARD
    // -------------------------
    private void loadDashboard() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("views/Dashboard.fxml"));
            Parent root = loader.load();

            Stage stage = (Stage) loginButton.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("PeerLearn Dashboard");
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
            errorLabel.setText("Error loading Dashboard!");
        }
    }

    // -------------------------
    // OPEN REGISTRATION SCREEN
    // -------------------------
    @FXML
    public void openRegister() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("views/Register.fxml"));
            Parent root = loader.load();

            Stage stage = (Stage) loginButton.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Register New Student");
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
            errorLabel.setText("Error opening Registration screen!");
        }
    }
}
