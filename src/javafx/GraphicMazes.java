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

    /** Constructeur de la clase Case
     * @param maze Le labyrinthe sur lequel on joue
     */
    public GraphicMazes(Mazes maze){
        this.maze = maze;
    }
    
    /** Permet de choisir quel vue afficher, monstre ou hunter
     * @param player Un String désignant si c'est le Monstre ou le Chasseur qui joue
     */
    public void makeGraphicMazes(String player){
        VBox v;
        maze.printMaze();
        if(player.equals("Monster")){
            v = makeGraphicMazesMonster();
        }else{
            v = makeGraphicMazesHunter();
        }
        Show.showStage(new Scene(v), "jeu");
    }

    /** Permet d'afficher la vue du monstre
     * @return Une VBox avec une grille de case correspondant à la vue du Monstre
     */
    public VBox makeGraphicMazesMonster(){
        VBox v = new VBox();
        HBox h;
        for(int i = 0; i < 2 * maze.getHeight() + 1; i++){
            h = new HBox();
            for(int j = 0 ;j < 2 * maze.getWidth() + 1; j++){
                h.getChildren().add(new Case(maze.getCell(j,i), this).showCase());
                h.setSpacing(0.5);
            }
            v.getChildren().add(h);
            v.setSpacing(0.5);
        }
        return v;
    }

    /** Permet d'afficher la vue du Hunter
     * @return Une VBox avec une grille de case correspondant à la vue du Chasseur
     */
    public VBox makeGraphicMazesHunter(){
        VBox v = new VBox();
        HBox h;
        for(int i = 0; i < 2 * maze.getHeight() + 1; i++){
            h = new HBox();
            for(int j = 0 ; j < 2 * maze.getWidth() + 1; j++){
                h.getChildren().add(new Case(Launch.game.getHunter().getHunterMazes().getCell(j,i), this).showCase());
                h.setSpacing(0.5);
            }
            v.getChildren().add(h);
            v.setSpacing(0.5);
        }
        return v;
    }

    /** Permet de modifier le labyrinthe en fonction du déplacement du monstre
     * @param lastMonsterCoordinate Les coordonées du monstre avant son déplacement
     */
    public void modifyLabyrinthe(Coordinate lastMonsterCoordinate){
        maze.getCell(lastMonsterCoordinate.getCol(), lastMonsterCoordinate.getRow()).setInfo(CellInfo.EMPTY);
        maze.getCell(lastMonsterCoordinate.getCol(), lastMonsterCoordinate.getRow()).setMonsterTurn(Launch.game.getNbTurn());
        maze.getCell(Launch.game.getMonster().getCoord().getCol(), Launch.game.getMonster().getCoord().getRow()).setInfo(CellInfo.MONSTER);
        Launch.game.setNbTurn(Launch.game.getNbTurn() + 1);
    }

    public Mazes getMaze() {
        return maze;
    }

    // /** Permet de modifier le labyrinthe du Chasseur après avoir tiré sur une case
    //  * @param shootingCase Les coordonées de la case sur lequel le chasseur à tirer
    //  */
    // public void modifyHunterLabyrinthe(Coordinate shootingCase){
    //     Launch.game.getHunter().getHunterMazes().getCell(shootingCase.getCol(), shootingCase.getRow()).setInfo(maze.getCell(shootingCase.getCol(), shootingCase.getRow()).getState());
    // }

    
}
