package javafx;

import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import map.Coordinate;
import map.Mazes;
import map.Cell;
import player.Player;

/*
 * 
 * CLASSE QUI RENVOIE UNE VBOX CONTENANT TOUTES LES CASE POUR AFFICHER LE LABYRINTHE COMPLET
 * AUSSI LA OU ON GERE LES EVENEMENTS SUR LES CASE
 * 
 */

public class GraphicMazes {

    private Mazes maze;

    /*
     * Permet d'initialiser une instance de la classe
     */
    public GraphicMazes(Mazes maze){
        this.maze = maze;
    }
    
    /*
     *  Permet de choisir quel vue afficher, mostre ou hunter
     */
    public VBox makeGraphicMazes(Mazes maze){
        VBox v;
        if(main.getTurn().equals(main.MONSTER)){
            v = makeGraphicMazesMonster();
        }else{
            v = makeGraphicMazesHunter();
        }

        return v;
    }

    /*
     * Permet d'afficher la vue du monstre
     */
    public VBox makeGraphicMazesMonster(){
        VBox v = new VBox();
        HBox h;
        for(int i = 0; i < 2 * maze.getHeight() + 1; i++){
            h = new HBox();
            for(int j = 0 ;j < 2 * maze.getWidth() + 1; j++){
                if(main.getMonster().getMaze()[j][i]){
                    h.getChildren().add(new Case(maze.getCell(j,i)).showCase());
                }else{
                    h.getChildren().add(new Case(new Cell(new Coordinate(j,i))).showCase());
                }
                
            }
            v.getChildren().add(h);
        }
        return v;
    }

    /*
     *  Permet d'afficher la vue du Hunter
     * (PEUT ETRE FUSIONNABLE AVEC LA FONCTION CI DESSUS)
     */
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
