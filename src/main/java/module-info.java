module org.example.demo {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;
    requires eu.hansolo.tilesfx;
    requires com.almasb.fxgl.all;

    // Permite que JavaFX acceda a la clase principal
    opens org.example.demo to javafx.fxml;


    // Permite que JavaFX acceda a tus controladores (¡Muy importante!)
    opens org.example.demo.controller to javafx.fxml;
}