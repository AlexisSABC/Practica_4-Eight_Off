package logicPack;

import java.util.ArrayList;

public class FoundationDeck {
    //Coleccion de Foundaions
    private ArrayList<Foundation> foundations;

    //Inicializar elementos
    public FoundationDeck(){
        //Crear 4 foundations
        foundations = new ArrayList<>();
        foundations.add(new Foundation("Pica"));
        foundations.add(new Foundation("Corazon"));
        foundations.add(new Foundation("Trebol"));
        foundations.add(new Foundation("Diamante"));
    }

    //Agregar cartas en funcion de su palo
    public void addToFoundations(Card card){
        for(int i = 0; i < 4; i++){
            if(foundations.get(i).getSuit().equals(card.getSuit())){
                foundations.get(i).add(card);
            }
        }
    }

    //Recuperar foundations
    public ArrayList<Foundation> getFoundations(){
        return foundations;
    }

    //Mostrar los 4
    @Override
    public String toString(){
        String allData = "";

        for(int i = 0; i < foundations.size(); i++){
            allData = allData + "Foundation " + (i + 1) + ": " + foundations.get(i).toString() + "\n";
        }

        return allData;
    }
}