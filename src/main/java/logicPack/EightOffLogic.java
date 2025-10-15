package logicPack;

import collectionsPack.DoubleCircleList;
import collectionsPack.SimpleNode;
import collectionsPack.Stack;

import java.util.Random;

public class EightOffLogic {
    //Pila para guardar acciones
    private Stack<String> savedActions;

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
        savedActions = new Stack<>(300);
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
            System.out.println("JUEGO TERMINADO!!!!!!!!");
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
                    //Mover los elementos en secuencia encontrados
                    for(int i = 0 ; i < secuence; i++){
                        destinyTableau.addCard(tableau.removeCard(newIndex));

                        //Guardar datos de accion
                        String actionData = origin + ":" + destination + ":" + secuence;
                        savedActions.push(1 + "," + actionData);
                    }
                }else{
                    //Tomar las cartas principales
                    Card originCard = tableau.getCard(newIndex);
                    Card destinyCard = destinyTableau.getCard(destinyTableau.size() - 1);

                    //Verificar si las cartas se pueden colocar en el destino
                    if((destinyCard.compareTo(originCard) == 1) && (destinyCard.getSuit().equals(originCard.getSuit()))){
                        //Mover los elementos en secuencia encontrados
                        for(int i = 0 ; i < secuence; i++){
                            destinyTableau.addCard(tableau.removeCard(newIndex));

                            //Guardar datos de accion
                            String actionData = origin + ":" + destination + ":" + secuence;
                            savedActions.push(1 + "," + actionData);
                        }
                    }
                }
            }
        }

        //Determinar si el juego ha terminado
        analyzeIfFoundationsFilled();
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
                }
            }
        }

        //Determinar si el juego ha terminado
        analyzeIfFoundationsFilled();
    }

    //Mover carta de Reserve a Tableau
    public void moveReserveToTableau(int origin, int destination){
        //Determinar si el Reserve origin no es nulo
        Tableau tabDestiny = tableaus.getTableau(destination);
        if(reserve.getCard(origin) != null){
            //Determinar si el tableau origen esta vacio
            if(tableaus.getTableau(destination).size() == 0){
                tabDestiny.addCard(reserve.remove(origin));

                //Guardar datos de accion
                String actionData = origin + ":" + destination;
                savedActions.push(3 + "," + actionData);
            }else{
                //Determinar si la ultima carta del Tableau destino es el sucesor del origen
                if(tabDestiny.getCard(tabDestiny.size() - 1).compareTo(reserve.getCard(origin)) == 1){
                    //Determinar si ambos son del mismo palo
                    if(tabDestiny.getCard(tabDestiny.size() - 1).getSuit().equals(reserve.getCard(origin).getSuit())){
                        tabDestiny.addCard(reserve.remove(origin));

                        //Guardar datos de accion
                        String actionData = origin + ":" + destination;
                        savedActions.push(3 + "," + actionData);
                    }
                }
            }
        }

        //Determinar si el juego ha terminado
        analyzeIfFoundationsFilled();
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
                    destiny.add(tableaus.getTableau(origin).removeLastCard());

                    String allData = origin + ":" + destiny.getSuit();
                    savedActions.push(4 + "," + allData);
                }
            }else{
                //verificar si la ultima carta es el antecesor de la nueva carta
                Card destinyCard = destiny.getLastCard();
                if(destinyCard.compareTo(card) == -1){
                    destiny.add(tableaus.getTableau(origin).removeLastCard());

                    String allData = origin + ":" + destiny.getSuit();
                    savedActions.push(4 + "," + allData);
                }
            }
        }

        //Determinar si el juego ha terminado
        analyzeIfFoundationsFilled();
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
                        destiny.add(reserve.remove(origin));

                        String allData = origin + ":" + destiny.getSuit();
                        savedActions.push(5 + "," + allData);
                    }
                }else{
                    //verificar si la ultima carta es el antecesor de la nueva carta
                    Card destinyCard = destiny.getLastCard();
                    if(destinyCard.compareTo(card) == -1){
                        destiny.add(reserve.remove(origin));

                        String allData = origin + ":" + destiny.getSuit();
                        savedActions.push(5 + "," + allData);
                    }
                }
            }
        }

        //Determinar si el juego ha terminado
        analyzeIfFoundationsFilled();
    }

    //Deshacer accion
    public void undoLastAction(){
        System.out.println("Deshaciendo");

        //Recuperar los datos de la ultima accion
        String actionData = savedActions.pop();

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
                    for(int i = 0; i < secuencie1; i++){
                        tableaus.getTableau(origin1).addCard(tableaus.getTableau(destination1).removeCard(newIndex1));
                    }

                    break;

                case "2": //Reserve a Tableau
                    //Dividir datos
                    String[] data2 = allData[1].split(":");
                    int origin2 = Integer.parseInt(data2[0]);
                    int destination2 = Integer.parseInt(data2[1]);

                    //Mover cartas de destino a origen
                    tableaus.getTableau(origin2).addCard(reserve.remove(destination2));
                    break;

                case "3": //Tableau a Reserve
                    //Dividir datos
                    String[] data3 = allData[1].split(":");
                    int origin3 = Integer.parseInt(data3[0]);
                    int destination3 = Integer.parseInt(data3[1]);

                    //Mover cartas de destino a origen
                    reserve.add(tableaus.getTableau(destination3).removeLastCard(), origin3);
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
                    tableaus.getTableau(origin4).addCard(f1.removeLastCard());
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
                    reserve.add(f2.removeLastCard(), origin5);
                    break;
            }
        }
    }

    //Dar una pista
    public int giveHint(){
        int hint = 0;

        System.out.println("Pista dada");
        return hint;
    }

    //Determinar si se puede mover una carta de Reserve a Foundation
    private boolean canMoveReserveToFoundation(){
        boolean movible = false;
        return movible;
    }
}