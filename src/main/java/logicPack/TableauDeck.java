package logicPack;

import java.util.ArrayList;
import java.util.Random;

public class TableauDeck {
    //Atributos
    private ArrayList<Tableau> tableaus;
    private Random generator;

    //Inicializar todo
    public TableauDeck(){
        //Inicializar atributos
        generator = new Random();

        //Inicializar objetos Tableau
        tableaus = new ArrayList<>();
        for(int i = 0; i < 8; i++){
            Tableau t = new Tableau();
            tableaus.add(t);
        }
    }

    //Inicializar tableaus agregando cartas en tableaus aleatorios
    public boolean firstOrderTableaus(Card card){
        //Contar si ya hay 6 cartas en cada tableau
        boolean notFull = false;
        for(int i = 0; i < tableaus.size(); i++){
            if(tableaus.get(i).size() < 6){
                notFull = true;
            }
        }

        //Agregar cartas mientras no se llenen los tableaus
        if(notFull){
            //Agregar cartas a tableau
            boolean added = false;
            int index = 0;
            while(added == false){
                index = generator.nextInt(8);
                if(tableaus.get(index).size() < 6){
                    tableaus.get(index).addCard(card);
                    added = true;
                }
            }
        }

        return notFull;
    }

    //Recuperar un tableau
    public Tableau getTableau(int index){
        return tableaus.get(index);
    }

    //Mostrar los 8 Tableaus
    @Override
    public String toString(){
        String allData = "";

        for(int i = 0; i < tableaus.size(); i++){
            allData = allData + "Tableau " + (i + 1) + ": " + tableaus.get(i).toString() + "\n";
        }

        return allData;
    }
}