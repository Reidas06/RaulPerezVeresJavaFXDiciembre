package edu.raul.tutorialclase.examenjavafxdiciembre.controllers;

import edu.raul.tutorialclase.examenjavafxdiciembre.navigation.NavigationAware;
import edu.raul.tutorialclase.examenjavafxdiciembre.navigation.NavigationManager;
import edu.raul.tutorialclase.examenjavafxdiciembre.navigation.ViewType;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.util.Objects;

public class LoginController implements NavigationAware {
    private NavigationManager navigationManager;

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
            } else {
                mensaje.setText("Nombre ou contrasinal incorrecta");
            }
        } else {
            mensaje.setText("Nombre ou contrasinal incorrecta");
        }
    }

}
