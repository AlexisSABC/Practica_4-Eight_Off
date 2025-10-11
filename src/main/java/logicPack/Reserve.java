package logicPack;

public class Reserve {
    //Contenedor de cartas
    private Card[] reservedCards;

    //Inicializar contenedor
    public Reserve(){
        //Inicializar contenedor
        reservedCards = new Card[8];
    }

    //Agregar elementos al contenedor
    public void add(Card card, int index){
        if(index < 8){
            reservedCards[index] = card;
        }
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

    //Recuperar cantidad de espacios ocupados
    public int getSize(){
        int size = 0;

        for(int i = 0; i < 8; i++){
            if(reservedCards[i] != null){
                size++;
            }
        }

        return size;
    }

    //Recuperar un elemento cualquiera
    public Card getCard(int index){
        return reservedCards[index];
    }

    //Mostrar cartas
    @Override
    public String toString(){
        String allData = "Reserva: ";

        for(int i = 0; i < reservedCards.length; i++){
            if(reservedCards[i] == null){
                allData = allData + "- ";
            }else{
                allData = allData +  reservedCards[i].toString() + " ";
            }
        }

        return allData;
    }
}