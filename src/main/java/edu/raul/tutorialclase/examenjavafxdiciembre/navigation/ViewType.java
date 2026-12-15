package edu.raul.tutorialclase.examenjavafxdiciembre.navigation;

public enum ViewType {
    VISTA_BIENVENIDA("bienvenida-view.fxml"),
    VISTA_LOGIN("login-view.fxml");

    private static final String CARPETA_VISTAS = "/edu/raul/tutorialclase/examenjavafxdiciembre/views/";

    private final String archivoFXML;

    ViewType(String archivoFXML) {
        this.archivoFXML = archivoFXML;
    }

    public String getRutaFXML(){return CARPETA_VISTAS + archivoFXML;}

}
