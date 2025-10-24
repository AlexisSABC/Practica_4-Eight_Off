package guiPack;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;

import java.awt.*;
import java.io.IOException;

public class MainApp extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        //Objeto constructor de ventana
        Pane root = new BuildAllGame().getPane();
        root.setStyle("-fx-background-color: green;");
        Scene scene = new Scene(root, 1160, 550);
        stage.setTitle("Practica 5 - Historial de movimientos");
        stage.setScene(scene);
        stage.setOnCloseRequest((WindowEvent event) -> {
            Platform.exit(); // Cierra JavaFX
            System.exit(0); // Termina la JVM
        });
        stage.show();
    }
}
