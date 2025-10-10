package logicPack;

public class Card implements Comparable<Card>{
    //Atributos de carta
    private int valor; //Valor numerico de la carta
    private String suit; //Palo de la carta

    //Construir carta
    public Card(int valor, String suit){
        this.valor = valor;
        this.suit = suit;
    }

    //Getters
    public int getValor(){
        return valor;
    }

    public String getSuit(){
        return suit;
    }

    @Override
    public String toString() {
        return valor + " de " + suit;
    }

    //Comparar dos cartas
    public int compareTo(Card o) {
        //Determinar carta de mayor valor
        return this.getValor() - o.getValor();
    }
}
