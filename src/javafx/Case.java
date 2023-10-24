package javafx;

import javafx.application.Application;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import map.Cell;
import map.CellInfo;

public class Case extends Region{

    private Cell cell;
    private int rowp;
    private int colp;
    private GraphicsContext gc;

    // // public static Stage stage;

    // @Override
    // public void start(Stage arg0) throws Exception {
    //     stage = new Stage();
    //     // showMonsterCase();
    //     // showWallCase();
    //     // showHunterCase();
    //     // showExitCase();
    //     // showNumerotedCase(15);
    //     showEmptyCase();
    // }

    // public static void main(String[] args) {
    //     Application.launch(args);
    // }

    public Case(Cell cell, int rowp, int colp, GraphicsContext gc){
        this.cell = cell;
        this.rowp = rowp;
        this.colp = colp;
        this.gc = gc;
        showCase();
    }

    public void showEmptyCase(){
        Rectangle square = createSquare();
        square.setFill(Color.LIGHTBLUE);
    }

    public void showWallCase(){
        Rectangle square = createSquare();
        square.setFill(Color.GREY);
    }

    public void showMonsterCase(){
        Rectangle square = createSquare();
        square.setFill(Color.LIGHTBLUE);
        
        Label l = new Label("M");
        // l.setStyle("");

        StackPane stack = new StackPane();
        stack.getChildren().addAll(square,l);

    }

    public void showHunterCase(){
        Rectangle square = createSquare();
        square.setFill(Color.LIGHTBLUE);
        
        Label l = new Label("H");

        StackPane stack = new StackPane();
        stack.getChildren().addAll(square,l);
    }

    public void showExitCase(){
        Rectangle square = createSquare();
        square.setFill(Color.LIGHTBLUE);
        
        Label l = new Label("E");

        StackPane stack = new StackPane();
        stack.getChildren().addAll(square,l);
    }

    public void showNumerotedCase(int turn){
        // Rectangle square = createSquare();
        createSquare();
        gc.setFill(Color.LIGHTBLUE);
        
        Label l = new Label(""+turn);

        StackPane stack = new StackPane();
        stack.getChildren().addAll(gc,l);
    }

    public void createSquare(){
        // Rectangle square = new Rectangle();
        // square.setX(colp * 15.0f);
        // square.setY(rowp * 15.0f);
        // square.setWidth(15.0f);
        // square.setHeight(15.0f);

        gc.setFill(Color.ORANGE);
        gc.fillRect(colp * 15.0f, rowp * 15.0f, 20, 20);
        gc.setStroke(Color.BLACK);
        gc.strokeRect(colp * 15.0f, rowp * 15.0f, 20, 20);

        // return square;
    }
    
    public void showCase(){
        if(cell.getState().equals(CellInfo.EMPTY)){
            showEmptyCase();
        }else if(cell.getState().equals(CellInfo.WALL)){
            showWallCase();
        }else if(cell.getState().equals(CellInfo.MONSTER)){
            showMonsterCase();
        }else if(cell.getState().equals(CellInfo.HUNTER)){
            showHunterCase();
        }else if(cell.getState().equals(CellInfo.EXIT)){
            showExitCase();
        }
    }
}
