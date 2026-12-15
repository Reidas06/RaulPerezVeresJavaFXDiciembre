package edu.raul.tutorialclase.examenjavafxdiciembre;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class App extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        URL ubicacion = App.class.getResource("")

        FXMLLoader fxmlLoader = new FXMLLoader
        Scene scene = new Scene(layoutPrincipal, 320, 240);
        stage.setTitle("Portal de Acceso");
        stage.setScene(scene);
        stage.show();
    }
    public static void main(String[] args) {
        Application.launch(App.class, args);
    }
}
