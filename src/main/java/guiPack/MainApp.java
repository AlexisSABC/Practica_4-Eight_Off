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
        System.out.println("Iniciando juego logico");

        //Objeto constructor de ventana
        BuildGameMenus builder = new BuildGameMenus();

        Pane root = builder.getPane();
        root.setStyle("-fx-background-color: green;");
        Scene scene = new Scene(root, 1160, 550);
        stage.setTitle("Practica 4 - Eight Off");
        stage.setScene(scene);
        stage.setOnCloseRequest((WindowEvent event) -> {
            Platform.exit(); // Cierra JavaFX
            System.exit(0); // Termina la JVM
        });
        stage.show();
    }
}
