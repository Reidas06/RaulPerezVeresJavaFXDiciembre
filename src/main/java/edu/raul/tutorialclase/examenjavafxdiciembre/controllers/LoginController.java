package edu.raul.tutorialclase.examenjavafxdiciembre.controllers;

import edu.raul.tutorialclase.examenjavafxdiciembre.navigation.NavigationAware;
import edu.raul.tutorialclase.examenjavafxdiciembre.navigation.NavigationManager;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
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
    private void comprobarAcceso(){
        if (txtNombre.getText().equals("Raul")){
            if (txtPassword.getText().equals("1234")){

            }
        }
    }

}
