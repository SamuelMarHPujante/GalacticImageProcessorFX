package galactic.fx;

import java.io.IOException;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class GalacticApp extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(
                GalacticApp.class.getResource("galactic-view.fxml"));
        stage.setTitle("Galactic Image Processor FX");
        stage.setScene(new Scene(loader.load(), 1000, 680));
        stage.setMinWidth(830);
        stage.setMinHeight(620);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
