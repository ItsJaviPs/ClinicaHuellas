package cesur.dam.huellas;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.image.Image;

import java.io.IOException;

public class App extends Application {

    private static Scene scene;

    @Override
    public void start(Stage stage) throws IOException {
        scene = new Scene(loadFXML("principal"));
        stage.setTitle("Clínica Huellas");
        stage.getIcons().add(new Image(App.class.getResource("logo.png").toExternalForm()));
        stage.setScene(scene);
        stage.show();
    }

    public static FXMLLoader readFXML(String fxml) {
        return new FXMLLoader(App.class.getResource(fxml + ".fxml"));
    }

    public static Parent loadFXML(String fxml) throws IOException {
        return readFXML(fxml).load();
    }

    public static void main(String[] args) {
        launch();
    }
}