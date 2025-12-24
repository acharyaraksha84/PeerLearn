import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;
import java.util.List;

public class NotificationsController {
    @FXML private ListView<String> notifList;
    private NotificationDAO dao = new NotificationDAO();
    private Timeline refresher;

    @FXML
    public void initialize() {
        refresh();
        refresher = new Timeline(new KeyFrame(Duration.seconds(3), ev -> refresh()));
        refresher.setCycleCount(Timeline.INDEFINITE);
        refresher.play();
    }

    @FXML
    public void refresh() {
        List<String> items = dao.getNotificationsFor(CurrentSession.getStudentId());
        notifList.getItems().setAll(items);
    }

    public void stopTimer(){ if (refresher!=null) refresher.stop(); }
}
