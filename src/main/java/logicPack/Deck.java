package logicPack;

import collectionsPack.DoubleCircleList;

public class Deck {
    //Lista de carta
    private DoubleCircleList<Card> deck;

    //Inicializar mazo
    public Deck(){
        //Inicializar lista
        deck = new DoubleCircleList<>();

        //Crear mazo
        generateDeck();
    }

    //Crear mazo
    private void generateDeck(){
        for(int i = 1; i <= 4; i++){
            for(int j = 1; j <= 13; j++){
                //Determinar tipo de palo
                String suit = "";
                switch(i){
                    case 1:
                        suit = "Pica";
                        break;

                    case 2:
                        suit = "Corazon";
                        break;

                    case 3:
                        suit = "Trebol";
                        break;

                    case 4:
                        suit = "Diamante";
                        break;
                }

                //Crear objeto Card
                Card card = new Card(j, suit);

                //Agregar a lista
                deck.addEnd(card);
            }
        }
    }

    //Remover cartas del mazo
    public Card removeCard(int index){
        return deck.remove(index);
    }

    //Regresar mazo
    public DoubleCircleList<Card> getDeck(){
        return deck;
    }
}