package main.Modele;

import main.Vue.Show;
import main.java.fr.univlille.iutinfo.utils.Subject;
import main.map.CellInfo;
import main.map.Coordinate;
import main.map.Mazes;
import main.player.*;

/*
 * 
 * CLASSE MODELE
 * 
 */
public class Main{

    public static final String MONSTER = "Monster";
    public static final String HUNTER = "Hunter";

    private Show show;
    private Controller controller;

    private Monster monster;
    private Hunter hunter;

    private Mazes maze;
    private Coordinate ShootedCase;

    private int nbTurn = 1;
    private String turn = MONSTER;

    private boolean monsterBot;
    private boolean hunterBot;
    
    private int widhtMaze = 8;
    private int heightMaze = 8;

    private double wallProportion = 0.5;
    private double boostProportion = 0.1;

    /** Cette fonction démarre le programme du jeu
     */
    public void start() throws Exception {
        show = new Show(this);
        
        controller = new Controller(show, this);
        controller.afficherMenu();
    }

    public void initializeMaze(){
        maze = new Mazes(widhtMaze, heightMaze, wallProportion,boostProportion);
    }
    
    /** Permet d'initialiser une partie
     */
    public void initializeGame(boolean mBot, boolean hBot){
        initializeMaze();

        monsterBot = mBot;
        hunterBot = hBot;

        if(mBot){
           monster = new MonsterStrategy(maze.MonsterPose(), maze);
        }else{
            monster = new Monster(maze.MonsterPose(), maze);
        }

        if(hBot){
           hunter = new HunterStrategy(maze);
        }else{
            hunter = new Hunter(maze);
        }        
        startGame();
    }

    /** Cette fonction initialise le Jeu
     */
    public void startGame(){
        nbTurn = 0;
        monster.attach(show);
        hunter.attach(show);

        if(isMonsterBot()){
            tourJeu();
        }else if(isHunterBot()){
            show.makeGraphicMazes();
        }else{
            show.nextTurn(); 
        }
    }

    /** Cette fonction joue un tour de jeu
     * @param player Le joueur qui doit jouer
     */
    public void tourJeu(){
        if(isHunterBot() && isMonsterBot()){
            show.makeGraphicMazes();
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {e.printStackTrace(); } 
        }

        if(turn.equals(MONSTER)){
            ((MonsterStrategy) monster).play(ShootedCase);
        }else if(turn.equals(HUNTER)){
            ((HunterStrategy) hunter).play(nbTurn);
        }
    }

    
    /** Permet de modifier le labyrinthe en fonction du déplacement du monstre
     * @param lastMonsterCoordinate Les coordonées du monstre avant son déplacement
     */
    public void modifyLabyrinthe(Coordinate lastMonsterCoordinate){
        maze.getCell(lastMonsterCoordinate.getCol(), lastMonsterCoordinate.getRow()).setInfo(CellInfo.EMPTY);
        maze.getCell(lastMonsterCoordinate.getCol(), lastMonsterCoordinate.getRow()).setMonsterTurn(nbTurn);
        maze.getCell(monster.getCoord().getCol(), monster.getCoord().getRow()).setInfo(CellInfo.MONSTER);
    }
    
    /** Permet de savoir si un joueur à gagner
     * @return Un String correspondant au gagnant, "Monster" pour le monstre, "Hunter" pour le chasseur.
     */
    public String win(){
        if (maze.getCell(ShootedCase).getCoordinate().equals(maze.MonsterPose())){
            return HUNTER;
        }else if(maze.MonsterPose().equals(maze.getExit())){
            return MONSTER;
        }
        return "";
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

    public void setShootedCase(Coordinate shootedCase) {
        ShootedCase = shootedCase;
    }

    public void incrementNbTurn() {
        this.nbTurn ++;
    }

    public void setTurn(String turn) {
        this.turn = turn;
    }
    
    public void setWidhtMaze(int widhtMaze) {
        this.widhtMaze = widhtMaze;
    }

    public void setHeightMaze(int heightMaze) {
        this.heightMaze = heightMaze;
    }

    public void setWallProportion(double wallProportion) {
        this.wallProportion = wallProportion;
    }

    public void setBoostProportion(double boostProportion) {
        this.boostProportion = boostProportion;
    }
}