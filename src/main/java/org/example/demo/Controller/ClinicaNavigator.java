package org.example.demo.Controller;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;
import java.util.function.Consumer;

public class ClinicaNavigator {

    public static final String MASCOTAS_VIEW = "/org/example/demo/mascotas-view.fxml";
    public static final String FICHA_VIEW = "/org/example/demo/ficha-view.fxml";
    public static final String ALTA_MASCOTA_VIEW = "/org/example/demo/alta-mascota-view.fxml";

    private static Stage stagePrincipal;

    public static void inicializar(Stage stage) {
        stagePrincipal = stage;
    }

    public static void irA(String rutaFxml) {
        irA(rutaFxml, null);
    }

    public static <T> void irA(String rutaFxml, Consumer<T> configuradorControlador) {
        try {
            FXMLLoader loader = new FXMLLoader(Objects.requireNonNull(ClinicaNavigator.class.getResource(rutaFxml)));
            Parent root = loader.load();
            T controller = loader.getController();
            if (configuradorControlador != null && controller != null) {
                configuradorControlador.accept(controller);
            }
            if (stagePrincipal.getScene() == null) {
                stagePrincipal.setScene(new Scene(root));
            } else {
                stagePrincipal.getScene().setRoot(root);
            }
            stagePrincipal.show();
        } catch (IOException e) {
            throw new RuntimeException("Error al cargar la vista: " + rutaFxml, e);
        }
    }
}