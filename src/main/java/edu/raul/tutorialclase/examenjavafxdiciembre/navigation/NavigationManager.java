package edu.raul.tutorialclase.examenjavafxdiciembre.navigation;

import javafx.scene.layout.BorderPane;

import java.util.Objects;

public class NavigationManager {
    private final BorderPane layoutPrincipal;

    public NavigationManager(BorderPane layoutPrincipal) {
        this.layoutPrincipal = Objects.requireNonNull(layoutPrincipal);
    }

    public void navegarA(ViewType destino){

    }

}
