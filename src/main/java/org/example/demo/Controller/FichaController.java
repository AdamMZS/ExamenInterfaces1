package org.example.demo.Controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import org.example.demo.model.Mascota;
import org.example.demo.model.Visita;

import java.time.format.DateTimeFormatter;

public class FichaController {

    @FXML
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

        if (lblNombre != null) {
            lblNombre.setText("Nombre: " + (mascota.getNombre() != null ? mascota.getNombre() : "-"));
        }

        Visita ultimaVisita = null;
        if (mascota.getVisitas() != null && !mascota.getVisitas().isEmpty()) {
            ultimaVisita = mascota.getVisitas().get(mascota.getVisitas().size() - 1);
        }

        if (lblEspecie != null) {
            String motivo = (ultimaVisita != null && ultimaVisita.getMotivo() != null)
                    ? ultimaVisita.getMotivo()
                    : "-";
            lblEspecie.setText("Motivo: " + motivo);
        }

        if (lblFechaNacimiento != null) {
            lblFechaNacimiento.setText("Nacimiento: " +
                    (mascota.getFechaNacimiento() != null ? mascota.getFechaNacimiento().format(formatoFecha) : "-"));
        }

        if (lblDueno != null) {
            String importeTexto = (ultimaVisita != null)
                    ? String.format("%.2f €", ultimaVisita.getImporte())
                    : "-";
            lblDueno.setText("Importe: " + importeTexto);
        }

        if (lblRaza != null) {
            lblRaza.setText("Especie: " + (mascota.getEspecie() != null ? mascota.getEspecie() : "-"));
        }
    }

    @FXML
    private void onVolver() {
        ClinicaNavigator.irA(ClinicaNavigator.MASCOTAS_VIEW);
    }
}