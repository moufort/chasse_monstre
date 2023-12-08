package javafx;

import map.CellInfo;
import map.Coordinate;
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

    private Show show;
    // private GraphicMazes m;
    private Controller controller;

    private Monster monster;
    private Hunter hunter;

    private Mazes maze;
    private Coordinate ShootedCase;

    private int nbTurn = 1;
    private String turn = Main.MONSTER;

    private boolean monsterBot;
    private boolean hunterBot;

    /** Cette fonction démarre le programme du jeu
     */
    public void start() throws Exception {
        show = new Show(this);
        
        controller = new Controller(show, this);
        controller.afficherMenu();
    }

    /** Permet d'afficher un labyrinthe
     * @param player Un String désignant si il faut afficher le labyrinthe du monstre ou du chasseur
     */
    public void showMaze(String player){
        show.makeGraphicMazes(player);
    }

    // public void initialiserJcIA(String joueur){
    //     if(joueur.equals(MONSTER)){
            
    //     }
    // }
    
    /** Permet d'initialiser une partie
     */
    public void initializeGame(){
        maze = new Mazes(20, 20, 0.85,0.0);
        monster = new Monster(maze.MonsterPose(), maze);
        hunter = new Hunter(maze);
        
        // monster = new MonsterStrategy(maze.MonsterPose(), maze);
        // hunter = new HunterStrategy(maze);

        // monsterBot = true;
        // hunterBot = true;

        monster.attach(show);
        hunter.attach(show);

        show.nextTurn(MONSTER);
    }
    
    public Monster getMonster() {
        return monster;
    }

    public Hunter getHunter() {
        return hunter;
    }

    public Show getShow() {
        return show;
    }

    public boolean isMonsterBot() {
        return monsterBot;
    }

    public boolean isHunterBot() {
        return hunterBot;
    }

    public Mazes getMaze() {
        return maze;
    }

    public Coordinate getShootedCase() {
        return ShootedCase;
    }

    public int getNbTurn() {
        return nbTurn;
    }

    public String getTurn() {
        return turn;
    }

    /** Permet de modifier le labyrinthe en fonction du déplacement du monstre
     * @param lastMonsterCoordinate Les coordonées du monstre avant son déplacement
     */
    public void modifyLabyrinthe(Coordinate lastMonsterCoordinate){
        maze.getCell(lastMonsterCoordinate.getCol(), lastMonsterCoordinate.getRow()).setInfo(CellInfo.EMPTY);
        maze.getCell(lastMonsterCoordinate.getCol(), lastMonsterCoordinate.getRow()).setMonsterTurn(nbTurn);
        maze.getCell(Launch.game.getMonster().getCoord().getCol(), Launch.game.getMonster().getCoord().getRow()).setInfo(CellInfo.MONSTER);
    }

    public void setShootedCase(Coordinate shootedCase) {
        ShootedCase = shootedCase;
    }

    public void incrementNbTurn() {
        this.nbTurn ++;
    }

    public void setTurn(String turn) {
        this.turn = turn;
    }

    

    

    
}