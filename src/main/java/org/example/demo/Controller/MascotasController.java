package org.example.demo.Controller;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.transformation.FilteredList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import org.example.demo.dao.MascotaMemoriaDAO;
import org.example.demo.model.Mascota;

import java.time.format.DateTimeFormatter;

public class MascotasController {

    public Label lblAlumno;
    @FXML
    private TextField txtBuscar;

    @FXML
    private Button btnFicha;

    @FXML
    private TableView<Mascota> tablaMascotas;

    @FXML
    private TableColumn<Mascota, String> colNombre;

    @FXML
    private TableColumn<Mascota, String> colEspecie;

    @FXML
    private TableColumn<Mascota, String> colFechaNac;

    @FXML
    private TableColumn<Mascota, String> colDueno;

    @FXML
    private TableColumn<Mascota, String> colTelefono;

    private final MascotaMemoriaDAO dao = MascotaMemoriaDAO.getInstance();
    private final DateTimeFormatter formatoFecha = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private FilteredList<Mascota> listaFiltrada;

    @FXML
    private void initialize() {
        colNombre.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getNombre()));
        colEspecie.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getEspecie()));
        colFechaNac.setCellValueFactory(c -> new SimpleStringProperty(
                c.getValue().getFechaNacimiento() != null
                        ? c.getValue().getFechaNacimiento().format(formatoFecha)
                        : "-"));
        colDueno.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getPropietario()));
        colTelefono.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTelefono()));

        listaFiltrada = new FilteredList<>(dao.findAll(), m -> true);
        tablaMascotas.setItems(listaFiltrada);

        txtBuscar.textProperty().addListener((obs, oldVal, newVal) -> filtrar(newVal));
    }

    private void filtrar(String texto) {
        String filtro = texto == null ? "" : texto.trim().toLowerCase();
        listaFiltrada.setPredicate(m -> filtro.isEmpty()
                || m.getNombre().toLowerCase().contains(filtro)
                || m.getPropietario().toLowerCase().contains(filtro));
    }

    @FXML
    private void onAbrirFicha(ActionEvent event) {
        Mascota seleccionada = tablaMascotas.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            mostrarAviso("Selecciona una mascota de la tabla para ver su ficha.");
            return;
        }
        ClinicaNavigator.irA(ClinicaNavigator.FICHA_VIEW,
                (FichaController ctrl) -> ctrl.setMascota(seleccionada));
    }

    @FXML
    private void onIrAltaMascota(ActionEvent event) {
        ClinicaNavigator.irA(ClinicaNavigator.ALTA_MASCOTA_VIEW);
    }

    private void mostrarAviso(String mensaje) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Aviso");
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
    @FXML
    private void onEliminarMascota() {
        Mascota seleccionada = tablaMascotas.getSelectionModel().getSelectedItem();
        if (seleccionada != null) {
            MascotaMemoriaDAO.getInstance().delete(seleccionada);
        }
    }
}