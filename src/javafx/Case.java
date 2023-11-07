package javafx;

import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import map.Cell;
import map.Coordinate;

/*
 * 
 * CLASSE QUI RENVOIT UN RECTANGLE SERVANTS à AFFICHER UNE CASE
 * 
 */

public class Case{

    private Cell cell;
    private GraphicMazes gm;
    private boolean hasBeenShooted = false;

    /** Constructeur de la clase Case
     * @param cell une cell d'un labyrinthe
     * @param gm un GraphicMazes auquel la case est rattacher
     */
    public Case(Cell cell, GraphicMazes gm){
        this.cell = cell;
        this.gm = gm;
    }

    /** Permet de retourner une Case déssiner pour des cases vides
     * @return Un Node, correspondant a la case pour l'utiliser dans des HBox
     */
    public static Node showEmptyCase(){
        Rectangle square = createSquare();
        square.setFill(Color.LIGHTBLUE);
        return square;
    }

    /** Permet de retourner une Case déssiner pour des cases Mur
     * @return Un Node, correspondant a la case pour l'utiliser dans des HBox
     */
    public static Node showWallCase(){
        Rectangle square = createSquare();
        square.setFill(Color.GREY);
        return square;
    }

    /** Permet de retourner une Case déssiner pour des cases Monstre
     * @return Un Node, correspondant a la case pour l'utiliser dans des HBox
     */
    public static Node showMonsterCase(){
        Rectangle square = createSquare();
        square.setFill(Color.LIGHTBLUE);
        
        Label l = new Label("M");

        StackPane stack = new StackPane();
        stack.getChildren().addAll(square,l);
        return stack;
    }

    /** Permet de retourner une Case déssiner pour des cases Hunter
     * @return Un Node, correspondant a la case pour l'utiliser dans des HBox
     */
    public static Node showHunterCase(){
        Rectangle square = createSquare();
        square.setFill(Color.LIGHTBLUE);
        
        Label l = new Label("H");

        StackPane stack = new StackPane();
        stack.getChildren().addAll(square,l);
        return stack;
    }

    /** Permet de retourner une Case déssiner pour des cases Exit
     * @return Un Node, correspondant a la case pour l'utiliser dans des HBox
     */
    public static Node showExitCase(){
        Rectangle square = createSquare();
        square.setFill(Color.LIGHTBLUE);
        
        Label l = new Label("E");

        StackPane stack = new StackPane();
        stack.getChildren().addAll(square,l);
        return stack;
    }

    /** Permet de retourner une Case déssiner pour des cases numeroter
     * @param 
     * @return Un Node, correspondant a la case pour l'utiliser dans des HBox
     */
    public static Node showNumerotedCase(int turn){
        Rectangle square = createSquare();
        square.setFill(Color.LIGHTBLUE);
        
        Label l = new Label(""+turn);

        StackPane stack = new StackPane();
        stack.getChildren().addAll(square, l);
        return stack;
    }

    /** Permet de retourner une Case déssiner pour des cases inconnus
     * @return Un Node, correspondant a la case pour l'utiliser dans des HBox
     */
    public static Node showUnknowCase(){
        Rectangle square = createSquare();
        square.setFill(Color.BLACK);
        return square;
    }

    /** Permet de crée un Rectangle, base de toutes les cases
     * @return Un Rectangle, correspondant a une case avec sa taille et sa position en paramètre
     */
    public static Rectangle createSquare(){
        Rectangle square = new Rectangle();
        square.setX(0);
        square.setY(0);
        square.setWidth(50.0f);
        square.setHeight(50.0f);

        return square;
    }

    public static Node showShootedCase(Node node){
        Rectangle square = createSquare();
        square.setFill(Color.RED);
        square.setOpacity(0.3);

        StackPane stack = new StackPane();
        stack.getChildren().addAll(node, square);

        return stack;
    }

    /** Permet de retourner une case cliquable à partir des info de la cellule
     * @return Un Node, correspondant a la case pour l'utiliser dans des HBox
     */
    public Node showCase(){
        Node n;

        if(cell == null || cell.getState() == null){
            n = showUnknowCase();
        }else{
           switch (cell.getState()) {
                case EMPTY:
                    if(cell.getMonsterTurn() > 0 ){
                        n = showNumerotedCase(cell.getMonsterTurn());
                    }else{
                        n = showEmptyCase();
                    }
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
        }

        if(hasBeenShooted){
            n = showShootedCase(n);
        }

        

        n.setOnMouseClicked(e -> {
            clickCaseAction(e);
        });

        // n.setOnKeyPressed(e -> {
        //     keyPressedAction(e);
        // });

        return n;
    }

    /** Fait joue le Monstre ou je Chasseur lors d'un clique sur une case
     * @param e un MouseEvent d'un clique sur la case
     */
    public void clickCaseAction(MouseEvent e){
        // System.out.println("row: " + cell.getCoordinate().getRow() + " col: " + cell.getCoordinate().getCol() + "   " + cell.getState().name());
        Coordinate c;
        if(Launch.game.getTurn().equals(Game.MONSTER)){
            c = new Coordinate(Launch.game.getMonster().getCoord().getRow(), Launch.game.getMonster().getCoord().getCol());
            if(Launch.game.getMonster().play(this.cell.getCoordinate())){
                gm.modifyLabyrinthe(c);
                Launch.game.setTurn(Game.HUNTER);
                Launch.game.nextTurn(Game.HUNTER);
            }
        }else{
            c = this.cell.getCoordinate();
            if(Launch.game.getHunter().shoot2(c)){
                // gm.modifyHunterLabyrinthe(c);
                Launch.game.setTurn(Game.MONSTER);
                Launch.game.nextTurn(Game.MONSTER);
                // this.gm.getMaze().getCell(cell.getCoordinate().getCol(), cell.getCoordinate().getRow()).hasBeenShooted = true;
            } 
        }
    }

    // public void keyPressedAction(KeyEvent e){
    //     // if(e.getCharacter()){
    //         System.out.println(e.getCharacter());
    //     // }
    // }
}
