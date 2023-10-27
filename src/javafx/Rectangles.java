package javafx;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.scene.paint.*;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

/*
 * 
 * 
 * CLASSE DE TEST POUR AFFICHER DES RECTANGLES
 * 
 * AUCUNE VALEUR DANS LE PROJET OU LE CODE
 * 
 * 
 */

public class Rectangles extends Application{

    Rectangle square;

    @Override
    public void start(Stage arg0) throws Exception {
        Stage stage = new Stage();

        VBox v = new VBox();

        Rectangle r = createSquare();

        v.getChildren().add(r);

        Scene scene = new Scene(v);
        stage.setTitle("Test");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        Application.launch(args);
    }

    public Rectangle createSquare(){
        Rectangle square = new Rectangle();
        square.setX(150.0f);
        square.setY(150.0f);
        square.setWidth(150.0f);
        square.setHeight(150.0f);

        square.setFill(Color.BLUE);
        return square;
    }
}
