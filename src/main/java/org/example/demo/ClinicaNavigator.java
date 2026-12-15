package org.example.demo;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;
import java.util.function.Consumer;

public class ClinicaNavigator {

    public static final String PRINCIPAL = "/fxml/PrincipalHuellasView.fxml";
    public static final String ALTA = "/fxml/AltaMascotaView.fxml";
    public static final String FICHA = "/fxml/FichaMascotaView.fxml";

    private static Stage primaryStage;

    public static void init(Stage stage) {
        primaryStage = stage;
        primaryStage.setTitle("Clínica Huellas");
        var iconStream = ClinicaNavigator.class.getResourceAsStream("/images/logo_huellas.png");
        if (iconStream != null) {
            primaryStage.getIcons().add(new Image(iconStream));
        }
    }

    public static void goTo(String fxmlPath) {
        goTo(fxmlPath, null);
    }

    public static <T> void goTo(String fxmlPath, Consumer<T> controllerSetup) {
        try {
            FXMLLoader loader = new FXMLLoader(Objects.requireNonNull(ClinicaNavigator.class.getResource(fxmlPath)));
            Parent root = loader.load();
            T controller = loader.getController();
            if (controllerSetup != null && controller != null) {
                controllerSetup.accept(controller);
            }
            if (primaryStage.getScene() == null) {
                primaryStage.setScene(new Scene(root));
            } else {
                primaryStage.getScene().setRoot(root);
            }
            primaryStage.show();
        } catch (IOException e) {
            throw new RuntimeException("Error navegando a " + fxmlPath, e);
        }
    }
}