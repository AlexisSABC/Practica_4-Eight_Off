package logicPack;

import java.io.StringReader;

public class Card implements Comparable<Card>{
    //Atributos de carta
    private int valor; //Valor numerico de la carta
    private String suit; //Palo de la carta
    private String imageID; //ID de imagen para parte grafica

    //Construir carta
    public Card(int valor, String suit){
        this.valor = valor;
        this.suit = suit;
        imageID = valor + "" + suit;
    }

    //Getters
    public int getValor(){
        return valor;
    }

    public String getSuit(){
        return suit;
    }

    public String getImageID(){
        return imageID;
    }

    @Override
    public String toString() {
        //Mostrar figura de carta
        String icon = "";
        switch(suit){
            case "Pica": //Rojo: [31m - Negro: [30m - Restaurar: [0m
                icon = "♠";
                break;

            case "Corazon":
                icon = "♥";
                break;

            case "Trebol":
                icon = "♣";
                break;

            case "Diamante":
                icon = "♦";
                break;
        }

        //Mostrar numero o letra de carta
        String ogValor = "";
        switch(valor){
            case 1:
                ogValor = "A";
                break;

            case 11:
                ogValor = "J";
                break;

            case 12:
                ogValor = "Q";
                break;

            case 13:
                ogValor = "K";
                break;

            default:
                ogValor = "" + valor;
                break;
        }

        return ogValor + ":" + icon;
    }

    //Comparar dos cartas
    public int compareTo(Card o) {
        //Determinar carta de mayor valor
        return this.getValor() - o.getValor();
    }
}
