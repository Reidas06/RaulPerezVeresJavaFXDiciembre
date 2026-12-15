package edu.raul.tutorialclase.examenjavafxdiciembre.controllers;

import edu.raul.tutorialclase.examenjavafxdiciembre.navigation.NavigationAware;
import edu.raul.tutorialclase.examenjavafxdiciembre.navigation.NavigationManager;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;

import java.util.Objects;

public class BienvenidaController implements NavigationAware {
    private NavigationManager navigationManager;

    @Override
    public void setNavigationManager(NavigationManager manager) {
        this.navigationManager = Objects.requireNonNull(manager);
    }

    FXMLLoader loader = new FXMLLoader();

    @FXML
    private Label saludo;

    MainLayoutController controladorSesion =


}
