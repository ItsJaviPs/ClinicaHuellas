package cesur.dam.huellas;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Modality;
import javafx.stage.Stage;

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

    public static void abrirModal(Parent root, String titulo) {
        Scene scene = new Scene(root);
        Stage stage = new Stage();
        stage.setTitle(titulo);
        stage.getIcons().add(new Image(App.class.getResource("logo.png").toExternalForm()));
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.setScene(scene);
        stage.showAndWait();
    }

    public static void main(String[] args) {
        launch();
    }
}
