package guiPack;

import javafx.scene.image.Image;
import java.util.HashMap;

public class BuildGameWindow {
    //Atributos graficos
    private HashMap<String, Image> preloadedCards;
    private HashMap<String, Image> preloadedBases;

    //Inicializar componentes
    public BuildGameWindow(){
        //Inicializar elementos graficos

        //Inicializar precargas
        preloadedCards = new HashMap<>();
        preloadedBases = new HashMap<>();
        preoladResources();
    }

    //Precargar imagenes de cartas, foundations y bases
    private void preoladResources(){
        //Precargar imagenes de cartas
        for(int i = 0; i < 4; i++){
            for(int j = 0; j < 13; j++){
            }
        }

        //Precargar Foundations

        //Precargar bases
    }
}