package javafx;

import map.Mazes;
import player.*;

/*
 * 
 * CLASSE PRINCIPALE, EQUIVALENT AU MENU
 * 
 */
public class Main{

    public static final String MONSTER = "Monster";
    public static final String HUNTER = "Hunter";

    private int nbTurn = 1;
    private GraphicMazes m;

    private String turn;

    private Monster monster;
    private Hunter hunter;

    /** Cette fonction démarre le programme du jeu
     */
    public void start() throws Exception {
        Show.showMenu();
    }

    /** Permet d'afficher un labyrinthe
     * @param player Un String désignant si il faut afficher le labyrinthe du monstre ou du chasseur
     */
    public void showMaze(String player, boolean cliquable){
        m.makeGraphicMazes(player, true);
    }
    
    /** Permet d'initialiser une partie
     */
    public void initializeGame(){
        Mazes maze = new Mazes(4, 4);
        monster = new Monster(maze.MonsterPose());
        m = new GraphicMazes(maze);
        monster.initialize(maze);
        hunter = new Hunter(maze);
        turn = MONSTER;
        Show.nextTurn(MONSTER);
    }
    
    public Monster getMonster() {
        return monster;
    }

    public Hunter getHunter() {
        return hunter;
    }

    public String getTurn() {
        return turn;
    }

    public void setTurn(String turn) {
        this.turn = turn;
    }

    public int getNbTurn() {
        return nbTurn;
    }

    public void setNbTurn(int nbTurn) {
        this.nbTurn = nbTurn;
    }
}