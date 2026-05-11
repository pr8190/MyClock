package myclock.ui;

import java.io.IOException;
import java.net.URL;

import javafx.fxml.FXMLLoader;

public abstract class UiPart<T> {
    
    private static final String FXML_FILE_FOLDER = "/views/";
    private FXMLLoader fxmlLoader = new FXMLLoader();

    public UiPart(String fxmlFileName) {
        // Load the FXML file and set the root
        loadFXML(fxmlFileName);
    }

    public void loadFXML(String fxmlFileName) {
        URL fxmlFileUrl = getClass().getResource(FXML_FILE_FOLDER + fxmlFileName);
        if (fxmlFileUrl == null) {
            throw new IllegalArgumentException("FXML file not found: " + fxmlFileName);
        }
        fxmlLoader.setLocation(fxmlFileUrl);
        fxmlLoader.setController(this);
        try {
            fxmlLoader.load();
        } catch (IOException e) {
            System.out.println("Cause: " + e.getCause());
            throw new RuntimeException("Failed to load FXML file: " + fxmlFileName, e);
        }
    }

    public T getRoot() {
        return fxmlLoader.getRoot();
    }
}
