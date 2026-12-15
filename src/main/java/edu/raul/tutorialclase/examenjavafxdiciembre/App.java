package edu.raul.tutorialclase.examenjavafxdiciembre;

import edu.raul.tutorialclase.examenjavafxdiciembre.controllers.MainLayoutController;
import edu.raul.tutorialclase.examenjavafxdiciembre.navigation.NavigationManager;
import edu.raul.tutorialclase.examenjavafxdiciembre.navigation.ViewType;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class App extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        URL ubicacion = App.class.getResource("/edu/raul/tutorialclase/examenjavafxdiciembre/views/main-layout.fxml");

        if (ubicacion == null){
            throw new IOException("No se encontro el archivo main-layout.fxml");
        }

        FXMLLoader loader = new FXMLLoader(ubicacion);
        BorderPane layoutPrincipal = loader.load();

        NavigationManager navigationManager = new NavigationManager(layoutPrincipal);

        MainLayoutController controladorMenu = loader.getController();
        controladorMenu.setNavigationManager(navigationManager);

        navigationManager.navegarA(ViewType.VISTA_LOGIN);

        Scene scene = new Scene(layoutPrincipal, 720, 640);
        stage.setTitle("Portal de Acceso");
        stage.setScene(scene);
        stage.show();
    }
    public static void main(String[] args) {
        Application.launch(App.class, args);
    }
}
