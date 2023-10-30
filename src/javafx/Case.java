package javafx;

import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import map.Cell;
import map.CellInfo;
import map.Coordinate;

/*
 * 
 * CLASSE QUI RENVOIT UN RECTANGLE SERVANTS à AFFICHER UNE CASE
 * 
 */

public class Case{

    private Cell cell;

    /*
     * Permet d'initialiser une case
     */
    public Case(Cell cell){
        this.cell = cell;
    }

    /*
     *  Permet de retourner une Case déssiner pour des case vides
     */
    public static Node showEmptyCase(){
        Rectangle square = createSquare();
        square.setFill(Color.LIGHTBLUE);
        return square;
    }

    /*
     *  Permet de retourner une Case déssiner pour des case Mur
     */
    public static Node showWallCase(){
        Rectangle square = createSquare();
        square.setFill(Color.GREY);
        return square;
    }

    /*
     *  Permet de retourner une Case déssiner pour des case Monstre
     */
    public static Node showMonsterCase(){
        Rectangle square = createSquare();
        square.setFill(Color.LIGHTBLUE);
        
        Label l = new Label("M");

        StackPane stack = new StackPane();
        stack.getChildren().addAll(square,l);
        return stack;
    }

    /*
     *  Permet de retourner une Case déssiner pour des case Hunter
     */
    public static Node showHunterCase(){
        Rectangle square = createSquare();
        square.setFill(Color.LIGHTBLUE);
        
        Label l = new Label("H");

        StackPane stack = new StackPane();
        stack.getChildren().addAll(square,l);
        return stack;
    }

    /*
     *  Permet de retourner une Case déssiner pour des case Exit
     */
    public static Node showExitCase(){
        Rectangle square = createSquare();
        square.setFill(Color.LIGHTBLUE);
        
        Label l = new Label("E");

        StackPane stack = new StackPane();
        stack.getChildren().addAll(square,l);
        return stack;
    }

    /*
     *  Permet de retourner une Case déssiner pour des case numeroter
     */
    // public static Node showNumerotedCase(int turn){
    //     Rectangle square = createSquare();
    //     gc.setFill(Color.LIGHTBLUE);
        
    //     Label l = new Label(""+turn);

    //     StackPane stack = new StackPane();
    //     stack.getChildren().addAll(gc,l);
        // return stack;
    // }

    /*
     * Permet de retourner une Case déssiner pour des case inconnus
     */
    public static Node showUnknowCase(){
        Rectangle square = createSquare();
        square.setFill(Color.BLACK);
        return square;
    }

    /*
     * Permet de crée un Rectangle, base de toutes les cases
     */
    public static Rectangle createSquare(){
        Rectangle square = new Rectangle();
        square.setX(0);
        square.setY(0);
        square.setWidth(50.0f);
        square.setHeight(50.0f);

        return square;
    }
    
    /*
     * Permet de retourner une case cliquable avec les info de la cellule.
     */
    public Node showCase(){
        Node n;
        // if(cell.getState().equals(CellInfo.EMPTY)){
        //     n = showEmptyCase();
        // }else if(cell.getState().equals(CellInfo.WALL)){
        //     n = showWallCase();
        // }else if(cell.getState().equals(CellInfo.MONSTER)){
        //     n = showMonsterCase();
        // }else if(cell.getState().equals(CellInfo.HUNTER)){
        //     n = showHunterCase();
        // }else if(cell.getState().equals(CellInfo.EXIT)){
        //     n = showExitCase();
        // }else{
        //     n = showUnknowCase();
        // }

        switch (cell.getState()) {
            case EMPTY:
                n = showEmptyCase();
                break;
            case WALL:
                n = showWallCase();
                break;
            case MONSTER:
                n = showMonsterCase();
                break;
            case HUNTER:
                n = showHunterCase();
                break;
            case EXIT:
                n = showExitCase();
                break;
            default: 
                n = showUnknowCase();

        }

        n.setOnMouseClicked(e -> {
            System.out.println("row: " + cell.getCoordinate().getRow() + " col: " + cell.getCoordinate().getCol() + "   " + cell.getState().name());
            if(main.getTurn().equals(main.MONSTER)){
                System.out.println("5");
                main.getMonster().play();
            }
        });

        return n;
    }
}
