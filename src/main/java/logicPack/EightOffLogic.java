package logicPack;

import collectionsPack.DoubleCircleList;
import collectionsPack.DoubleList;
import collectionsPack.SimpleNode;
import collectionsPack.Stack;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Random;

public class EightOffLogic {
    //Pila para guardar acciones
    private Stack<String> savedActions;

    //Lista doble para guardar acciones
    private DoubleList<String> gameRecord;

    //Objetos del juego
    private TableauDeck tableaus; //Tableau de cartas
    private Reserve reserve; //Reseva de 8 cartas
    private FoundationDeck foundations; //Foundation de cartas
    private boolean gameOver; //Determina si ya se termino el juego

    //Inicializar juego
    public EightOffLogic(){
        //Inicializar atributos
        tableaus = new TableauDeck();
        reserve = new Reserve();
        foundations = new FoundationDeck();
        savedActions = new Stack<>(400);
        gameRecord = new DoubleList<>();
        gameOver = false;

        //Inicializar cartas en tableau y reserva
        initTableauAndReserve();
    }

    //Inicializar cartas en Tableau y reserva
    private void initTableauAndReserve(){
        //Recuperar mazo de cartas
        DoubleCircleList<Card> cards = new Deck().getDeck();
        Random generator = new Random();

        //Eliminar cartas de deck hasta que ya no hayan
        Card card = null;
        int index = 0;
        int reserveCounter = -1;
        while(cards.size() > 0){
            //Obtener carta Aleatoria
            index = generator.nextInt(cards.size());
            card = cards.remove(index);

            //Agregar elemento a Tableau o Reserva
            if(tableaus.firstOrderTableaus(card) == false){
                reserveCounter++;
                reserve.add(card, reserveCounter);
            }
        }
    }

    //Determinar si el juego ha terminado
    public void analyzeIfFoundationsFilled(){
        //Contar cuantos foundations estan llenos
        int filledFoundations = 0;
        for(int i = 0; i < 4; i++){
            if(foundations.getFoundations().get(i).size() == 13){
                filledFoundations++;
            }
        }

        //Determinar si el juego termina
        if(filledFoundations == 4){
            setGameOver();
        }
    }

    //Devolver estado de juego
    public boolean isGameOver(){
        return gameOver;
    }

    //Establecer fin del juego
    public void setGameOver(){
        gameOver = true;
    }

    //Devolver Reserva
    public Reserve getReserve(){
        return reserve;
    }

    //Devolver Tableaus
    public TableauDeck getTableaus(){
        return tableaus;
    }

    //Devolver Foundations
    public FoundationDeck getFoundations(){
        return foundations;
    }

    //Mover carta de un Tableau a otro
    public void moveTableauToTableau(int origin, int destination){
        if(origin != destination){
            //Verificar si existen cartas en el origen
            if(tableaus.getTableau(origin).size() > 0){
                //Tomar Tableau origin
                Tableau tableau = tableaus.getTableau(origin);
                int originSize = tableau.size();

                //Contar cuantas cartas en secuencia existen en origin
                int secuence = 0;
                SimpleNode<Card> n = tableau.getCards().getFirstNode();
                while(n != null){
                    Card card = n.getData();
                    SimpleNode<Card> nextCard = n.getNext();

                    //Determinar si se incrementa contador o se reinicia
                    if(nextCard != null){
                        if((card.compareTo(nextCard.getData()) == 1) && card.getSuit().equals(nextCard.getData().getSuit())){
                            secuence++;
                        }else{
                            secuence = 0;
                        }
                    }
                    n = n.getNext();
                }

                //Incrementar en 1 para que exista almenos un elemento por mover
                secuence++;

                //Obtener indice del cual empezar a eliminar
                int newIndex = originSize - secuence;

                //Determinar si se pueden mover las cartas al tableau destination
                Tableau destinyTableau = tableaus.getTableau(destination);
                if(tableaus.getTableau(destination).getCards().size() == 0){
                    //Obtener ultima por si las dudas
                    Card moved = tableau.getCard(tableau.size() - 1);

                    //Mover los elementos en secuencia encontrados
                    for(int i = 0 ; i < secuence; i++){
                        destinyTableau.addCard(tableau.removeCard(newIndex));
                    }

                    //Guardar datos de accion
                    String actionData = origin + ":" + destination + ":" + secuence;
                    savedActions.push(1 + "," + actionData);

                    //Guardar al historial
                    String recordData = "1," + origin + "," + destination + "," + secuence + "," + moved;
                    gameRecord.addEnd(recordData);
                }else{
                    //Tomar las cartas principales
                    Card originCard = tableau.getCard(newIndex);
                    Card destinyCard = destinyTableau.getCard(destinyTableau.size() - 1);

                    //Verificar si las cartas se pueden colocar en el destino
                    if((destinyCard.compareTo(originCard) == 1) && (destinyCard.getSuit().equals(originCard.getSuit()))){
                        //Obtener la ultima carta por si las dudas
                        Card moved = tableau.getCard(tableau.size() - 1);

                        //Mover los elementos en secuencia encontrados
                        for(int i = 0 ; i < secuence; i++){
                            destinyTableau.addCard(tableau.removeCard(newIndex));
                        }

                        //Guardar datos de accion
                        String actionData = origin + ":" + destination + ":" + secuence;
                        savedActions.push(1 + "," + actionData);

                        //Guardar historial
                        String recordData = "1," + origin + "," + destination + "," + secuence + "," + moved;
                        gameRecord.addEnd(recordData);
                    }
                }
            }
        }

        //Determinar si el juego ha terminado
        analyzeIfFoundationsFilled();
        existeMovements();
    }

    //Mover carta de Tableau a Reserve
    public void moveTableauToReserve(int origin, int destination){
        //Empezar a analizar si hay espacios en Reserve
        if(tableaus.getTableau(origin).size() > 0){
            if(reserve.getSize() < 8){
                //Determinar si ya existe una carta en dicha pocision
                if(reserve.getCard(destination) == null){
                    Card card = tableaus.getTableau(origin).removeLastCard();
                    reserve.add(card, destination);

                    //Guardar datos de accion
                    String actionData = origin + ":" + destination;
                    savedActions.push(2 + "," + actionData);

                    //Guardar historial
                    String recordData = "2," + origin + "," + destination + "," + card;
                    gameRecord.addEnd(recordData);
                }
            }
        }

        //Determinar si el juego ha terminado
        analyzeIfFoundationsFilled();
        existeMovements();
    }

    //Mover carta de Reserve a Tableau
    public void moveReserveToTableau(int origin, int destination){
        //Determinar si el Reserve origin no es nulo
        Tableau tabDestiny = tableaus.getTableau(destination);
        if(reserve.getCard(origin) != null){
            //Determinar si el tableau origen esta vacio
            if(tableaus.getTableau(destination).size() == 0){
                Card card = reserve.remove(origin);
                tabDestiny.addCard(card);

                //Guardar datos de accion
                String actionData = origin + ":" + destination;
                savedActions.push(3 + "," + actionData);

                //Guardar en historial
                String recordData = "3," + origin + "," + destination + "," + card;
                gameRecord.addEnd(recordData);
            }else{
                //Determinar si la ultima carta del Tableau destino es el sucesor del origen
                if(tabDestiny.getCard(tabDestiny.size() - 1).compareTo(reserve.getCard(origin)) == 1){
                    //Determinar si ambos son del mismo palo
                    if(tabDestiny.getCard(tabDestiny.size() - 1).getSuit().equals(reserve.getCard(origin).getSuit())){
                        Card card = reserve.remove(origin);
                        tabDestiny.addCard(card);

                        //Guardar datos de accion
                        String actionData = origin + ":" + destination;
                        savedActions.push(3 + "," + actionData);

                        //Guardar en Historial
                        String recordData = "3," + origin + "," + destination + "," + card;
                        gameRecord.addEnd(recordData);
                    }
                }
            }
        }

        //Determinar si el juego ha terminado
        analyzeIfFoundationsFilled();
        existeMovements();
    }

    //Mover carta de Tableau a Foundation
    public void moveTableauToFoundation(int origin){
        //Tomar carta origen y foundation destino
        if(tableaus.getTableau(origin).size() > 0){
            Card card =  tableaus.getTableau(origin).getCard(tableaus.getTableau(origin).size() - 1);
            Foundation destiny = null;
            for(int i = 0; i < 4; i++){
                if(foundations.getFoundations().get(i).getSuit().equals(card.getSuit())){
                    destiny = foundations.getFoundations().get(i);
                }
            }

            //Verificar si el foundation origen esta vacio y la carta es A (1)
            if(destiny.size() == 0){
                if(card.getValor() == 1){
                    Card moved = tableaus.getTableau(origin).removeLastCard();
                    destiny.add(moved);

                    //Guardar datos de accion
                    String allData = origin + ":" + destiny.getSuit();
                    savedActions.push(4 + "," + allData);

                    //Guardar en historial
                    String recordData = "4," + origin + "," + moved + "," + destiny.getSuit();
                    gameRecord.addEnd(recordData);
                }
            }else{
                //verificar si la ultima carta es el antecesor de la nueva carta
                Card destinyCard = destiny.getLastCard();
                if(destinyCard.compareTo(card) == -1){
                    Card moved = tableaus.getTableau(origin).removeLastCard();
                    destiny.add(moved);

                    //Guardar datos de accion
                    String allData = origin + ":" + destiny.getSuit();
                    savedActions.push(4 + "," + allData);

                    //Guardar en historial
                    String recordData = "4," + origin + "," + moved + "," + destiny.getSuit();
                    gameRecord.addEnd(recordData);
                }
            }
        }

        //Determinar si el juego ha terminado
        analyzeIfFoundationsFilled();
        existeMovements();
    }

    //Mover de Reserve a Foundation
    public void moveReserveToFoundation(int origin){
        if(reserve.getCard(origin) != null){
            //Tomar carta origen y foundation destino
            Card card = reserve.getCard(origin);
            Foundation destiny = null;
            for(int i = 0; i < 4; i++){
                if(foundations.getFoundations().get(i).getSuit().equals(card.getSuit())){
                    destiny = foundations.getFoundations().get(i);
                }
            }

            //Verificar que la carta origen no sea nulo
            if(card != null){
                //Verificar si el foundation origen esta vacio y la carta es A (1)
                if(destiny.size() == 0){
                    if(card.getValor() == 1){
                        Card moved = reserve.remove(origin);
                        destiny.add(moved);

                        //Guardar datos de accion
                        String allData = origin + ":" + destiny.getSuit();
                        savedActions.push(5 + "," + allData);

                        //Guardar en historial
                        String recordData = "5," + origin + "," + moved + "," + destiny.getSuit();
                        gameRecord.addEnd(recordData);
                    }
                }else{
                    //verificar si la ultima carta es el antecesor de la nueva carta
                    Card destinyCard = destiny.getLastCard();
                    if(destinyCard.compareTo(card) == -1){
                        Card moved = reserve.remove(origin);
                        destiny.add(moved);

                        //Guardar datos de accion
                        String allData = origin + ":" + destiny.getSuit();
                        savedActions.push(5 + "," + allData);

                        //Guardar en historial
                        String recordData = "5," + origin + "," + moved + "," + destiny.getSuit();
                        gameRecord.addEnd(recordData);
                    }
                }
            }
        }

        //Determinar si el juego ha terminado
        analyzeIfFoundationsFilled();
        existeMovements();
    }

    //Deshacer accion
    public void undoLastAction(){
        System.out.println("Deshaciendo");

        //Recuperar los datos de la ultima accion
        String actionData = savedActions.pop();
        String recordData = "";
        Card card = null;

        //Decodificar y deshacer accion si no es nulo
        if(actionData != null){
            //Divir datos en numero de accion y datos
            String[] allData = actionData.split(",");

            //Deshacer accion en funcion de la ID
            switch(allData[0]){
                case "1": //Tableau a Tableau
                    //Dividir datos de movimiento
                    String[] data1 = allData[1].split(":");
                    int origin1 = Integer.parseInt(data1[0]);
                    int destination1 = Integer.parseInt(data1[1]);
                    int secuencie1 = Integer.parseInt(data1[2]);

                    //Mover cartas del destino al origen
                    int newIndex1 = tableaus.getTableau(destination1).size() - secuencie1;
                    card = tableaus.getTableau(destination1).getCard(newIndex1);
                    for(int i = 0; i < secuencie1; i++){
                        tableaus.getTableau(origin1).addCard(tableaus.getTableau(destination1).removeCard(newIndex1));
                    }

                    //Guardar datos en Historial
                    recordData = "6," + origin1 + "," + destination1 + "," + secuencie1 + "," + card;
                    gameRecord.addEnd(recordData);
                    break;

                case "2": //Reserve a Tableau
                    //Dividir datos
                    String[] data2 = allData[1].split(":");
                    int origin2 = Integer.parseInt(data2[0]);
                    int destination2 = Integer.parseInt(data2[1]);

                    //Mover cartas de destino a origen
                    card = reserve.remove(destination2);
                    tableaus.getTableau(origin2).addCard(card);

                    //Guardar datos de historial
                    recordData = "7," + origin2 + "," + destination2 + "," + card;
                    gameRecord.addEnd(recordData);
                    break;

                case "3": //Tableau a Reserve
                    //Dividir datos
                    String[] data3 = allData[1].split(":");
                    int origin3 = Integer.parseInt(data3[0]);
                    int destination3 = Integer.parseInt(data3[1]);

                    //Mover cartas de destino a origen
                    card = tableaus.getTableau(destination3).removeLastCard();
                    reserve.add(card, origin3);

                    //Guardar datos de historial
                    recordData = "8," + origin3 + "," + destination3 + "," + card;
                    gameRecord.addEnd(recordData);
                    break;

                case "4": //Foundation a Tableau
                    //Dividir datos
                    String[] data4 = allData[1].split(":");
                    int origin4 = Integer.parseInt(data4[0]);

                    //Obtener foundation
                    Foundation f1 = null;
                    for(int i = 0; i < 4; i++){
                        if(foundations.getFoundations().get(i).getSuit().equals(data4[1])){
                            f1 = foundations.getFoundations().get(i);
                        }
                    }

                    //Mover cartas de destino a origen
                    card = f1.removeLastCard();
                    tableaus.getTableau(origin4).addCard(card);

                    //Guardar datos de historial
                    recordData = "9," + origin4 + "," + card + "," + f1.getSuit();
                    gameRecord.addEnd(recordData);
                    break;

                case "5": //Foundation a Reserve
                    //Dividir datos
                    String[] data5 = allData[1].split(":");
                    int origin5 = Integer.parseInt(data5[0]);

                    //Obtener foundation
                    Foundation f2 = null;
                    for(int i = 0; i < 4; i++){
                        if(foundations.getFoundations().get(i).getSuit().equals(data5[1])){
                            f2 = foundations.getFoundations().get(i);
                        }
                    }

                    //Mover cartas de destino a origen
                    card = f2.removeLastCard();
                    reserve.add(card, origin5);

                    //Guardar datos de historial
                    recordData = "10," + origin5 + "," + card + "," + f2.getSuit();
                    gameRecord.addEnd(recordData);
                    break;
            }
        }
    }

    //Dar una pista
    public String giveHint(){
        String data = "0";

        //Determinar actividad que se puede realizar
        data = canMoveReserveToFoundation();
        if(data.equals("0")){
            data = canMoveTableauToFoundation();
            if(data.equals("0")){
                data = clearTableauToNextCard();
                if(data.equals("0")){
                    data = cardMustBeMovedToReserve();
                    if(data.equals("0")){
                        data = cardMustBeMovedToTableau();
                    }
                }
            }
        }

        System.out.println("Pista dada");
        return data;
    }

    //Determinar si se puede mover una carta de Reserve a Foundation
    private String canMoveReserveToFoundation(){
        String data = "0";

        if(reserve.getSize() > 0){
            for(int i = 0; i < 8; i++){ //Recorrer Reserve
                Card card = reserve.getCard(i);
                if(card != null){
                    for(int y = 0; y < 4; y++){ //Recorrer Foundations
                        Foundation found = foundations.getFoundations().get(y);

                        //Recomendar mover un As si lo hay
                        if(found.size() == 0){
                            if ((card.getSuit().equals(found.getSuit())) && (card.getValor() == 1)) {
                                data = "1," + card;
                                break;
                            }
                        }

                        //Recomendar mover una carta al Foundation si no hay As
                        if(found.size() > 0){
                            if(((card.getValor() - found.getLastCard().getValor()) == 1) && (found.getSuit().equals(card.getSuit()))){
                                data = "1," + card;
                                break;
                            }
                        }
                    }
                }
            }
        }

        return data;
    }

    //Determinar si se puede mover una carta de Tableau a Foundation
    private String canMoveTableauToFoundation(){
        String data = "0";

        //Recorrer todos los tableaus
        for(int i = 0; i < 8; i++){
            Card card = tableaus.getTableau(i).getCard(tableaus.getTableau(i).size() - 1);

            if(card != null){
                //Recorrer foundations
                for(int y = 0; y < 4; y++){
                    Foundation found = foundations.getFoundations().get(y);

                    //Recomendar mover un As si lo hay
                    if(found.size() == 0){
                        if ((card.getSuit().equals(found.getSuit())) && (card.getValor() == 1)) {
                            data = "2," + card;
                            break;
                        }
                    }

                    //Recomendar mover una carta al Foundation si no hay As
                    if(found.size() > 0){
                        if(((card.getValor() - found.getLastCard().getValor()) == 1) && (found.getSuit().equals(card.getSuit()))){
                            data = "2," + card;
                            break;
                        }
                    }
                }
            }
        }

        return data;
    }

    //Indicar que se debe mover una carta de Tableau a Reserve
    public String cardMustBeMovedToReserve(){
        String data = "0";

        //Recorrer tableaus
        for(int i = 0; i < 8; i++){
            boolean endAll = false;
            Tableau tab = tableaus.getTableau(i);

            //Determinar si hay almenos dos cartas
            if(tab.size() >= 2){
                Card first = tab.getCard(tab.size() - 1);
                Card second = tab.getCard(tab.size() - 2);

                //Recorrer foundations
                for(int y = 0; y < 4; y++){
                    Foundation found = foundations.getFoundations().get(y);

                    //Determinar si la segunda carta se puede mover a foundation
                    boolean canAnalyzeA = false;
                    if(found.size() == 0){
                        if((second.getSuit().equals(found.getSuit())) && (second.getValor() == 1)) {
                            canAnalyzeA = true;
                        }
                    }

                    //Determinar si la primera carta se puede mover a Reserve o Tableau
                    if(canAnalyzeA){
                        if(reserve.getSize() < 8){
                            data = "3," + first;
                            endAll = true;
                        }else{
                            for(int z = 0; z < 8; z++){
                                if(tableaus.getTableau(z).size() > 0){
                                    if(tableaus.getTableau(z).getCard(tableaus.getTableau(z).size() - 1).getSuit().equals(first.getSuit())){
                                        if(first.getValor() - tableaus.getTableau(z).getCard(tableaus.getTableau(z).size() - 1).getValor() == 1){
                                            data = "3," + first;
                                            endAll = true;
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }

                    if(endAll){
                        break;
                    }

                    //Analizar si la segunda carta es sucesor en algun foundation
                    if(canAnalyzeA == false){
                        boolean canAnalizeB = false;
                        if(found.size() > 0){
                            if((second.getSuit().equals(found.getSuit())) && (second.getValor() - found.getLastCard().getValor() == 1)){
                                canAnalizeB = true;
                            }
                        }

                        //Determinar si la primera carta se puede mover a otro tableau o reserve
                        if(canAnalizeB){
                            if(reserve.getSize() < 8){
                                data = "3," + first;
                                endAll = true;
                            }else{
                                for(int z = 0; z < 8; z++){
                                    if(tableaus.getTableau(z).size() > 0){
                                        if(tableaus.getTableau(z).getCard(tableaus.getTableau(z).size() - 1).getSuit().equals(first.getSuit())){
                                            if(first.getValor() - tableaus.getTableau(z).getCard(tableaus.getTableau(z).size() - 1).getValor() == 1){
                                                data = "3," + first;
                                                endAll = true;
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    if(endAll){
                        break;
                    }
                }
            }

            if(endAll){
                break;
            }
        }

        return data;
    }

    //Mover carta a otro tableau
    public String cardMustBeMovedToTableau(){
        String data = "0";

        //Recorrer tableau de origen
        boolean canMove = false;
        for(int i = 0; i < 8; i++){
            Card card = tableaus.getTableau(i).getCard(tableaus.getTableau(i).size() - 1);

            //Recorrer tableaus para verificar si se puede mover carta
            for(int y = 0; y < 8; y++){
                Tableau tab = tableaus.getTableau(y);

                //Determinar si se puede colorcar la carta
                if(tab.size() == 0){
                    data = "4," + card;
                    canMove = true;
                }else{
                    if(tab.getCard(tab.size() - 1).getSuit().equals(card.getSuit())){
                       if(tab.getCard(tab.size() - 1).getValor() - card.getValor() == 1){
                           data = "4," + card;
                           canMove = true;
                       }
                    }
                }

                if(canMove){
                    break;
                }
            }

            if(canMove){
                break;
            }
        }

        return data;
    }

    //Deterctar la posible carta a despejar
    public String clearTableauToNextCard(){
        String data = "0";
        ArrayList<Integer> lessValorCards = new ArrayList<>();
        ArrayList<String> lessValorSuits = new ArrayList<>();

        //Iterar sobre cada tableau para obtener la carta de menor valor
        for(int i = 0; i < 8; i++){
            Tableau tab = tableaus.getTableau(i);
            if(tab.size() == 0){
                lessValorCards.add(0);
                lessValorSuits.add("0");
            }else{
                int lessValor = 100;
                String lessSuit = "";
                for(int y = 0; y < tab.size(); y++){
                    if(tab.getCard(y).getValor() <= lessValor){
                        lessValor = tab.getCard(y).getValor();
                        lessSuit = tab.getCard(y).getSuit();
                    }
                }
                lessValorCards.add(lessValor);
                lessValorSuits.add(lessSuit);
            }
        }

        //Crear lista con indices de cartas de menor a mayor valor
        ArrayList<Integer> sortedIndexes = new ArrayList<>();
        for(int i = 0; i < lessValorCards.size(); i++){
            sortedIndexes.add(i);
        }
        sortedIndexes.sort(Comparator.comparingInt(lessValorCards::get));

        //Determinar cuantas cartas hay antes de la carta de menor valor
        ArrayList<Integer> beforeCards = new ArrayList<>();
        for(int i = 0; i < 8; i++){
            Tableau tab = tableaus.getTableau(sortedIndexes.get(i));

            if(tab.size() > 0){
                //Contar cuantas cartas hay antes de la carta objetivo
                int counter = 0;
                if(tab.size() == 1){
                    counter = 1;
                }else{
                    for(int y = tab.size() - 1; y >= 0; y--){
                        if(tab.getCard(y).getValor() == lessValorCards.get(sortedIndexes.get(i))){
                            if(tab.getCard(y).getSuit().equals(lessValorSuits.get(sortedIndexes.get(i)))){
                                break;
                            }
                        }
                        counter++;
                    }
                }
                beforeCards.add(counter);

            }else{
                beforeCards.add(-1);
            }
        }

        //Determinar que carta se puede despejar
        boolean canMove = false;
        int targetID = 0;
        int minCard = Collections.min(lessValorCards);
        for(int i = 0; i < 8; i++){
            if(beforeCards.get(i) != -1){
                if(beforeCards.get(i) <= (8 - reserve.getSize())){
                    if(lessValorCards.get(sortedIndexes.get(i)) <= minCard){
                        targetID = sortedIndexes.get(i);
                        canMove = true;
                    }
                }
            }
        }

        if(canMove){
            data = "5," + (targetID + 1);
        }

        return data;
    }

    //Determinar fin de juego a falta de movimientos
    private void existeMovements(){
        String data = "0";
        //Determinar actividad que se puede realizar
        data = canMoveReserveToFoundation();
        if(data.equals("0")){
            data = canMoveTableauToFoundation();
            if(data.equals("0")){
                data = clearTableauToNextCard();
                if(data.equals("0")){
                    data = cardMustBeMovedToReserve();
                    if(data.equals("0")){
                        data = cardMustBeMovedToTableau();
                        if(data.equals("0")){
                            setGameOver();
                        }
                    }
                }
            }
        }
    }

    //Devolver historial
    public DoubleList<String> getRecord(){
        return gameRecord;
    }

    //Decodificar etiqueta
    public String getTag(int index){
        String tag = "";

        //Datos e ID de accion
        String[] data = gameRecord.get(index).split(",");

        if((Integer.parseInt(data[0]) == 1) || (Integer.parseInt(data[0])) == 6){
            if(Integer.parseInt(data[3]) == 1){
                if(Integer.parseInt(data[0]) == 1){
                    tag = data[4] + " movido a Tab " + (Integer.parseInt(data[2]) + 1);
                }else{
                    tag = "(D) " + data[4] + " movido a Tab " + (Integer.parseInt(data[2]) + 1);
                }
            }else{
                if(Integer.parseInt(data[0]) == 1){
                    tag = "Cartas movidas a Tab " + (Integer.parseInt(data[2]) + 1);
                }else{
                    tag = "(D) Cartas movidas a Tab " + (Integer.parseInt(data[2]) + 1);
                }
            }

        }else if((Integer.parseInt(data[0]) == 2) || (Integer.parseInt(data[0])) == 8){
            if(Integer.parseInt(data[0]) == 2){
                tag = data[3] + " movido a Res " + (Integer.parseInt(data[2]) + 1);
            }else{
                tag = "(D) " + data[3] + " movido a Tab " + (Integer.parseInt(data[2]) + 1);
            }

        }else if((Integer.parseInt(data[0]) == 3) || (Integer.parseInt(data[0])) == 7){
            if(Integer.parseInt(data[0]) == 3){
                tag = data[3] + " movido a Tab " + (Integer.parseInt(data[2]) + 1);
            }else{
                tag = "(D) " + data[3] + " movido a Res " + (Integer.parseInt(data[2]) + 1);
            }

        }else if(Integer.parseInt(data[0]) == 4){
            tag = data[2] + " movido a Found";

        }else if(Integer.parseInt(data[0]) == 5){
            tag = data[2] + " movido a Found";

        }else if(Integer.parseInt(data[0]) == 9){
            tag = "(D) " + data[2] + " movido a Tab " + (Integer.parseInt(data[1]) + 1);

        }else if(Integer.parseInt(data[0]) == 10){
            tag = "(D) " + data[2] + " movido a Res " + (Integer.parseInt(data[1]) + 1);
        }

        return tag;
    }

    //Deshacer accion
    public void undoRecordAction(int actionIndex){
        //Datos e ID de accion
        String[] data = gameRecord.get(actionIndex).split(",");
        Foundation f = null;

        //Decodificar accion
        switch(Integer.parseInt(data[0])){
            case 1:
                //Mover cartas del destino al origen
                int newIndex1 = tableaus.getTableau(Integer.parseInt(data[2])).size() - Integer.parseInt(data[3]);
                for(int i = 0; i < Integer.parseInt(data[3]); i++){
                    tableaus.getTableau(Integer.parseInt(data[1])).addCard(tableaus.getTableau(Integer.parseInt(data[2])).removeCard(newIndex1));
                }
                break;

            case 2:
                //Mover carta de Reserva a Tableau
                tableaus.getTableau(Integer.parseInt(data[1])).addCard(reserve.remove(Integer.parseInt(data[2])));
                break;

            case 3:
                //Mover cartas de Tableau a Reserva
                reserve.add(tableaus.getTableau(Integer.parseInt(data[2])).removeLastCard(), Integer.parseInt(data[1]));
                break;

            case 4:
                //Obtener foundation
                for(int i = 0; i < 4; i++){
                    if(foundations.getFoundations().get(i).getSuit().equals(data[3])){
                        f = foundations.getFoundations().get(i);
                    }
                }

                //Mover cartas de destino a origen
                tableaus.getTableau(Integer.parseInt(data[1])).addCard(f.removeLastCard());
                break;

            case 5:
                //Obtener foundation
                for(int i = 0; i < 4; i++){
                    if(foundations.getFoundations().get(i).getSuit().equals(data[3])){
                        f = foundations.getFoundations().get(i);
                    }
                }

                //Mover cartas de destino a origen
                reserve.add(f.removeLastCard(), Integer.parseInt(data[1]));
                break;

            case 6:
                int newIndex2 = tableaus.getTableau(Integer.parseInt(data[1])).size() - Integer.parseInt(data[3]);
                for(int i = 0; i < Integer.parseInt(data[3]); i++){
                    tableaus.getTableau(Integer.parseInt(data[2])).addCard(tableaus.getTableau(Integer.parseInt(data[1])).removeCard(newIndex2));
                }
                break;

            case 7:
                reserve.add(tableaus.getTableau(Integer.parseInt(data[1])).removeLastCard(), Integer.parseInt(data[2]));
                break;

            case 8:
                tableaus.getTableau(Integer.parseInt(data[2])).addCard(reserve.remove(Integer.parseInt(data[1])));
                break;

            case 9:
                //Obtener foundation
                for(int i = 0; i < 4; i++){
                    if(foundations.getFoundations().get(i).getSuit().equals(data[3])){
                        f = foundations.getFoundations().get(i);
                    }
                }

                f.add(tableaus.getTableau(Integer.parseInt(data[1])).removeLastCard());
                break;

            case 10:
                //Obtener foundation
                for(int i = 0; i < 4; i++){
                    if(foundations.getFoundations().get(i).getSuit().equals(data[3])){
                        f = foundations.getFoundations().get(i);
                    }
                }

                f.add(reserve.remove(Integer.parseInt(data[1])));
                break;
        }
    }

    //Reacer accion
    public void redoRecordAction(int actionIndex){
        //Datos e ID de accion
        String[] data = gameRecord.get(actionIndex).split(",");
        Foundation f = null;

        //Decodificar accion
        switch(Integer.parseInt(data[0])){
            case 1:
                //Mover cartas del destino al origen
                int newIndex1 = tableaus.getTableau(Integer.parseInt(data[2])).size() - Integer.parseInt(data[3]);
                for(int i = 0; i < Integer.parseInt(data[3]); i++){
                    tableaus.getTableau(Integer.parseInt(data[2])).addCard(tableaus.getTableau(Integer.parseInt(data[1])).removeCard(newIndex1));
                }
                break;

            case 2:
                reserve.add(tableaus.getTableau(Integer.parseInt(data[1])).removeLastCard(), Integer.parseInt(data[2]));
                break;

            case 3:
                tableaus.getTableau(Integer.parseInt(data[2])).addCard(reserve.remove(Integer.parseInt(data[1])));
                break;

            case 4:
                //Obtener foundation
                for(int i = 0; i < 4; i++){
                    if(foundations.getFoundations().get(i).getSuit().equals(data[3])){
                        f = foundations.getFoundations().get(i);
                    }
                }

                //Mover cartas de destino a origen
                f.add(tableaus.getTableau(Integer.parseInt(data[1])).removeLastCard());
                break;

            case 5:
                //Obtener foundation
                for(int i = 0; i < 4; i++){
                    if(foundations.getFoundations().get(i).getSuit().equals(data[3])){
                        f = foundations.getFoundations().get(i);
                    }
                }

                //Mover
                f.add(reserve.remove(Integer.parseInt(data[1])));
                break;

            case 6:
                int newIndex2 = tableaus.getTableau(Integer.parseInt(data[2])).size() - Integer.parseInt(data[3]);
                for(int i = 0; i < Integer.parseInt(data[3]); i++){
                    tableaus.getTableau(Integer.parseInt(data[1])).addCard(tableaus.getTableau(Integer.parseInt(data[2])).removeCard(newIndex2));
                }
                break;

            case 7:
                tableaus.getTableau(Integer.parseInt(data[1])).addCard(reserve.remove(Integer.parseInt(data[2])));
                break;

            case 8:
                reserve.add(tableaus.getTableau(Integer.parseInt(data[1])).removeLastCard(), Integer.parseInt(data[2]));
                break;

            case 9:
                //Obtener foundation
                for(int i = 0; i < 4; i++){
                    if(foundations.getFoundations().get(i).getSuit().equals(data[3])){
                        f = foundations.getFoundations().get(i);
                    }
                }

                tableaus.getTableau(Integer.parseInt(data[1])).addCard(f.removeLastCard());
                break;

            case 10:
                //Obtener foundation
                for(int i = 0; i < 4; i++){
                    if(foundations.getFoundations().get(i).getSuit().equals(data[3])){
                        f = foundations.getFoundations().get(i);
                    }
                }

                reserve.add(f.removeLastCard(), Integer.parseInt(data[1]));
                break;
        }
    }

    //Establecer estado de juego
    public void setGameStatus(int actionIndex){
        //Determinar acciones a eliminar
        int toDetele = gameRecord.size() - actionIndex;

        //Eliminar elementos de lista
        for(int i = 0; i < toDetele; i++){
            gameRecord.removeEnd();
        }
    }
}