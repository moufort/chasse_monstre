package javafx;

import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import map.Cell;
import map.CellInfo;

/*
 * 
 * CLASSE QUI RENVOIT UN RECTANGLE SERVANTS à AFFICHER UNE CASE
 * 
 */

public class Case{

    private Cell cell;

    public Case(Cell cell){
        this.cell = cell;
    }

    public static Node showEmptyCase(){
        Rectangle square = createSquare();
        square.setFill(Color.LIGHTBLUE);
        return square;
    }

    public static Node showWallCase(){
        Rectangle square = createSquare();
        square.setFill(Color.GREY);
        return square;
    }

    public static Node showMonsterCase(){
        Rectangle square = createSquare();
        square.setFill(Color.LIGHTBLUE);
        
        Label l = new Label("M");

        StackPane stack = new StackPane();
        stack.getChildren().addAll(square,l);
        return stack;

    }

    public static Node showHunterCase(){
        Rectangle square = createSquare();
        square.setFill(Color.LIGHTBLUE);
        
        Label l = new Label("H");

        StackPane stack = new StackPane();
        stack.getChildren().addAll(square,l);
        return stack;
    }

    public static Node showExitCase(){
        Rectangle square = createSquare();
        square.setFill(Color.LIGHTBLUE);
        
        Label l = new Label("E");

        StackPane stack = new StackPane();
        stack.getChildren().addAll(square,l);
        return stack;
    }

    // public static Node showNumerotedCase(int turn){
    //     Rectangle square = createSquare();
    //     gc.setFill(Color.LIGHTBLUE);
        
    //     Label l = new Label(""+turn);

    //     StackPane stack = new StackPane();
    //     stack.getChildren().addAll(gc,l);
        // return stack;
    // }

    public static Node showUnknowCase(){
        Rectangle square = createSquare();
        square.setFill(Color.BLACK);
        return square;
    }

    public static Rectangle createSquare(){
        Rectangle square = new Rectangle();
        square.setX(0);
        square.setY(0);
        square.setWidth(50.0f);
        square.setHeight(50.0f);

        return square;
    }
    
    public Node showCase(){
        Node n;
        if(cell.getState().equals(CellInfo.EMPTY)){
            n = showEmptyCase();
        }else if(cell.getState().equals(CellInfo.WALL)){
            n = showWallCase();
        }else if(cell.getState().equals(CellInfo.MONSTER)){
            n = showMonsterCase();
        }else if(cell.getState().equals(CellInfo.HUNTER)){
            n = showHunterCase();
        }else if(cell.getState().equals(CellInfo.EXIT)){
            n = showExitCase();
        }else{
            n = showUnknowCase();
        }

        n.setOnMouseClicked(e -> {
            System.out.println("row: " + cell.getCoordinate().getRow() + " col: " + cell.getCoordinate().getCol() + "   " + cell.getState().name());
        });

        return n;
    }
}
