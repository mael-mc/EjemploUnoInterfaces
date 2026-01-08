module ec.edu.espoch.ejemplounointerfaces {
    requires javafx.controls;
    requires javafx.fxml;

    opens ec.edu.espoch.ejemplounointerfaces to javafx.fxml;
    exports ec.edu.espoch.ejemplounointerfaces;
}
