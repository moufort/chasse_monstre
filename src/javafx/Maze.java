package javafx;

import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import map.Mazes;

/*
 * 
 * CLASSE QUI RENVOIE UNE VBOX CONTENANT TOUTES LES CASE POUR AFFICHER LE LABYRINTHE COMPLET
 * AUSSI LA OU ON GERE LES EVENEMENTS SUR LES CASE
 * 
 */

public class Maze {

    private Mazes maze;

    public Maze(Mazes maze){
        this.maze = maze;
    }
    
    public VBox GraphicMazes(String player, Mazes maze){
        VBox v;
        if(player.equals("Monster")){
            v = GraphicMazesMonster();
        }else{
            v = GraphicMazesHunter();
        }

        return v;
    }

    public VBox GraphicMazesMonster(){
        VBox v = new VBox();
        HBox h;
        for(int i = 0; i < maze.getHeight(); i++){
            h = new HBox();
            for(int j = 0 ;j < maze.getWidth(); j++){
                // System.out.println("2 CHECK");
                h.getChildren().add(new Case(maze.getCell(j,i)).showCase());
                // h.getChildren().get(j).setOnMouseClicked(e -> {
                //     // Stage stage = new Stage();
                //     System.out.println(e.getTarget());
                //     // stage.setTitle("Test");
                //     // stage.setScene(new Scene(new Label(e.toString())));
                //     // stage.show();
                // });
            }
            System.out.println("1 CHECK");
            v.getChildren().add(h);
        }
        return v;
    }

    public VBox GraphicMazesHunter(){
        VBox v = new VBox();
        HBox h;
        for(int i = 0; i < maze.getHeight(); i++){
            h = new HBox();
            for(int j = 0 ;j < maze.getWidth(); j++){
                h.getChildren().add(new Case(maze.getCell(j,i)).showCase());
            }
            v.getChildren().add(h);
        }
        return v;
    }
}
