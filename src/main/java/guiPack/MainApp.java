package guiPack;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.io.IOException;

public class MainApp extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        System.out.println("Iniciando juego logico");

        //Objeto constructor de ventana
        BuildGameWindow builder = new BuildGameWindow();

        Pane root = new Pane();
        Scene scene = new Scene(root, 320, 240);
        stage.setTitle("Practica 4 - Eight Off");
        stage.setScene(scene);
        stage.show();
    }
}
