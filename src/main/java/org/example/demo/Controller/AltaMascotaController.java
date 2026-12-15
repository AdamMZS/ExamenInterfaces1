package org.example.demo.Controller;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import org.example.demo.model.Mascota;

import java.time.LocalDate;

public class AltaMascotaController {

    @FXML private TextField txtNombre;
    @FXML private ComboBox<String> cmbEspecie;
    @FXML private DatePicker dpFechaNacimiento;
    @FXML private TextField txtPropietario;
    @FXML private TextField txtTelefono;

    @FXML
    private void initialize() {
        cmbEspecie.getItems().addAll("Perro", "Gato", "Ave", "Conejo", "Otro");
        dpFechaNacimiento.setValue(LocalDate.now());

        txtTelefono.textProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null && !newVal.matches("\\d*")) {
                txtTelefono.setText(newVal.replaceAll("[^\\d]", ""));
            }
        });
    }

    @FXML
    private void onGuardar() {
        String nombre = txtNombre.getText() == null ? "" : txtNombre.getText().trim();
        String especie = cmbEspecie.getValue();
        LocalDate fechaNacimiento = dpFechaNacimiento.getValue();
        String propietario = txtPropietario.getText() == null ? "" : txtPropietario.getText().trim();
        String telefono = txtTelefono.getText() == null ? "" : txtTelefono.getText().trim();
        //Validacion que nos pide en el Alta de mascota, nombre, especia y dueño son obligatorios
        if (nombre.isEmpty() || especie == null || especie.isEmpty() || propietario.isEmpty()) {
            mostrarError("Nombre, especie y propietario son obligatorios.");
            return;
        }
        //tlf solo numerols
        if (!telefono.isEmpty() && !telefono.matches("\\d+")) {
            mostrarError("El teléfono solo admite números.");
            return;
        }

        Mascota nuevaMascota = new Mascota(nombre, especie, fechaNacimiento, propietario, telefono);

        // Si usas MascotaMemoriaDAO, descomenta esta línea:
        // MascotaMemoriaDAO.getInstance().save(nuevaMascota);

        ClinicaNavigator.irA(ClinicaNavigator.MASCOTAS_VIEW);
    }

    @FXML
    private void onCancelar() {
        ClinicaNavigator.irA(ClinicaNavigator.MASCOTAS_VIEW);
    }

    private void mostrarError(String mensaje) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error de validación");
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}