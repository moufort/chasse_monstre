package javafx;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import map.Mazes;
import player.*;

/*
 * 
 * CLASSE PRINCIPALE, EQUIVALENT AU MENU
 * 
 */
public class Game{

    public static final String MONSTER = "Monster";
    public static final String HUNTER = "Hunter";

    private static int nbTurn = 0;
    private GraphicMazes m;

    private static String turn;

    private static Monster monster;
    private static Hunter hunter;
    private Mazes maze;

    /** Cette fonction démarre le programme du jeu
     */
    public void start() throws Exception {
        showMenu();
    }

    /** Permet le changement de joueur aprés que l'un est joué son tour
     * @param player Un String désignant si c'est le Monstre ou le Chasseur qui joue
     */
    public void nextTurn(String player){
        VBox v = new VBox(3);
        v.setPadding(new Insets (3 , 3 , 3 , 3));
        v.setAlignment(Pos.CENTER);
        Label label = new Label("C'est au tour du " + player + "\n Cliquez sur la fenêtre quand vous êtes prêt");
        v.getChildren().addAll(label);
        Show.showStage(new Scene(v),"changement de joueur");

        v.setOnMouseClicked(e -> {
            if(player.equals(MONSTER)){
                showMaze(MONSTER);
            }else{
                showMaze(HUNTER);
            }
        });
    }

    /** Permet d'afficher un labyrinthe
     * @param player Un String désignant si il faut afficher le labyrinthe du monstre ou du chasseur
     */
    public void showMaze(String player){
        m.makeGraphicMazes(player);
    }

    /** Permet d'afficher la section paramètre du menu (encore vide pour l'instant)
     */
    public void showParam(){}

    /** Permet d'afficher le menu de départ
     */
    public void showMenu(){
        VBox v = new VBox(3);
        v.setPadding(new Insets (3 , 3 , 3 , 3));
        v.setAlignment(Pos.CENTER);
        Label label = new Label("Menu");
        Button jouer = new Button("Jouer");
        Button param = new Button("Paramètres");

        jouer.setOnMousePressed(e -> {
            showJouer();;
        });
        param.setOnMouseClicked(e -> {
            showParam();
        });

        v.getChildren().addAll(label,jouer,param);

        Show.showStage(new Scene(v), "MonsterHunter");
    }
    
    /** Permet de jouer une partie
     */
    public void showJouer(){
        maze = new Mazes(3, 3);
        monster = new Monster(maze.printMaze());
        m = new GraphicMazes(maze);
        monster.initialize(maze);
        hunter = new Hunter(maze);
        turn = MONSTER;
        nextTurn(MONSTER);
    }
    
    public static Monster getMonster() {
        return monster;
    }

    public static Hunter getHunter() {
        return hunter;
    }

    public static String getTurn() {
        return turn;
    }

    public static void setTurn(String turn) {
        Game.turn = turn;
    }

    public static int getNbTurn() {
        return nbTurn;
    }

    public static void setNbTurn(int nbTurn) {
        Game.nbTurn = nbTurn;
    }
}