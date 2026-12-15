package org.example.demo.Controller;

import javafx.fxml.FXML;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TableRow;
import javafx.scene.control.TableView;
import org.example.demo.model.Mascota;

public class MascotasController {

    @FXML
    private TableView<Mascota> tablaMascotas;

    @FXML
    public void initialize() {
        // Creo el menu contextual (clic derecho)
        ContextMenu contextMenu = new ContextMenu();

        MenuItem itemFicha = new MenuItem("Ver Ficha (Ventana 3)");
        MenuItem itemBaja = new MenuItem("Dar de Baja");

        itemFicha.setOnAction(event -> {
            Mascota mascotaSeleccionada = tablaMascotas.getSelectionModel().getSelectedItem();
            if (mascotaSeleccionada != null) {
                abrirFicha(mascotaSeleccionada);
            }
        });
        //alert
        itemBaja.setOnAction(event -> {
            Mascota mascotaSeleccionada = tablaMascotas.getSelectionModel().getSelectedItem();
            if (mascotaSeleccionada != null) {
                mostrarAlertaBaja(mascotaSeleccionada);
            }
        });

        contextMenu.getItems().addAll(itemFicha, itemBaja);

        tablaMascotas.setRowFactory(tv -> {
            TableRow<Mascota> row = new TableRow<>();

            // Clic derecho muestra el menú
            row.contextMenuProperty().bind(
                    javafx.beans.binding.Bindings.when(row.emptyProperty())
                            .then((ContextMenu) null)
                            .otherwise(contextMenu)
            );

            // Opcional: Doble clic para abrir la ficha directamente
            row.setOnMouseClicked(event -> {
                if (event.getClickCount() == 2 && (!row.isEmpty())) {
                    Mascota mascotaSeleccionada = row.getItem();
                    abrirFicha(mascotaSeleccionada);
                }
            });

            return row;
        });
    }

    private void abrirFicha(Mascota mascota) {
        // Lógica para cambiar a la ventana 3 pasando los datos de la mascota aun no la tengo hecha


    }

    private void mostrarAlertaBaja(Mascota mascota) {
        javafx.scene.control.Alert alert = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.CONFIRMATION);
        alert.setTitle("Dar de baja");
        alert.setHeaderText("¿Estás seguro de dar de baja a " + mascota.getNombre() + "?");
        alert.setContentText("Esta acción eliminará el registro del sistema.");

        alert.showAndWait().ifPresent(response -> {
            if (response == javafx.scene.control.ButtonType.OK) {
                // Eliminar de la lista o base de datos
                tablaMascotas.getItems().remove(mascota);
            }
        });
    }
}