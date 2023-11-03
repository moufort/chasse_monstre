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

    private int nbTurn = 0;
    private GraphicMazes m;

    private String turn;

    private Monster monster;
    private Hunter hunter;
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
            initializeGame();;
        });
        param.setOnMouseClicked(e -> {
            showParam();
        });

        v.getChildren().addAll(label,jouer,param);

        Show.showStage(new Scene(v), "MonsterHunter");
    }
    
    /** Permet d'initialiser une partie
     */
    public void initializeGame(){
        maze = new Mazes(3, 3);
        monster = new Monster(maze.printMaze());
        m = new GraphicMazes(maze);
        monster.initialize(maze);
        hunter = new Hunter(maze);
        turn = MONSTER;
        nextTurn(MONSTER);
    }
    
    public Monster getMonster() {
        return monster;
    }

    public Hunter getHunter() {
        return hunter;
    }

    public String getTurn() {
        return turn;
    }

    public void setTurn(String turn) {
        this.turn = turn;
    }

    public int getNbTurn() {
        return nbTurn;
    }

    public void setNbTurn(int nbTurn) {
        this.nbTurn = nbTurn;
    }
}