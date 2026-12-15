module edu.raul.tutorialclase.examenjavafxdiciembre {
    requires javafx.controls;
    requires javafx.fxml;


    opens edu.raul.tutorialclase.examenjavafxdiciembre to javafx.fxml;
    exports edu.raul.tutorialclase.examenjavafxdiciembre;
}