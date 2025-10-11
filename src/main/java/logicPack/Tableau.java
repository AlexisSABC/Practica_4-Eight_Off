package logicPack;

import collectionsPack.SimpleList;

public class Tableau {
    //Atributos de Tableau
    private SimpleList<Card> cards;

    //Inicializar Tableau
    public Tableau(){
        //Inicializar elementos
        cards = new SimpleList<>();
    }

    //Agregar cartas al Tableau
    public void addCard(Card card){
        cards.addEnd(card);
    }

    //Obtener longitud de Tableau
    public int size(){
        return cards.size();
    }

    //Eliminar la ultima carta
    public Card removeLastCard(){
        return cards.removeEnd();
    }

    //Obtener lista
    public SimpleList<Card> getCards(){
        return cards;
    }

    //Eliminar carta
    public Card removeCard(int index){
        return cards.remove(index);
    }

    //Devolver una carta
    public Card getCard(int index){
        return cards.getItem(index);
    }

    //Mostrar cartas del tableau
    @Override
    public String toString(){
        return cards.toString();
    }
}