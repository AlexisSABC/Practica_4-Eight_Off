module work.guiPack {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    requires java.smartcardio;

    opens guiPack to javafx.fxml;
    exports guiPack;
}