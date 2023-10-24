package javafx;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.scene.layout.Region;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class Rectangles extends Region{

    Rectangle square;
    private final IntegerProperty toto = new SimpleIntegerProperty(this, "toto", 0);
    
    public Rectangles(int colp, int rowp){
        // square = new Rectangle();
        // square.setX(colp * 15.0f);
        // square.setY(rowp * 15.0f);
        // square.setWidth(15.0f);
        // square.setHeight(15.0f);
        // square.setFill(Color.RED);
        setStyle("-fx-background-color: red;");
    }

    public final void setToto(final int value) {
        toto.set(value);
    }
 
    public final int getToto() {
        return toto.get();
    }
 
    public final IntegerProperty totoProperty() {
        return toto;
    }
}
