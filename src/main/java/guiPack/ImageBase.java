package guiPack;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class ImageBase {
    //Objeto ImageView
    private ImageView baseView;

    //Construir imagen base
    public ImageBase(String path, int size, int x, int y){
        buildImageBase(path, size, x, y);
    }

    //Construir imagen
    private void buildImageBase(String path, int size, int x, int y){
        Image baseIMG = new Image("file:" + path);
        baseView = new ImageView(baseIMG);
        baseView.setFitWidth(size);
        baseView.setPreserveRatio(true);
        baseView.setTranslateX(x);
        baseView.setTranslateY(y);
    }

    //Regresar ImageView
    public ImageView getBaseView(){
        return baseView;
    }
}