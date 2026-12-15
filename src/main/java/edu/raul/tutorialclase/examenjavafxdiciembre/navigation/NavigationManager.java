package edu.raul.tutorialclase.examenjavafxdiciembre.navigation;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.BorderPane;

import java.io.IOException;
import java.net.URL;
import java.util.Objects;

public class NavigationManager {
    private final BorderPane layoutPrincipal;

    public NavigationManager(BorderPane layoutPrincipal) {
        this.layoutPrincipal = Objects.requireNonNull(layoutPrincipal);
    }

    public void navegarA(ViewType destino){
        URL ubicacion = NavigationManager.class.getResource(destino.getRutaFXML());

        if (ubicacion == null){
            throw new RuntimeException("No se encontro el archivo: " + destino.getRutaFXML());
        }

        FXMLLoader loader = new FXMLLoader(ubicacion);
        final Parent nuevaVista;

        try {
            nuevaVista = loader.load();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        Object controlador = loader.getController();
        if (controlador instanceof NavigationAware){
            ((NavigationAware) controlador).setNavigationManager(this);
        }

        layoutPrincipal.setCenter(nuevaVista);

    }

}
