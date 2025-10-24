package guiPack;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class LabelBase {
    //Objeto Button
    private Label baseLabel;

    //Construir botones al crear la clase
    public LabelBase(int sizeX, int sizeY, int x, int y){
        buildLabel(sizeX, sizeY, x, y);
    }

    //Construir Button
    private void buildLabel(int sizeX, int sizeY, int x, int y){
        baseLabel = new Label();
        baseLabel.setPrefHeight(sizeY);
        baseLabel.setPrefWidth(sizeX);
        baseLabel.setVisible(true);
        baseLabel.setLayoutX(x);
        baseLabel.setLayoutY(y);
        baseLabel.setAlignment(Pos.CENTER);
        baseLabel.setStyle("-fx-text-fill: black;");
        baseLabel.setFont(Font.font("Arial", FontWeight.BOLD, 28));
    }

    //Regresar Button
    public Label getLabel(){
        return baseLabel;
    }
}
