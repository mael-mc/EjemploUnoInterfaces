package ec.edu.espoch.ejemplounointerfaces;

import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class PrimaryController {

    // Atributos
    @FXML
    private Label lbRespuesta;

    @FXML
    private TextField txtNombre;

    @FXML
    private TextField txtNumUno;

    @FXML
    private TextField txtNumDos;

    @FXML
    private void switchToSecondary() throws IOException {
        App.setRoot("secondary");
    }

    @FXML
    private void mostrarMensaje() throws IOException{
        System.out.println("HOLA JUAN");
    }

    @FXML
    private void mostrarMensajeInterface() throws IOException{
        System.out.println("HOLA JUAN");
    }

    @FXML
    private void obtenerNombre() throws IOException{
        String nombre = txtNombre.getText();
        lbRespuesta.setText("Hola pao 2");
    }

    @FXML
    private void sumar() {
        {
            int numUno = Integer.parseInt(txtNumUno.getText());
            int numDos = Integer.parseInt(txtNumDos.getText());
            String resultado= String.valueOf(numUno+numDos);
            lbRespuesta.setText(resultado);
        }
    }
}
