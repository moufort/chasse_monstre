package javafx;

import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import main.java.fr.univlille.iutinfo.utils.Subject;
import map.Cell;
import map.Coordinate;

/*
 * 
 * CLASSE QUI RENVOIT UN RECTANGLE SERVANTS à AFFICHER UNE CASE
 * 
 */

public class Case extends Subject{

    private Cell cell;
    private GraphicMazes gm;

    /** Constructeur de la clase Case
     * @param cell une cell d'un labyrinthe
     * @param gm un GraphicMazes auquel la case est rattacher
     */
    public Case(Cell cell, GraphicMazes gm){
        this.cell = cell;
        this.gm = gm;
        attach(gm);
    }

    /**Crée un Node contenant un rectangle de couleur
     * @param color La Couleur du rectangle
     * @return Un Node du rectangle
     */
    public static Node showRectangleCase(Color color){
        Rectangle square = createSquare();
        square.setFill(color);
        return square;
    }

    /**Crée un Node contenant un StackPane avec un rectangle de couleur et un texte au millieu
     * @param color La Couleur du rectangle
     * @param titre Le texte au centre du rectangle
     * @return Un Node du StackPane
     */
    public static Node showStackPaneNode(Color color, String titre){
        Rectangle square = createSquare();
        square.setFill(color);
        
        Label l = new Label(titre);

        StackPane stack = new StackPane();
        stack.getChildren().addAll(square, l);
        return stack;
    }

    /** Permet de crée un Rectangle, base de toutes les cases
     * @return Un Rectangle, correspondant a une case avec sa taille et sa position en paramètre
     */
    public static Rectangle createSquare(){
        Rectangle square = new Rectangle();
        square.setX(0);
        square.setY(0);
        square.setWidth(25.0f);
        square.setHeight(25.0f);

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
    public Node showCase(boolean cliquable){
        Node n = null;

        if(cell == null || cell.getState() == null){
            n = showRectangleCase(Color.BLACK);
        }else{
            for(CaseInfo c : CaseInfo.values()){
                if(c.getCellInfo().equals(cell.getState())){
                    if(c.equals(CaseInfo.EMPTY) && cell.getMonsterTurn() > 0){
                        n = showStackPaneNode(Color.LIGHTBLUE, "" + cell.getMonsterTurn());
                    }else{
                       n = showStackPaneNode(c.getColor(), c.getTitle()); 
                    }
                    
                }
            } 
        }

        if(cell.getCoordinate().equals(gm.getShootedCase())){
            n = showShootedCase(n);
        }

        if(cliquable){
            n.setOnMouseClicked(e -> {
                clickCaseAction(e);
            });
        }
        return n;
    }

    /** Fait joue le Monstre ou je Chasseur lors d'un clique sur une case
     * @param e un MouseEvent d'un clique sur la case
     */
    public void clickCaseAction(MouseEvent e){
        Coordinate c;
        if(Launch.game.getTurn().equals(Main.MONSTER)){
            c = new Coordinate(Launch.game.getMonster().getCoord().getRow(), Launch.game.getMonster().getCoord().getCol());
            if(Launch.game.getMonster().isValidMove(this.cell.getCoordinate())){
                // notifyObservers(c);
                gm.modifyLabyrinthe(c);
                Launch.game.setTurn(Main.HUNTER);

                Launch.game.showMaze(Main.MONSTER,false);
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e1) {
                    e1.printStackTrace();
                }
                Show.nextTurn(Main.HUNTER);
            }
        }else{
            c = this.cell.getCoordinate();
            if(Launch.game.getHunter().shoot(c)){
                gm.setShootedCase(c);
                Launch.game.setTurn(Main.MONSTER);
                Launch.game.showMaze(Main.HUNTER,false);
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e1) {
                    e1.printStackTrace();
                }
                Show.nextTurn(Main.MONSTER);
            } 
        }
    }
}
