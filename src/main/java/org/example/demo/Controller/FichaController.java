package org.example.demo.Controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import org.example.demo.model.Mascota;
import org.example.demo.Controller.ClinicaNavigator;

public class FichaController {

    @FXML private Label lblNombre;
    @FXML private Label lblEspecie;
    @FXML private Label lblRaza;
    @FXML private Label lblDueno;

    public void setMascota(Mascota mascota) {
        if (mascota == null) return;
        lblNombre.setText("Nombre: " + mascota.getNombre());
        lblEspecie.setText("Especie: " + mascota.getEspecie());
        lblRaza.setText("Raza: " + mascota.get());
        lblDueno.setText("Dueño: " + mascota.getDueno());
    }

    @FXML
    private void onVolver() {
        ClinicaNavigator.irA(ClinicaNavigator.MASCOTAS_VIEW);
    }
}