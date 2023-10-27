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

public class GraphicMazes {

    private Mazes maze;

    public GraphicMazes(Mazes maze){
        this.maze = maze;
    }
    
    public VBox makeGraphicMazes(String player, Mazes maze){
        VBox v;
        if(player.equals("Monster")){
            v = makeGraphicMazesMonster();
        }else{
            v = makeGraphicMazesHunter();
        }

        return v;
    }

    public VBox makeGraphicMazesMonster(){
        VBox v = new VBox();
        HBox h;
        for(int i = 0; i < 2 * maze.getHeight() + 1; i++){
            h = new HBox();
            for(int j = 0 ;j < 2 * maze.getWidth() + 1; j++){
                h.getChildren().add(new Case(maze.getCell(j,i)).showCase());
            }
            v.getChildren().add(h);
        }
        return v;
    }

    public VBox makeGraphicMazesHunter(){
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
