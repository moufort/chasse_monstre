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
    private static String turn;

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
        maze.printMaze();
        monster = new Monster();
        monster.initialize(maze);
        turn = MONSTER;
        showMaze();
        // showMenu();
    }

    /*
     * Permet de lancer le jeu
     */
    public static void main(String[] args) {
        Application.launch(args);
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
        nextTurn(MONSTER);
    }

    /*
     * Permet d'afficher la section paramétre du menu
     */
    public void showParam(){}

    /*
     * Permet de montrer le jeu du monstre
     */
    public void showMonster(){
        showMaze();
    }

    /*
     * Permet de montrer le jeu du chasseur
     */
    public void showHunter(){
        showMaze();
    }

    /*
     * Permet d'afficher une scene et un titre à l'écran
     */
    public void showStage(Scene scene, String title){
        stage.setTitle(title);
        stage.setScene(scene);
        stage.show();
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

    // public void showMaze(String player){
    //     VBox v = new VBox(maze.getWidth());
    //     HBox h = new HBox(maze.getHeight());
    //     Canvas canvas = new Canvas (300, 300);

    //     for(int i = 0; i<maze.getWidth(); i++){
    //         for(int j = 0; j<maze.getHeight(); j++){
    //             Case c = new Case(maze.getCell(i, j), i,j);
    //             h.getChildren().add(c);
    //         }
    //         v.getChildren().add(h);
    //     }
    //     v.getChildren().add(canvas);
    //     showStage(new Scene(v),"Maze");

    // }

    /*
     * Permet d'afficher un labyrinthe
     */
    public void showMaze(){
        GraphicMazes m = new GraphicMazes(maze);
        VBox v = m.makeGraphicMazes(maze);
        Scene scene = new Scene(v);
        showStage(scene, "bite");
    }

    public static Monster getMonster() {
        return monster;
    }

    public static String getTurn() {
        return turn;
    }
}