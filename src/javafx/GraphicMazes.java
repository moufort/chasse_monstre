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
        maze.MonsterPose();
        if(player.equals(Main.MONSTER)){
            v = makeGraphicMazesPlayer(maze);
        }else{
            v = makeGraphicMazesPlayer(Launch.game.getHunter().getHunterMazes());
        }
        Show.showStage(new Scene(v), "jeu");
    }

    /** Permet d'afficher la vue du Joueur qui joue, lavue du Monstre pour le Monstre, la vue du Chasseur pour le Chasseur
     * @return Une VBox avec une grille de case correspondant à la vue du joueur
     */
    public VBox makeGraphicMazesPlayer(Mazes maze){
        VBox v = new VBox();
        HBox h;
        for(int i = 0; i < maze.getHeight(); i++){
            h = new HBox();
            for(int j = 0 ;j <  maze.getWidth() ; j++){
                h.getChildren().add(new Case(maze.getCell(j,i), this).showCase());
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
