package logicPack;

import java.util.Scanner;

public class MainLogic {
    public static void main(String args[]) {
        System.out.println("Ejecutando Logica de Eight Off");

        //Iniciar objeto logico
        EightOffLogic logic = new EightOffLogic();
        Scanner sc = new Scanner(System.in);
        String op = "";

        //Repetir ciclo de juego hasta que el juego termine
        while(logic.isGameOver() == false){
            //Mostrar datos de juego
            System.out.println(logic.getReserve().toString() + "\n");
            System.out.println(logic.getTableaus().toString());
            System.out.println(logic.getFoundations().toString());

            //Ingresar opcion de juego
            System.out.println("Ingresar movimiento de juego: ");
            System.out.println("1. Mover cartas entre Tableau.");
            System.out.println("2. Mover carta de Tableau a Reserve.");
            System.out.println("3. Mover carta de Reserve a Tableau.");
            System.out.println("4. Mover carta de Tableau a Foundation.");
            System.out.println("5. Mover carta de Reserve a Foundation.");
            System.out.print(">>>> ");
            op = sc.nextLine();

            //Elegir opcion
            System.out.print("\n");
            switch(op){
                case "1":
                    System.out.println("-- -- Mover cartas entre Tableau -- --");
                    //Tableau Origen
                    System.out.print("-) Tableau Origen: ");
                    int origin = Integer.parseInt(sc.nextLine());

                    //Tableau Destino
                    System.out.print("-) Tableau Destino: ");
                    int destination = Integer.parseInt(sc.nextLine());

                    //Ejecutar accion
                    logic.moveTableauToTableau(origin, destination);

                    break;

                case "2":
                    System.out.println("-- -- Mover carta de Tableau a Reserve -- --");
                    //Tableau Origen
                    System.out.print("-) Tableau Origen: ");
                    int origin2 = Integer.parseInt(sc.nextLine());

                    //Reserve Destino
                    System.out.print("-) Reserve Destino: ");
                    int destination2 = Integer.parseInt(sc.nextLine());

                    //Ejecutar accion
                    logic.moveTableauToReserve(origin2, destination2);
                    break;

                case "3":
                    System.out.println("-- -- Mover carta de Reserve a Tableau -- --");
                    //Reserve Origen
                    System.out.print("-) Reserve Origen: ");
                    int origin3 = Integer.parseInt(sc.nextLine());

                    //Tableau Destino
                    System.out.print("-) Tableau Destino: ");
                    int destination3 = Integer.parseInt(sc.nextLine());

                    //Ejecutar accion
                    logic.moveReserveToTableau(origin3, destination3);
                    break;

                case "4":
                    System.out.println("-- -- Mover carta de Tableau a Foundation -- --");
                    //Tableau Origen
                    System.out.print("-) Tableau Origen: ");
                    int origin4 = Integer.parseInt(sc.nextLine());

                    //Ejecutar accion
                    logic.moveTableauToFoundation(origin4);
                    break;

                case "5":
                    System.out.println("-- -- Mover carta de Reserve a Foundation -- --");
                    //Reserve Origen
                    System.out.print("-) Reserve Origen: ");
                    int origin5 = Integer.parseInt(sc.nextLine());

                    //Ejecutar accion
                    logic.moveReserveToFoundation(origin5);
                    break;

                default:
                    System.out.println("No Existente");
                    break;
            }

            //Determinar si el juego termino
            logic.analyzeIfFoundationsFilled();
            System.out.println("--- --- --- --- --- --- --- --- --- --- --- --- \n");
        }

        if(logic.isGameOver()){
            System.out.println("JUEGO TERMINADO!!!!!!!");
        }
    }
}