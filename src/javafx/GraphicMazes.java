package javafx;

import javafx.scene.Scene;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import map.CellInfo;
import map.Coordinate;
import map.Mazes;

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
    public VBox makeGraphicMazes(String player){
        VBox v;
        if(player.equals("Monster")){
            v = makeGraphicMazesMonster();
        }else{
            v = makeGraphicMazesHunter();
        }

        Show.showStage(new Scene(v), "jeu");

        return v;
    }

    /*
     * Permet d'afficher la vue du monstre
     */
    public VBox makeGraphicMazesMonster(){
        System.out.println("----------------------------");
        maze.printMaze();

        VBox v = new VBox();
        HBox h;
        for(int i = 0; i < 2 * maze.getHeight() + 1; i++){
            h = new HBox();
            for(int j = 0 ;j < 2 * maze.getWidth() + 1; j++){
                h.getChildren().add(new Case(maze.getCell(j,i), this).showCase());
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
        for(int i = 0; i < 2 *  Game.getHunter().getHunterMazes().getHeight() + 1; i++){
            h = new HBox();
            for(int j = 0 ;j < 2 *  Game.getHunter().getHunterMazes().getWidth() + 1 ; j++){
                h.getChildren().add(new Case(Game.getHunter().getHunterMazes().getCell(j,i), this).showCase());
            }
            v.getChildren().add(h);
        }
        return v;
    }

    public void modifyLabyrinthe(Coordinate lastMonsterCoordinate){
        maze.getCell(lastMonsterCoordinate.getCol(), lastMonsterCoordinate.getRow()).setInfo(CellInfo.EMPTY);
        maze.getCell(lastMonsterCoordinate.getCol(), lastMonsterCoordinate.getRow()).setMonsterTurn(Game.getNbTurn());
        maze.getCell(Game.getMonster().getCoord().getCol(), Game.getMonster().getCoord().getRow()).setInfo(CellInfo.MONSTER);
        Game.setNbTurn(Game.getNbTurn() + 1);
    }

    public void modifyHunterLabyrinthe(Coordinate shootingCase){
        Game.getHunter().getHunterMazes().getCell(shootingCase.getCol(), shootingCase.getRow()).setInfo(maze.getCell(shootingCase.getCol(), shootingCase.getRow()).getState());
    }
}
