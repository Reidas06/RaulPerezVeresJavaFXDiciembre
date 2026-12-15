package edu.raul.tutorialclase.examenjavafxdiciembre.controllers;

import edu.raul.tutorialclase.examenjavafxdiciembre.navigation.NavigationAware;
import edu.raul.tutorialclase.examenjavafxdiciembre.navigation.NavigationManager;
import edu.raul.tutorialclase.examenjavafxdiciembre.navigation.ViewType;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;

import java.io.IOException;
import java.net.URL;
import java.util.Objects;

public class LoginController implements NavigationAware {
    private NavigationManager navigationManager;

    URL ubicacion = LoginController.class.getResource("/edu/raul/tutorialclase/examenjavafxdiciembre/views/main-layout.fxml");

    FXMLLoader loader = new FXMLLoader(ubicacion);
    BorderPane layoutPrincipal = loader.load();

    public LoginController() throws IOException {
        MainLayoutController controladorMenu = loader.getController();
        controladorMenu.setNavigationManager(navigationManager);
    }


    @Override
    public void setNavigationManager(NavigationManager manager) {
        this.navigationManager = Objects.requireNonNull(manager);
    }


    @FXML
    private TextField txtNombre;

    @FXML
    private TextField txtPassword;

    @FXML
    private Button Acceso;

    @FXML
    private Label mensaje;

    @FXML
    private void comprobarAcceso(){
        if (txtNombre.getText().equals("Raul")){
            if (txtPassword.getText().equals("1234")){
                navigationManager.navegarA(ViewType.VISTA_BIENVENIDA);
                layoutPrincipal;
            } else {
                mensaje.setText("Nombre ou contrasinal incorrecta");
            }
        } else {
            mensaje.setText("Nombre ou contrasinal incorrecta");
        }
    }

}
