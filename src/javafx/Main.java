package javafx;

import map.CellInfo;
import map.Coordinate;
import map.Mazes;
import player.*;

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
    public void initializeGame(){
        initializeMaze();
        monster = new Monster(maze.MonsterPose(), maze);
        hunter = new Hunter(maze);
        monsterBot = false;
        hunterBot = false;
        startGame();
    }

    /** Permet d'initialiser une partie
     */
    public void initializeGameJcIA(String player){
        initializeMaze();
        if(player.equals(MONSTER)){
            monster = new Monster(maze.MonsterPose(), maze);
            hunter = new HunterStrategy(maze);
            hunterBot = true;
            monsterBot = false;
        }else{
            hunter = new Hunter(maze);
            monster = new MonsterStrategy(maze.MonsterPose(), maze);
            monsterBot = true;
            hunterBot = false;
        }
        startGame();
    }

    /** Permet d'initialiser une partie
     */
    public void initializeGameIAcIA(){
        initializeMaze();
        monster = new MonsterStrategy(maze.MonsterPose(), maze);
        hunter = new HunterStrategy(maze);

        monsterBot = true;
        hunterBot = true;
        startGame();
    }

    public void startGame(){
        monster.attach(show);
        hunter.attach(show);

        if(isMonsterBot()){
            tourJeu(MONSTER);
        }else{
            show.nextTurn(MONSTER); 
        }
       
    }


    public void tourJeu(String player){
        if(player.equals(MONSTER)){
            show.makeGraphicMazes(player);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {e.printStackTrace(); }
            ((MonsterStrategy) monster).play(ShootedCase);
        }else if(player.equals(HUNTER)){
            show.makeGraphicMazes(player);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {e.printStackTrace(); }
            ((MonsterStrategy) monster).play(ShootedCase);
        }
    }

    
    /** Permet de modifier le labyrinthe en fonction du déplacement du monstre
     * @param lastMonsterCoordinate Les coordonées du monstre avant son déplacement
     */
    public void modifyLabyrinthe(Coordinate lastMonsterCoordinate){
        maze.getCell(lastMonsterCoordinate.getCol(), lastMonsterCoordinate.getRow()).setInfo(CellInfo.EMPTY);
        maze.getCell(lastMonsterCoordinate.getCol(), lastMonsterCoordinate.getRow()).setMonsterTurn(nbTurn);
        maze.getCell(Launch.game.getMonster().getCoord().getCol(), Launch.game.getMonster().getCoord().getRow()).setInfo(CellInfo.MONSTER);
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