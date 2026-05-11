import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import myclock.ui.MainWindow;

public class Main extends Application {

    public void start(Stage primaryStage) {
        // This method can be used to perform any additional setup after the UI is initialized
        MainWindow mainWindow = new MainWindow();
        Scene scene = new Scene(mainWindow.getRoot());
        primaryStage.setScene(scene);
        primaryStage.setTitle("MyClock");
        primaryStage.show();
    }
}
