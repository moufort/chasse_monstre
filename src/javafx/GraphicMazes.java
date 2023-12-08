package javafx;

import javafx.scene.Scene;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import main.java.fr.univlille.iutinfo.utils.Observer;
import main.java.fr.univlille.iutinfo.utils.Subject;
import map.Boost;
import map.CellInfo;
import map.Coordinate;
import map.Mazes;

/*
 * 
 * CLASSE QUI RENVOIE UNE VBOX CONTENANT TOUTES LES CASE POUR AFFICHER LE LABYRINTHE COMPLET
 * AUSSI LA OU ON GERE LES EVENEMENTS SUR LES CASE
 * 
 */

public class GraphicMazes implements Observer{

    private Mazes maze;
    private Coordinate shootedCase;
    private Main game;

    private int nbTurn = 1;
    private String turn = Main.MONSTER;

    /** Constructeur de la clase Case
     * @param maze Le labyrinthe sur lequel on joue
     */
    public GraphicMazes(Mazes maze, Main game){
        this.maze = maze;
        this.game = game;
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
        game.getShow().showStage(new Scene(v), "jeu");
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
        boostWall(game.getMonster().getCoord());
        maze.getCell(lastMonsterCoordinate.getCol(), lastMonsterCoordinate.getRow()).setInfo(CellInfo.EMPTY);
        maze.getCell(lastMonsterCoordinate.getCol(), lastMonsterCoordinate.getRow()).setMonsterTurn(nbTurn);
        maze.getCell(Launch.game.getMonster().getCoord().getCol(), Launch.game.getMonster().getCoord().getRow()).setInfo(CellInfo.MONSTER);
    }

    public void boostWall(Coordinate coord){
        if(maze.getCell(coord).getBoost() == Boost.KILLWALL){
            //enleve un mur du labyrinthe de maniere aleatoire
            Coordinate c = maze.getRandomWall();
            maze.removeOneWall(c);
            System.out.println("mur enlevé en " + c.toString());
        }
        
    }

    public Mazes getMaze() {
        return maze;
    }
    
    public Coordinate getShootedCase() {
        return shootedCase;
    }

    public void setShootedCase(Coordinate shootedCase) {
        shootedCase = shootedCase;
    }

    @Override
    public void update(Subject subj) {
        // if(subj.equals(Launch.game.getMonster())){
        //     Show.nextTurn(Main.HUNTER);
        // }else{
        //     Show.nextTurn(Main.MONSTER);
        // }
    }

    @Override
    public void update(Subject subj, Object data) {
        if(!data.toString().equals(Main.MONSTER) && !(data.toString().equals(Main.HUNTER) )){
            Coordinate c = (Coordinate) data;
            if(subj.equals(Launch.game.getMonster())){
                modifyLabyrinthe(c);
                nbTurn ++;
                turn = Main.HUNTER;
                game.getShow().nextTurn(turn);
            }else{
                setShootedCase(c);
                //if(maze.getCell(shootedCase).getBoost()== Boost.MULTISHOOT){
                    //turn = Main.HUNTER;
                //}else{
                    //turn = Main.MONSTER;
                //}
                turn = Main.MONSTER;
                game.getShow().nextTurn(turn);
            }
               
        }        
    }

    public int getNbTurn() {
        return nbTurn;
    }

    public String getTurn() {
        return turn;
    }

    public Main getGame() {
        return game;
    }

    

    

    

}