module org.example.demo {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.media;
    requires javafx.swing;

    opens org.example.demo to javafx.fxml;
    opens org.example.demo.Controller to javafx.fxml;
    opens org.example.demo.model to javafx.base;
    opens org.example.demo.launcher to javafx.fxml;

    exports org.example.demo.launcher;
    exports org.example.demo.Controller;
    exports org.example.demo.model;
}