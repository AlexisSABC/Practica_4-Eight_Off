package logicPack;

import collectionsPack.SimpleList;

public class Foundation {
    //Lista que contiene las cartas
    private SimpleList<Card> cards;
    private String suit;

    //Inicializar elementos
    public Foundation(String suit){
        cards = new SimpleList<>();
        this.suit = suit;
    }

    //Agregar carta
    public void add(Card card){
        cards.addEnd(card);
    }

    //Recuperar palo
    public String getSuit(){
        return suit;
    }

    //Recuperar longitud
    public int size(){
        return cards.size();
    }

    //Recuperar cartas
    public Card getLastCard(){
        return cards.getItem(cards.size() - 1);
    }

    //Eliminar la ultima carta
    public Card removeLastCard(){
        return cards.removeEnd();
    }

    //Mosrar cartas como lista
    @Override
    public String toString(){
        return cards.toString();
    }
}