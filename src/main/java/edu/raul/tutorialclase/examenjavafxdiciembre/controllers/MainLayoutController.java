package edu.raul.tutorialclase.examenjavafxdiciembre.controllers;

import edu.raul.tutorialclase.examenjavafxdiciembre.navigation.NavigationManager;
import edu.raul.tutorialclase.examenjavafxdiciembre.navigation.ViewType;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

import java.util.Objects;

public class MainLayoutController {
    private NavigationManager navigationManager;

    public void setNavigationManager(NavigationManager manager) {
        this.navigationManager = Objects.requireNonNull(manager);
    }

    @FXML
    private void CerarrSesion(){navigationManager.navegarA(ViewType.VISTA_LOGIN);}

    @FXML
    public Button Sesion;

}
