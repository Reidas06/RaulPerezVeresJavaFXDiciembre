package edu.raul.tutorialclase.examenjavafxdiciembre.controllers;

import edu.raul.tutorialclase.examenjavafxdiciembre.navigation.NavigationManager;

import java.util.Objects;

public class MainLayoutController {
    private NavigationManager navigationManager;

    public MainLayoutController(NavigationManager manager) {
        this.navigationManager = Objects.requireNonNull(manager);
    }
}
