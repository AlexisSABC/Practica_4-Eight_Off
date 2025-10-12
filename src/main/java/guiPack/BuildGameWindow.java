package guiPack;

import javafx.application.Platform;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import logicPack.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class BuildGameWindow {
    //Elemento logico
    protected EightOffLogic gameLogic;

    //Colecciones de precargas
    private HashMap<String, Image> preloadedCards;
    private HashMap<String, Image> preloadedBases;

    //Elementos graficos
    private ArrayList<ImageView> foundationsView;
    private ArrayList<ImageView> reserveViews;
    private ArrayList<ArrayList<ImageView>> tableauViews;
    protected Pane root;

    //Inicializar componentes
    public BuildGameWindow(){
        //Iniciar elemento logico
        gameLogic = new EightOffLogic();

        //Inicializar precargas
        preloadedCards = new HashMap<>();
        preloadedBases = new HashMap<>();
        preoladResources();

        //Inicializar elementos graficos
        foundationsView = new ArrayList<>();
        reserveViews = new ArrayList<>();
        tableauViews = new ArrayList<>();
        root = new Pane();

        //Inicializar contenedores de Foundation, Reserve y Tableau
        prepareFoundationViews();
        prepareReserveViews();
        prepareTableauViews();

        //Ejecutar hilo de actualizacion de ventana
        updateAllBases();
    }

    //Precargar imagenes de cartas, foundations y bases
    private void preoladResources(){
        //Precargar imagenes de cartas
        for(int i = 1; i <= 4; i++){
            for(int j = 1; j <= 13; j++){
                //Agregar numero
                String buildId = "" + j;
                String path = "file:src/main/images/";

                //Agregar palo
                switch(i){
                    case 1:
                        buildId = buildId + "Trebol";
                        path = path + "Clovers/Trebol_" + j + ".png";
                        break;

                    case 2:
                        buildId = buildId + "Diamante";
                        path = path + "Diamonds/Diamante_" + j + ".png";
                        break;

                    case 3:
                        buildId = buildId + "Corazon";
                        path = path + "Hearths/Corazon_" + j + ".png";
                        break;

                    case 4:
                        buildId = buildId + "Pica";
                        path = path + "Spades/Pica_" + j + ".png";
                        break;
                }

                //Agregar imagen
                preloadedCards.put(buildId, new Image(path));
            }
        }

        //Precargar Foundations
        preloadedBases.put("Pica", new Image("file:src/main/images/More/Base_Spades.png"));
        preloadedBases.put("Corazon", new Image("file:src/main/images/More/Base_Hearths.png"));
        preloadedBases.put("Trebol", new Image("file:src/main/images/More/Base_Clovers.png"));
        preloadedBases.put("Diamante", new Image("file:src/main/images/More/Base_Diamonds.png"));
        preloadedBases.put("Empty", new Image("file:src/main/images/More/General_Bases.png"));
    }

    //Preparar Foundation
    private void prepareFoundationViews(){
        for(int i = 0; i < 4; i++){
            Foundation f = gameLogic.getFoundations().getFoundations().get(i);
            ImageView fView = new ImageBase("a", 70, 10, 10 + (i * 120)).getBaseView();
            root.getChildren().add(fView);
            foundationsView.add(fView);
        }
    }

    //Preparar Reserve
    private void prepareReserveViews(){
        for(int i = 0; i < 8; i++){
            ImageView rView = new ImageBase("a", 70, 120 + (i * 90), 10).getBaseView();
            root.getChildren().add(rView);
            reserveViews.add(rView);
        }
    }

    //Preparar Tableau
    private void prepareTableauViews(){
        //Preparar bases
        for(int i = 0; i < 8; i++){
            ArrayList<ImageView> tabViews = new ArrayList<>();
            for(int j = 0; j < 18; j++){
                ImageView tView = new ImageBase("a", 70, 120 + (i * 90), 130 + (j * 30)).getBaseView();
                root.getChildren().add(tView);
                tabViews.add(tView);
            }
            tableauViews.add(tabViews);
        }
    }

    //Actualizar toda la ventana
    private void updateAllBases(){
        //Crear hilo
        ScheduledExecutorService executer = Executors.newScheduledThreadPool(1);
        Runnable all = new Runnable(){
            @Override
            public void run(){
                Platform.runLater(new Runnable() {
                    @Override
                    public void run() {
                        //Actualizar Fundation
                        for(int i = 0; i < 4; i++){
                            Foundation f = gameLogic.getFoundations().getFoundations().get(i);
                            if(f.size() > 0){
                                foundationsView.get(i).setImage(preloadedCards.get(f.getLastCard().getImageID()));
                            }else{
                                foundationsView.get(i).setImage(preloadedBases.get(f.getSuit()));
                            }
                        }

                        //Actualizar Reserve
                        for(int i = 0; i < 8; i++){
                            Card card = gameLogic.getReserve().getCard(i);
                            if(card != null){
                                reserveViews.get(i).setImage(preloadedCards.get(card.getImageID()));
                            }else{
                                reserveViews.get(i).setImage(preloadedBases.get("Empty"));
                            }
                        }

                        //Actualizar Tableau
                        for(int i = 0; i < 8; i++){
                            Tableau t = gameLogic.getTableaus().getTableau(i);
                            if(t.size() > 0){
                                for(int j = 0; j < 13; j++){
                                    if(j < t.size()){
                                        tableauViews.get(i).get(j).setImage(preloadedCards.get(t.getCard(j).getImageID()));
                                    }else{
                                        tableauViews.get(i).get(j).setImage(null);
                                    }
                                }
                            }else{
                                for(int j = 0; j < 13; j++){
                                    if(j == 0){
                                        tableauViews.get(i).get(j).setImage(preloadedBases.get("Empty"));
                                    }else{
                                        tableauViews.get(i).get(j).setImage(null);
                                    }
                                }
                            }
                        }
                    }
                });

                //Seguir flujo de tiempo
                executer.schedule(this, (int) 100, TimeUnit.MILLISECONDS);
            }
        };
        executer.schedule(all, 0, TimeUnit.SECONDS);
    }

    //Devolver Pane
    public Pane getPane(){
        return root;
    }
}