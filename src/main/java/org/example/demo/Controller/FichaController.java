package org.example.demo.Controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import org.example.demo.model.Mascota;

import java.time.format.DateTimeFormatter;

public class FichaController {

    public Label lblRaza;
    @FXML
    private Label lblNombre;
    @FXML
    private Label lblEspecie;
    @FXML
    private Label lblFechaNacimiento;
    @FXML
    private Label lblDueno;

    private final DateTimeFormatter formatoFecha = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public void setMascota(Mascota mascota) {
        if (mascota == null) return;

        lblNombre.setText("Nombre: " + mascota.getNombre());
        lblEspecie.setText("Especie: " + mascota.getEspecie());
        lblFechaNacimiento.setText("Nacimiento: " +
                (mascota.getFechaNacimiento() != null ? mascota.getFechaNacimiento().format(formatoFecha) : "-"));
        lblDueno.setText("Dueño: " + mascota.getPropietario());
    }

    @FXML
    private void onVolver() {
        ClinicaNavigator.irA(ClinicaNavigator.MASCOTAS_VIEW);
    }
}