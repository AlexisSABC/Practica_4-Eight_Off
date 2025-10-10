package logicPack;

import java.util.ArrayList;

public class Reserve {
    //Contenedor de cartas
    private Card[] reservedCards;

    //Inicializar contenedor
    public Reserve(){
        //Inicializar contenedor
        reservedCards = new Card[8];
    }

    //Agregar elementos al contenedor
    public boolean add(Card card, int index){
        boolean addedCard = false;

        if(reservedCards.length <= 8){
            if(reservedCards[index] != null){
                reservedCards[index] = card;
                addedCard = true;
            }
        }

        return addedCard;
    }

    //Eliminar un elemento de una pocision especifica
    public Card remove(int index){
        Card deletedCard = null;

        if(reservedCards.length <= 8){
            if(reservedCards[index] != null){
                deletedCard = reservedCards[index];
                reservedCards[index] = null;
            }
        }

        return deletedCard;
    }
}