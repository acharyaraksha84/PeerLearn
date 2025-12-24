import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;

import java.util.List;

public class RequestsController {
    @FXML private ListView<String> requestsList;
    @FXML private Label statusLabel;

    private MatchRequestDAO dao = new MatchRequestDAO();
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
        List<String> rows = dao.getIncomingRequestsFor(CurrentSession.getStudentId());
        requestsList.getItems().setAll(rows);
    }

    @FXML
    public void acceptSelected() {
        String sel = requestsList.getSelectionModel().getSelectedItem();
        if (sel == null) { statusLabel.setText("Select a request"); return; }
        int reqId = dao.parseRequestId(sel);
        boolean ok = dao.respondToMatchRequest(reqId, "Accepted");
        statusLabel.setText(ok ? "Accepted" : "Failed");
        refresh();
    }

    @FXML
    public void declineSelected() {
        String sel = requestsList.getSelectionModel().getSelectedItem();
        if (sel == null) { statusLabel.setText("Select a request"); return; }
        int reqId = dao.parseRequestId(sel);
        boolean ok = dao.respondToMatchRequest(reqId, "Declined");
        statusLabel.setText(ok ? "Declined" : "Failed");
        refresh();
    }

    public void stopTimer(){ if (refresher!=null) refresher.stop(); }
}
