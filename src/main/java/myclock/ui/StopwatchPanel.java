package myclock.ui;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.util.Duration;

public class StopwatchPanel extends UiPart<VBox> {

    // ── 1. FXML fields ────────────────────────────────────────────
    @FXML private Label timeLabel;
    @FXML private Button startButton;
    @FXML private Button stopButton;
    @FXML private Button resetButton;

    // ── 2. State ──────────────────────────────────────────────────
    private boolean isRunning = false;
    private Duration elapsedTime = Duration.ZERO;

    // ── 3. Core objects ───────────────────────────────────────────
    private Timeline timeline;

    // ── 4. Constructor ────────────────────────────────────────────
    public StopwatchPanel() {
        super("StopwatchPanel.fxml");
    }

    // ── 5. Called automatically by JavaFX after FXML loads ────────
    @FXML
    public void initialize() {
        setupTimeline();
    }

    private void setButtonState(Button button, boolean show) {
        button.setVisible(show);
        button.setManaged(show);
    }

    // ── 6. FXML handlers ──────────────────────────────────────────
    @FXML
    public void handleOnStart() {
        timeline.play();
        isRunning = true;
        setButtonState(startButton, false);
        setButtonState(stopButton, true);
        setButtonState(resetButton, true);
    }

    @FXML
    public void handleOnStop() {
        timeline.pause();
        isRunning = false;
        setButtonState(startButton, true);
        setButtonState(stopButton, false);
        setButtonState(resetButton, true);
    }

    @FXML
    public void handleOnReset() {
        timeline.stop();
        isRunning = false;
        elapsedTime = Duration.ZERO;
        timeLabel.setText("00:00:00");
        setButtonState(startButton, true);
        setButtonState(stopButton, false);
        setButtonState(resetButton, false);
    }


    // ── 7. Private helpers ────────────────────────────────────────
    private void setupTimeline() {
        timeline = new Timeline(
            new KeyFrame(Duration.seconds(1), e -> tick())
        );
        timeline.setCycleCount(Timeline.INDEFINITE);
    }

    private void tick() {
        elapsedTime = elapsedTime.add(Duration.seconds(1));
        timeLabel.setText(formatTime(elapsedTime));
    }

    private String formatTime(Duration d) {
        int hours   = (int) d.toHours();
        int minutes = (int) d.toMinutes() % 60;
        int seconds = (int) d.toSeconds() % 60;
        return String.format("%02d:%02d:%02d", hours, minutes, seconds);
    }
}