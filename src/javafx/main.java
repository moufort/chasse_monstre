package javafx;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import map.Mazes;
import player.Monster;
import player.Player;

/*
 * 
 * CLASSE PRINCIPALE, EQUIVALENT AU MENU
 * 
 */
public class main extends Application{

    private static Stage stage = new Stage();
    public static final String MONSTER = "Monster";
    public static final String HUNTER = "Hunter";

    private static int nbTurn = 0;
    private GraphicMazes m;

    private static String turn;
    private static boolean aJouer;

    private static Monster monster;
    private Mazes maze;

    /*
     *  C'est le code qui est éxecuter au lancement du programme
     *  Il affiche le menu et initialize des labyrinthe pour les test pour l'instant (Je ferai la vrai javadoc plus tard)
     */
    @Override
    public void start(Stage arg0) throws Exception {


        // Dimension dimension = java.awt.Toolkit.getDefaultToolkit().getScreenSize();
        // double height = dimension.getHeight();
        // double width  = dimension.getWidth();

        // stage.setHeight(height);
        // stage.setWidth(width);

        maze = new Mazes(3, 3);
        monster = new Monster(maze.printMaze());
        m = new GraphicMazes(maze);
        monster.initialize(maze);
        turn = MONSTER;
        showJouer();
        // showMenu();
    }

    /*
     * Permet de lancer le jeu
     */
    public static void main(String[] args) {
        Application.launch(args);
    }

    

    /*
     * Permet de jouer une partie
     */
    public void showJouer(){
    //     HBox h = new HBox(2);
    //     h.setPadding(new Insets (3 , 3 , 3 , 3));
    //     h.setAlignment(Pos.CENTER);
    //     Button monster = new Button("Jouer le Monstre");
    //     Button hunter = new Button("Jouer le Chasseur");
    //     h.getChildren().addAll(monster,hunter);
    //     showStage(new Scene(h), "MonsterHunter");
        if(aJouer == false){
            showMaze(turn);
        }else{
            aJouer = false;
            
        }
        showMaze(turn);
        nextTurn(MONSTER);
    }

    /*
     * Permet de montrer le jeu du monstre
     */
    public void showMonster(){
        showMaze(turn);
    }

    /*
     * Permet de montrer le jeu du chasseur
     */
    public void showHunter(){
        showMaze(turn);
    }

    /*
     * Permet le changement de joueur aprés que l'un est joué son tour
     */
    public void nextTurn(String player){
        VBox v = new VBox(3);
        v.setPadding(new Insets (3 , 3 , 3 , 3));
        v.setAlignment(Pos.CENTER);
        Label label = new Label("C'est au tour du " + player + "\n Appuyer sur une touche quand vous êtes prêt");
        v.getChildren().addAll(label);
        showStage(new Scene(v),"changement de joueur");

        v.setOnMouseClicked(e -> {
            if(player.equals(MONSTER)){
                showMonster();
            }else{
                showHunter();
            }
        });
    }

    /*
     * Permet d'afficher un labyrinthe
     */
    public void showMaze(String player){
        VBox v = m.makeGraphicMazes(player);
        // Scene scene = new Scene(v);
        // showStage(scene, "bite");
    }

    public static Monster getMonster() {
        return monster;
    }

    public static String getTurn() {
        return turn;
    }

    public static int getNbTurn() {
        return nbTurn;
    }

    public static void setNbTurn(int nbTurn) {
        main.nbTurn = nbTurn;
    }

    public static void setaJouer(boolean aJouer) {
        main.aJouer = aJouer;
    }

    ////////////////////// Fonctions D'affichage ///////////////////////////////////////

    /*
     * Permet d'afficher la section paramétre du menu
     */
    public void showParam(){}

    /*
     * Permet d'afficher une scene et un titre à l'écran
     */
    public void showStage(Scene scene, String title){
        stage.setTitle(title);
        stage.setScene(scene);
        stage.show();
    }

    /*
     * Permet d'afficher le menu de départ
     */
    public void showMenu(){
        
        VBox v = new VBox(3);
        v.setPadding(new Insets (3 , 3 , 3 , 3));
        v.setAlignment(Pos.CENTER);
        Label label = new Label("Menu");
        Button jouer = new Button("Jouer");
        Button param = new Button("Paramétre");

        jouer.setOnMousePressed(e -> {
            showJouer();
        });
        param.setOnMouseClicked(e -> {
            showParam();
        });

        v.getChildren().addAll(label,jouer,param);

        showStage(new Scene(v), "MonsterHunter");
    }
}