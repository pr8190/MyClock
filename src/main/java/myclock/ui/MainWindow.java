package myclock.ui;

import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

public class MainWindow extends UiPart<AnchorPane> {
    
        @FXML private TabPane tabPane;

        private StopwatchPanel stopwatchPanel;
        //private TimerPanel timerPanel;

        public MainWindow() {
            // Initialize the panels
            super("MainWindow.fxml");
            stopwatchPanel = new StopwatchPanel();
            //timerPanel = new TimerPanel();
        }

        @FXML
        public void initialize() {
            stopwatchPanel = new StopwatchPanel();

            Tab stopwatchTab = new Tab("Stopwatch", stopwatchPanel.getRoot());

            stopwatchTab.setClosable(false);

            tabPane.getTabs().add(stopwatchTab);

            //tabPane.getTabs().get(1).setContent(timerPanel.getRoot());
        }
}
