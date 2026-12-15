package org.example.demo.Controller;

import org.example.demo.model.Mascota;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class FichaController {

    @FXML
    private Label lblNombre;

    @FXML
    private Label lblEspecie;

    @FXML
    private Label lblRaza;

    @FXML
    private Label lblDueno;

    /**
     * Método que recibe la mascota seleccionada desde la tabla principal
     * y rellena los campos de la ficha.
     */
    public void inicializarDatos(Mascota mascota) {
        if (mascota != null) {
            lblNombre.setText("Nombre: " + mascota.getNombre());
            lblEspecie.setText("Especie: " + mascota.getEspecie());
            lblRaza.setText("Raza: " + mascota.getEspecie());
            lblDueno.setText("Dueño: " + mascota.getPropietario());
        }
    }
}