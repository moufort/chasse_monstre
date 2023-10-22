package javafx;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class Case extends Application {

    public static Stage stage;

    @Override
    public void start(Stage arg0) throws Exception {
        stage = new Stage();
        showMonsterCase();
    }

    public static void main(String[] args) {
        Application.launch(args);
    }

    public void showEmptyCase(){
        Rectangle square = createSquare();
        square.setFill(Color.LIGHTBLUE);
        stage.setScene(new Scene(new VBox(square)));
        stage.show();
    }

    public void showWallCase(){
        Rectangle square = createSquare();
        square.setFill(Color.GREY);
        stage.setScene(new Scene(new VBox(square)));
        stage.show();
    }

    public void showMonsterCase(){
        Rectangle square = createSquare();
        square.setFill(Color.LIGHTBLUE);
        
        Label l = new Label("M");
        // l.setStyle("");

        StackPane stack = new StackPane();
        stack.getChildren().addAll(square,l);

        stage.setScene(new Scene(stack));
        stage.show();
    }

    public void showHunterCase(){
        Rectangle square = createSquare();
        square.setFill(Color.LIGHTBLUE);
        
        Label l = new Label("H");

        StackPane stack = new StackPane();
        stack.getChildren().addAll(square,l);
        
        stage.setScene(new Scene(stack));
        stage.show();
    }

    public void showExitCase(){
        Rectangle square = createSquare();
        square.setFill(Color.LIGHTBLUE);
        
        Label l = new Label("E");

        StackPane stack = new StackPane();
        stack.getChildren().addAll(square,l);
        
        stage.setScene(new Scene(stack));
        stage.show();
    }

    public void showNumerotedCase(int turn){
        Rectangle square = createSquare();
        square.setFill(Color.LIGHTBLUE);
        
        Label l = new Label(""+turn);

        StackPane stack = new StackPane();
        stack.getChildren().addAll(square,l);
        
        stage.setScene(new Scene(stack));
        stage.show();
    }

    public Rectangle createSquare(){
        Rectangle square = new Rectangle();
        square.setX(150.0f);
        square.setY(150.0f);
        square.setWidth(100.0f);
        square.setHeight(100.0f);

        return square;
    }
    
}
