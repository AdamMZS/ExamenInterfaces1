package org.example.demo.launcher;

import javafx.application.Application;
import javafx.stage.Stage;
import org.example.demo.Controller.ClinicaNavigator;

public class App extends Application {
    @Override
    public void start(Stage stage) {
        ClinicaNavigator.inicializar(stage);
        ClinicaNavigator.irA(ClinicaNavigator.MASCOTAS_VIEW);
    }

    public static void main(String[] args) {
        launch(args);
    }
}