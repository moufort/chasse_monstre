package javafx;

import java.awt.Dimension;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import map.Mazes;

/*
 * 
 * CLASSE PRINCIPALE, EQUIVALENT AU MENU
 * 
 */
public class main extends Application{

    private static Stage stage = new Stage();
    private final String MONSTER = "Monster";
    private final String HUNTER = "Hunter";
    private Mazes maze;

    @Override
    public void start(Stage arg0) throws Exception {


        // Dimension dimension = java.awt.Toolkit.getDefaultToolkit().getScreenSize();
        // double height = dimension.getHeight();
        // double width  = dimension.getWidth();

        // stage.setHeight(height);
        // stage.setWidth(width);

        maze = new Mazes(3, 3);
        maze.printMaze();
        showMaze(MONSTER);
        // showMenu();
    }

    public static void main(String[] args) {
        Application.launch(args);
    }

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

    public void showParam(){}

    public void showMonster(){
        showMaze(MONSTER);
    }

    public void showHunter(){}

    public void showStage(Scene scene, String title){
        stage.setTitle(title);
        stage.setScene(scene);
        stage.show();
    }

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

    public void showMaze(String player){
        GraphicMazes m = new GraphicMazes(maze);
        VBox v = m.makeGraphicMazes(player, maze);
        Scene scene = new Scene(v);
        showStage(scene, player);
    }
    
}