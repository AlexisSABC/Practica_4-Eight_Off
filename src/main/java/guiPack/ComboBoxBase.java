package guiPack;

import javafx.scene.control.ComboBox;

public class ComboBoxBase {
    //Objeto ComboBox
    private ComboBox<Integer> comboBoxBase;

    //Construir botones al crear la clase
    public ComboBoxBase(int x, int y){
        buildBox(x, y);
    }

    //Construir Button
    private void buildBox(int x, int y){
        comboBoxBase = new ComboBox<>();
        comboBoxBase.setPrefWidth(80);
        comboBoxBase.setPrefHeight(40);
        comboBoxBase.setLayoutX(x);
        comboBoxBase.setLayoutY(y);
        comboBoxBase.setStyle(
                "-fx-border-color: #000000;" +
                        "-fx-border-width: 3px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-size: 16px;" +
                        "-fx-font-family: 'Arial';"
        );
    }

    //Regresar Button
    public ComboBox<Integer> getBox(){
        return comboBoxBase;
    }
}
