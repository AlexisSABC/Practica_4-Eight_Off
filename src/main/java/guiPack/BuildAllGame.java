package guiPack;

import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

import java.util.ArrayList;

public class BuildAllGame extends BuildGameWindow {
    //Atributos graficos
    private Label mainLabel;
    private Button moveButton;
    private Button hintButton;
    private Button undoButton;
    private Button recordButton;

    private Label actionsLabel;
    private Button actionAButton;
    private Button actionBButton;
    private Button actionCButton;
    private Button actionDButton;
    private Button actionEButton;
    private Button actionCancelButton;

    private Label bTableausLabel;
    private Label bTOriginLabel;
    private ComboBox<Integer> bTOriginBox;
    private Label bTDestinyLabel;
    private ComboBox<Integer> bTDestinyBox;
    private Button bTConfirmButton;

    private Label tabRevLabel;
    private Label tabRevOriginLabel;
    private ComboBox<Integer> tabRevOriginBox;
    private Label tabRevDestinyLabel;
    private ComboBox<Integer> tabRevDestinyBox;
    private Button tabRevConfirmButton;

    private Label revTabLabel;
    private Label revTabOriginLabel;
    private ComboBox<Integer> revTabOriginBox;
    private Label revTabDestinyLabel;
    private ComboBox<Integer> revTabDestinyBox;
    private Button revTabConfirmButton;

    private Label tabFoundLabel;
    private Label tabFoundOriginLabel;
    private ComboBox<Integer> tabFoundOriginBox;
    private Button tabFoundConfirmButton;

    private Label resvFoundLabel;
    private Label resvFoundOriginLabel;
    private ComboBox<Integer> resvFoundOriginBox;
    private Button resvFoundConfirmButton;

    private Button upButton;
    private Button downButton;
    private ArrayList<Button> recordOptions;
    private Button setButton;
    private Button cancelButton;

    //Contador y controles de historial seleccionado
    private int selectedCounter;
    private int historyCounter;
    private boolean isUndoing;
    private boolean isRedoing;
    private boolean lightFirstTag;
    private boolean startRedo;
    private boolean firstActionUnmaked;

    //Constantes de estilo
    private final String SelectedStyle = "-fx-background-color: rgba(255,255,255);"
            + "-fx-border-color: blue;"
            + "-fx-border-width: 6px;";

    private final String NormalStyle = "-fx-background-color: rgba(255,255,255);"
            + "-fx-border-color: black;"
            + "-fx-border-width: 6px;";

    //Inicializar clase padre e hija
    public BuildAllGame() {
        //Clase padre
        super();

        //Colecciones
        recordOptions = new ArrayList<>();
        selectedCounter = 0;
        historyCounter = 0;
        isRedoing = false;
        isUndoing = false;
        lightFirstTag = true;
        startRedo = false;
        firstActionUnmaked = false;

        //Inicializar menus
        buildMainMenu();
        buildMovesMenu();
        buildBetweenTableaus();
        buildTabToReserve();
        buildReserveToTab();
        buildTabToFound();
        buildResvToFound();
        buildRecordMenu();
    }

    //Ventana menu principal
    private void buildMainMenu(){
        //Crear botones
        mainLabel = new LabelBase(280, 40, 850, 60).getLabel();
        mainLabel.setText("Opciones");

        moveButton = new ButtonBase(280, 40, 850, 130).getButton();
        moveButton.setText("Mover cartas");

        hintButton = new ButtonBase(280, 40, 850, 200).getButton();
        hintButton.setText("Pista");

        undoButton = new ButtonBase(280, 40, 850, 270).getButton();
        undoButton.setText("Deshacer");

        recordButton = new ButtonBase(280, 40, 850, 340).getButton();
        recordButton.setText("Historial");

        root.getChildren().add(mainLabel);
        root.getChildren().addAll(moveButton, hintButton, undoButton, recordButton);

        //Determinar eventos
        moveButton.setOnAction(e -> {
            showMovesMenu();
            hideMainMenu();
        });

        hintButton.setOnAction(e -> {
            showHint(gameLogic.giveHint());
        });

        undoButton.setOnAction(e -> {
            gameLogic.undoLastAction();
            updateVisualFoundation();
            updateVisualTableau();
            updateVisualReserve();
        });

        recordButton.setOnAction(e -> {
            hideMainMenu();
            isUndoing = false;
            isRedoing = true;
            lightFirstTag = true;
            startRedo = false;

            updateRecordList();
            showRecordMenu();
            for(int i = 0; i < 4; i++){
                recordOptions.get(i).setStyle(NormalStyle);
            }
        });
    }

    //Ocultar menu principal
    private void hideMainMenu(){
        mainLabel.setVisible(false);
        moveButton.setVisible(false);
        hintButton.setVisible(false);
        undoButton.setVisible(false);
        recordButton.setVisible(false);
    }

    //Mostrar menu principal
    private void showMainMenu(){
        mainLabel.setVisible(true);
        moveButton.setVisible(true);
        hintButton.setVisible(true);
        undoButton.setVisible(true);
        recordButton.setVisible(true);
    }

    //Construir elementos de historial
    private void buildRecordMenu(){
        upButton = new ButtonBase(12, 100, 1075, 50).getButton();
        upButton.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        upButton.setText("🔺\n🔺");
        upButton.setVisible(false);

        downButton = new ButtonBase(12, 100, 1075, 180).getButton();
        downButton.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        downButton.setText("🔻\n🔻");
        downButton.setVisible(false);

        setButton = new ButtonBase(280, 40, 850, 320).getButton();
        setButton.setText("Actualizar");
        setButton.setVisible(false);

        cancelButton = new ButtonBase(280, 40, 850, 380).getButton();
        cancelButton.setText("Cancelar");
        cancelButton.setVisible(false);

        //Etiquetas
        for(int i = 0; i < 4; i++){
            Button view = new ButtonBase(220, 50, 850, 50 + (i * 60)).getButton();
            view.setFont(Font.font("Arial", FontWeight.BOLD, 16));
            view.setText("Vacio");
            view.setVisible(false);

            root.getChildren().add(view);
            recordOptions.add(view);
        }
        recordOptions.get(0).setStyle(SelectedStyle);

        upButton.setOnAction(e -> {
            upButton.setVisible(true);
            downButton.setVisible(true);
            boolean update = false;

            if(isRedoing == false){
                update = true;
                isRedoing = true;
                isUndoing = false;
            }else{
                if((historyCounter + 1) <= (gameLogic.getRecord().size() - 1)){
                    historyCounter++;
                    update = true;

                    if((selectedCounter - 1) >= 0){
                        recordOptions.get(selectedCounter).setStyle(NormalStyle);
                        selectedCounter--;
                        recordOptions.get(selectedCounter).setStyle(SelectedStyle);
                    }else{
                        riseInRecords();
                    }
                }
            }

            if(historyCounter == (gameLogic.getRecord().size() - 1)){
                upButton.setVisible(false);
                downButton.setVisible(true);
                firstActionUnmaked = true;
            }else{
                firstActionUnmaked = false;
            }

            if((historyCounter == (gameLogic.getRecord().size() - 1)) && (firstActionUnmaked = true)){
                setButton.setVisible(false);
            }

            if(update){
                //Actualizar tablero
                gameLogic.redoRecordAction(historyCounter);
                updateVisualFoundation();
                updateVisualTableau();
                updateVisualReserve();
            }
        });

        downButton.setOnAction(e -> {
            upButton.setVisible(true);
            setButton.setVisible(true);
            startRedo = true;
            firstActionUnmaked = false;

            boolean update = false;
            if(isUndoing == false){
                update = true;
                isUndoing = true;
                isRedoing = false;
                if(lightFirstTag){
                    recordOptions.get(0).setStyle(SelectedStyle);
                }
                lightFirstTag = false;

            }else{
                if((historyCounter - 1) >= 0){
                    historyCounter--;
                    update = true;
                }

                if((selectedCounter + 1) <= (gameLogic.getRecord().size() - 1)){
                    if((selectedCounter + 1) < 4){
                        recordOptions.get(selectedCounter).setStyle(NormalStyle);
                        selectedCounter++;
                        recordOptions.get(selectedCounter).setStyle(SelectedStyle);
                    }else{
                        lowerInRecords();
                    }
                }
            }

            if(historyCounter == 0){
                upButton.setVisible(true);
                downButton.setVisible(false);
            }

            if(update){
                //Actualizar tablero
                gameLogic.undoRecordAction(historyCounter);
                updateVisualFoundation();
                updateVisualTableau();
                updateVisualReserve();
            }
        });

        setButton.setOnAction(e -> {
            hideRecordMenu();
            showMainMenu();

            //Establecer nuevo estado de juego
            gameLogic.setGameStatus(historyCounter);
        });

        cancelButton.setOnAction(e -> {
            hideRecordMenu();
            showMainMenu();

            //Deshacer acciones
            if(gameLogic.getRecord().size() > 0){
                if(startRedo){
                    if(firstActionUnmaked == false){
                        for(int i = historyCounter; i < gameLogic.getRecord().size(); i++){
                            gameLogic.redoRecordAction(i);
                        }
                        updateVisualFoundation();
                        updateVisualTableau();
                        updateVisualReserve();
                    }
                }
            }
        });

        root.getChildren().addAll(upButton, downButton, setButton, cancelButton);
    }

    //Mostrar menu de historial
    private void showRecordMenu(){
        if(gameLogic.getRecord().size() > 0){
            downButton.setVisible(true);
        }

        cancelButton.setVisible(true);
        for(int i = 0; i < 4; i++){
            recordOptions.get(i).setVisible(true);
        }
    }

    //Ocultar menu de historial
    private void hideRecordMenu(){
        upButton.setVisible(false);
        downButton.setVisible(false);
        setButton.setVisible(false);
        cancelButton.setVisible(false);
        for(int i = 0; i < 4; i++){
            recordOptions.get(i).setVisible(false);
        }
    }

    //Ventana de menu de movimientos
    private void buildMovesMenu(){
        //Crear botones
        actionsLabel = new LabelBase(280, 40, 850, 60).getLabel();
        actionsLabel.setText("Movimientos");
        actionsLabel.setVisible(false);

        actionAButton = new ButtonBase(280, 40, 850, 130).getButton();
        actionAButton.setText("Tableau > Tableau");
        actionAButton.setVisible(false);

        actionBButton = new ButtonBase(280, 40, 850, 200).getButton();
        actionBButton.setText("Tableau > Reserve");
        actionBButton.setVisible(false);

        actionCButton = new ButtonBase(280, 40, 850, 270).getButton();
        actionCButton.setText("Reserve > Tableau");
        actionCButton.setVisible(false);

        actionDButton = new ButtonBase(280, 40, 850, 340).getButton();
        actionDButton.setText("Tableau > Foundation");
        actionDButton.setVisible(false);

        actionEButton = new ButtonBase(280, 40, 850, 410).getButton();
        actionEButton.setText("Reserve > Foundation");
        actionEButton.setVisible(false);

        actionCancelButton = new ButtonBase(280, 40, 850, 480).getButton();
        actionCancelButton.setText("Cancelar");
        actionCancelButton.setVisible(false);

        root.getChildren().add(actionsLabel);
        root.getChildren().addAll(actionAButton, actionBButton, actionCButton, actionDButton, actionEButton, actionCancelButton);

        //Asignar eventos
        actionAButton.setOnAction(e -> {
            hideMovesMenu();
            showBetweenTabs();
        });

        actionBButton.setOnAction(e -> {
            hideMovesMenu();
            showTabToReserve();
        });

        actionCButton.setOnAction(e -> {
            hideMovesMenu();
            showReserveToTab();
        });

        actionDButton.setOnAction(e -> {
            hideMovesMenu();
            showTabToFound();
        });

        actionEButton.setOnAction(e -> {
            hideMovesMenu();
            showResvToFound();
        });

        actionCancelButton.setOnAction(e -> {
            hideMovesMenu();
            showMainMenu();
        });
    }

    //Ocultar menu principal
    private void hideMovesMenu(){
        actionsLabel.setVisible(false);
        actionAButton.setVisible(false);
        actionBButton.setVisible(false);
        actionCButton.setVisible(false);
        actionDButton.setVisible(false);
        actionEButton.setVisible(false);
        actionCancelButton.setVisible(false);
    }

    //Mostrar menu principal
    private void showMovesMenu(){
        actionsLabel.setVisible(true);
        actionAButton.setVisible(true);
        actionBButton.setVisible(true);
        actionCButton.setVisible(true);
        actionDButton.setVisible(true);
        actionEButton.setVisible(true);
        actionCancelButton.setVisible(true);
    }

    //Construir componentes de evento "Tableau to Tableau"
    private void buildBetweenTableaus(){
        //Preparar componentes
        bTableausLabel = new LabelBase(280, 40, 850, 60).getLabel();
        bTableausLabel.setText("Tableau > Tableau");
        bTableausLabel.setVisible(false);

        bTOriginLabel = new LabelBase(280, 40, 850, 130).getLabel();
        bTOriginLabel.setText("Tableau origen");
        bTOriginLabel.setVisible(false);

        bTOriginBox = new ComboBoxBase(950, 170).getBox();
        bTOriginBox.getItems().addAll(1, 2, 3, 4, 5, 6, 7, 8);
        bTOriginBox.setValue(1);
        bTOriginBox.setVisible(false);

        bTDestinyLabel = new LabelBase(280, 40, 850, 240).getLabel();
        bTDestinyLabel.setText("Tableau destino");
        bTDestinyLabel.setVisible(false);

        bTDestinyBox = new ComboBoxBase(950, 280).getBox();
        bTDestinyBox.getItems().addAll(1, 2, 3, 4, 5, 6, 7, 8);
        bTDestinyBox.setValue(1);
        bTDestinyBox.setVisible(false);

        bTConfirmButton = new ButtonBase(280, 40, 850, 350).getButton();
        bTConfirmButton.setText("Mover cartas");
        bTConfirmButton.setVisible(false);

        //Agregar elementos
        root.getChildren().addAll(bTableausLabel, bTOriginLabel, bTDestinyLabel);
        root.getChildren().addAll(bTOriginBox, bTDestinyBox);
        root.getChildren().add(bTConfirmButton);

        //Establecer eventos
        bTConfirmButton.setOnAction(e -> {
            gameLogic.moveTableauToTableau(bTOriginBox.getValue() - 1, bTDestinyBox.getValue() - 1);
            showMainMenu();
            hideBetweenTabs();

            updateVisualTableau();

            //Determinar si el juego ha terminado
            if(gameLogic.isGameOver()){
                endLabel.setVisible(true);
                hideMainMenu();
            }
        });
    }

    //Ocultar menu Tableau to Tableau
    private void hideBetweenTabs(){
        bTableausLabel.setVisible(false);
        bTOriginLabel.setVisible(false);
        bTOriginBox.setVisible(false);
        bTDestinyLabel.setVisible(false);
        bTDestinyBox.setVisible(false);
        bTConfirmButton.setVisible(false);
    }

    //Mostrar menu ableau to Tableau
    private void showBetweenTabs(){
        bTableausLabel.setVisible(true);
        bTOriginLabel.setVisible(true);
        bTOriginBox.setVisible(true);
        bTDestinyLabel.setVisible(true);
        bTDestinyBox.setVisible(true);
        bTConfirmButton.setVisible(true);
    }

    //Construir componentes de evento "Tableau to Reserve"
    private void buildTabToReserve(){
        //Preparar componentes
        tabRevLabel = new LabelBase(280, 40, 850, 60).getLabel();
        tabRevLabel.setText("Tableau > Reserve");
        tabRevLabel.setVisible(false);

        tabRevOriginLabel = new LabelBase(280, 40, 850, 130).getLabel();
        tabRevOriginLabel.setText("Tableau origen");
        tabRevOriginLabel.setVisible(false);

        tabRevOriginBox = new ComboBoxBase(950, 170).getBox();
        tabRevOriginBox.getItems().addAll(1, 2, 3, 4, 5, 6, 7, 8);
        tabRevOriginBox.setValue(1);
        tabRevOriginBox.setVisible(false);

        tabRevDestinyLabel = new LabelBase(280, 40, 850, 240).getLabel();
        tabRevDestinyLabel.setText("Reserve destino");
        tabRevDestinyLabel.setVisible(false);

        tabRevDestinyBox = new ComboBoxBase(950, 280).getBox();
        tabRevDestinyBox.getItems().addAll(1, 2, 3, 4, 5, 6, 7, 8);
        tabRevDestinyBox.setValue(1);
        tabRevDestinyBox.setVisible(false);

        tabRevConfirmButton = new ButtonBase(280, 40, 850, 350).getButton();
        tabRevConfirmButton.setText("Mover cartas");
        tabRevConfirmButton.setVisible(false);

        //Agregar elementos
        root.getChildren().addAll(tabRevLabel, tabRevOriginLabel, tabRevDestinyLabel);
        root.getChildren().addAll(tabRevOriginBox, tabRevDestinyBox);
        root.getChildren().add(tabRevConfirmButton);

        //Establecer eventos
        tabRevConfirmButton.setOnAction(e -> {
            gameLogic.moveTableauToReserve(tabRevOriginBox.getValue() - 1, tabRevDestinyBox.getValue() - 1);
            showMainMenu();
            hideTabToReserve();

            updateVisualTableau();
            updateVisualReserve();

            //Determinar si el juego ha terminado
            if(gameLogic.isGameOver()){
                endLabel.setVisible(true);
                hideMainMenu();
            }
        });
    }

    //Ocultar menu Tableau to Reserve
    private void hideTabToReserve(){
        tabRevLabel.setVisible(false);
        tabRevOriginLabel.setVisible(false);
        tabRevOriginBox.setVisible(false);
        tabRevDestinyLabel.setVisible(false);
        tabRevDestinyBox.setVisible(false);
        tabRevConfirmButton.setVisible(false);
    }

    //Mostrar menu Tableau to Reserve
    private void showTabToReserve(){
        tabRevLabel.setVisible(true);
        tabRevOriginLabel.setVisible(true);
        tabRevOriginBox.setVisible(true);
        tabRevDestinyLabel.setVisible(true);
        tabRevDestinyBox.setVisible(true);
        tabRevConfirmButton.setVisible(true);
    }

    //Construir componentes de evento "Reserve to Tableau"
    private void buildReserveToTab(){
        //Preparar componentes
        revTabLabel = new LabelBase(280, 40, 850, 60).getLabel();
        revTabLabel.setText("Reserve > Tableau");
        revTabLabel.setVisible(false);

        revTabOriginLabel = new LabelBase(280, 40, 850, 130).getLabel();
        revTabOriginLabel.setText("Reserve origen");
        revTabOriginLabel.setVisible(false);

        revTabOriginBox = new ComboBoxBase(950, 170).getBox();
        revTabOriginBox.getItems().addAll(1, 2, 3, 4, 5, 6, 7, 8);
        revTabOriginBox.setValue(1);
        revTabOriginBox.setVisible(false);

        revTabDestinyLabel = new LabelBase(280, 40, 850, 240).getLabel();
        revTabDestinyLabel.setText("Tableau destino");
        revTabDestinyLabel.setVisible(false);

        revTabDestinyBox = new ComboBoxBase(950, 280).getBox();
        revTabDestinyBox.getItems().addAll(1, 2, 3, 4, 5, 6, 7, 8);
        revTabDestinyBox.setValue(1);
        revTabDestinyBox.setVisible(false);

        revTabConfirmButton = new ButtonBase(280, 40, 850, 350).getButton();
        revTabConfirmButton.setText("Mover cartas");
        revTabConfirmButton.setVisible(false);

        //Agregar elementos
        root.getChildren().addAll(revTabLabel, revTabOriginLabel, revTabDestinyLabel);
        root.getChildren().addAll(revTabOriginBox, revTabDestinyBox);
        root.getChildren().add(revTabConfirmButton);

        //Establecer eventos
        revTabConfirmButton.setOnAction(e -> {
            gameLogic.moveReserveToTableau(revTabOriginBox.getValue() - 1, revTabDestinyBox.getValue() - 1);
            showMainMenu();
            hideReserveToTab();

            updateVisualReserve();
            updateVisualTableau();

            //Determinar si el juego ha terminado
            if(gameLogic.isGameOver()){
                endLabel.setVisible(true);
                hideMainMenu();
            }
        });
    }

    //Ocultar menu Reserve To Tableau
    private void hideReserveToTab(){
        revTabLabel.setVisible(false);
        revTabOriginLabel.setVisible(false);
        revTabOriginBox.setVisible(false);
        revTabDestinyLabel.setVisible(false);
        revTabDestinyBox.setVisible(false);
        revTabConfirmButton.setVisible(false);
    }

    //Mostrar menu Reserve To Tableau
    private void showReserveToTab(){
        revTabLabel.setVisible(true);
        revTabOriginLabel.setVisible(true);
        revTabOriginBox.setVisible(true);
        revTabDestinyLabel.setVisible(true);
        revTabDestinyBox.setVisible(true);
        revTabConfirmButton.setVisible(true);
    }

    //Construir componentes de evento "Tableau to Foundation"
    private void buildTabToFound(){
        //Preparar componentes
        tabFoundLabel = new LabelBase(280, 40, 850, 60).getLabel();
        tabFoundLabel.setText("Tab > Foundation");
        tabFoundLabel.setVisible(false);

        tabFoundOriginLabel = new LabelBase(280, 40, 850, 130).getLabel();
        tabFoundOriginLabel.setText("Tableau origen");
        tabFoundOriginLabel.setVisible(false);

        tabFoundOriginBox = new ComboBoxBase(950, 170).getBox();
        tabFoundOriginBox.getItems().addAll(1, 2, 3, 4, 5, 6, 7, 8);
        tabFoundOriginBox.setValue(1);
        tabFoundOriginBox.setVisible(false);

        tabFoundConfirmButton = new ButtonBase(280, 40, 850, 240).getButton();
        tabFoundConfirmButton.setText("Mover cartas");
        tabFoundConfirmButton.setVisible(false);

        //Agregar elementos
        root.getChildren().addAll(tabFoundLabel, tabFoundOriginLabel);
        root.getChildren().add(tabFoundOriginBox);
        root.getChildren().add(tabFoundConfirmButton);

        //Establecer eventos
        tabFoundConfirmButton.setOnAction(e -> {
            gameLogic.moveTableauToFoundation(tabFoundOriginBox.getValue() - 1);
            showMainMenu();
            hideTabToFound();

            updateVisualTableau();
            updateVisualFoundation();

            //Determinar si el juego ha terminado
            if(gameLogic.isGameOver()){
                endLabel.setVisible(true);
                hideMainMenu();
            }
        });
    }

    //Ocultar menu Tableau to Foundation
    private void hideTabToFound(){
        tabFoundLabel.setVisible(false);
        tabFoundOriginLabel.setVisible(false);
        tabFoundOriginBox.setVisible(false);
        tabFoundConfirmButton.setVisible(false);
    }

    //Mostrar menu Tableau to Foundation
    private void showTabToFound(){
        tabFoundLabel.setVisible(true);
        tabFoundOriginLabel.setVisible(true);
        tabFoundOriginBox.setVisible(true);
        tabFoundConfirmButton.setVisible(true);
    }

    //Construir componentes de evento "Reserve to Foundation"
    private void buildResvToFound(){
        //Preparar componentes
        resvFoundLabel = new LabelBase(280, 40, 850, 60).getLabel();
        resvFoundLabel.setText("Resv > Foundation");
        resvFoundLabel.setVisible(false);

        resvFoundOriginLabel = new LabelBase(280, 40, 850, 130).getLabel();
        resvFoundOriginLabel.setText("Reserve origen");
        resvFoundOriginLabel.setVisible(false);

        resvFoundOriginBox = new ComboBoxBase(950, 170).getBox();
        resvFoundOriginBox.getItems().addAll(1, 2, 3, 4, 5, 6, 7, 8);
        resvFoundOriginBox.setValue(1);
        resvFoundOriginBox.setVisible(false);

        resvFoundConfirmButton = new ButtonBase(280, 40, 850, 240).getButton();
        resvFoundConfirmButton.setText("Mover cartas");
        resvFoundConfirmButton.setVisible(false);

        //Agregar elementos
        root.getChildren().addAll(resvFoundLabel, resvFoundOriginLabel);
        root.getChildren().add(resvFoundOriginBox);
        root.getChildren().add(resvFoundConfirmButton);

        //Establecer eventos
        resvFoundConfirmButton.setOnAction(e -> {
            gameLogic.moveReserveToFoundation(resvFoundOriginBox.getValue() - 1);
            showMainMenu();
            hideResvToFound();

            updateVisualReserve();
            updateVisualFoundation();

            //Determinar si el juego ha terminado
            if(gameLogic.isGameOver()){
                endLabel.setVisible(true);
                hideMainMenu();
            }
        });
    }

    //Ocultar menu Reserve to Foundation
    private void hideResvToFound(){
        resvFoundLabel.setVisible(false);
        resvFoundOriginLabel.setVisible(false);
        resvFoundOriginBox.setVisible(false);
        resvFoundConfirmButton.setVisible(false);
    }

    //Mostrar menu Reserve to Foundation
    private void showResvToFound(){
        resvFoundLabel.setVisible(true);
        resvFoundOriginLabel.setVisible(true);
        resvFoundOriginBox.setVisible(true);
        resvFoundConfirmButton.setVisible(true);
    }

    //Mostrar pista en cuadro de dialogo
    private void showHint(String data){
        //Descomoner datos
        String[] recovered = data.split(",");

        //Construir mensaje
        if(recovered[0] != "0"){
            String hintMessage = "";
            switch(recovered[0]){
                case "1":
                    hintMessage = "Mueve " + recovered[1] + " de Reserva a Foundation";
                    break;

                case "2":
                    hintMessage = "Mueve " + recovered[1] + " de Tableau a Foundation";
                    break;

                case "3":
                    hintMessage = "Mueve " + recovered[1] + " a Reserve (o a otro Tableau)";
                    break;

                case "4":
                    hintMessage = "Puesdes mover " + recovered[1] + " a otro Tableau (o Reserve)";
                    break;

                case "5":
                    hintMessage = "Trata de despejar el Tableau " + recovered[1];
                    break;
            }

            //Construir ventana
            Alert hintWindow = new Alert(AlertType.INFORMATION);
            hintWindow.setTitle("Pista - Eight Off");
            hintWindow.setHeaderText(hintMessage);
            hintWindow.showAndWait();
        }
    }

    //Actualizar lista de historial
    private void updateRecordList(){
        historyCounter = gameLogic.getRecord().size() - 1;
        selectedCounter = 0;

        //Mostrar los ultimos 4 eventos guardados
        if(historyCounter >= 0){
            for(int i = 0 ; i < 4; i++){
                if((historyCounter - i) < 0){
                    recordOptions.get(i).setText("Vacio");
                }else{
                    recordOptions.get(i).setText(gameLogic.getTag(historyCounter - i));
                }
            }
        }else{
            for(int i = 0 ; i < 4; i++){
                recordOptions.get(i).setText("Vacio");
            }
        }
    }

    //Bajar en el historial
    private void lowerInRecords(){
        for(int i = 0; i < 4; i++){
            recordOptions.get(i).setText(gameLogic.getTag(historyCounter + 3 - i));
        }
    }

    //Subir en el historial
    private void riseInRecords(){
        for(int i = 0; i < 4; i++){
            recordOptions.get(i).setText(gameLogic.getTag(historyCounter - i));
        }
    }
}