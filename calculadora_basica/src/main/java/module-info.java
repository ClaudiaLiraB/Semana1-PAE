module ni.edu.uam.calculadora_basica {
    requires javafx.controls;
    requires javafx.fxml;


    opens ni.edu.uam.calculadora_basica to javafx.fxml;
    exports ni.edu.uam.calculadora_basica;
}