package main.Modele;

import main.Vue.Show;
import main.Vue.hunterVue;
import main.Vue.monsterVue;
import main.map.Cell;
import fr.univlille.iutinfo.cam.player.perception.ICellEvent.CellInfo;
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
    private Parametrage controller;

    private Monster monster;
    private Hunter hunter;

    private Mazes maze;
    private Coordinate ShootedCase;

    private int nbTurn;
    private String turn;

    private boolean monsterBot;
    private boolean hunterBot;
    
    private int widhtMaze = 10;
    private int heightMaze = 10;

    private double wallProportion = 0.7;
    private double boostProportion = 0.2;

    private monsterVue monsterVue;
    private hunterVue hunterVue;

    /** Cette fonction démarre le programme du jeu
     */
    public void start() throws Exception {
        show = new Show(this);
        
        controller = new Parametrage(show, this);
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
        nbTurn = 1;
        ShootedCase = null;
        turn = MONSTER;

        monsterVue = new monsterVue(maze, show, this);
        hunterVue = new hunterVue(hunter.getHunterMazes(), show, this);
        monster.attach(monsterVue);
        hunter.attach(hunterVue);
        prochainTour();
    }

    /** Cette fonction joue un tour de jeu
     * @param player Le joueur qui doit jouer
     */
    public void tourJeu(){
        if(isHunterBot() && isMonsterBot()){
            show.afficherLabyrinthe();
        }else{
            if(turn.equals(MONSTER)){
                ((MonsterStrategy) monster).play(ShootedCase);
            }else if(turn.equals(HUNTER)){
                ((HunterStrategy) hunter).play();
            } 
        }
    }

    
    /** Permet de modifier le labyrinthe en fonction du déplacement du monstre
     * @param lastMonsterCoordinate Les coordonées du monstre avant son déplacement
     */
    public Cell modifyLabyrinthe(Coordinate lastMonsterCoordinate){
        maze.getCell(lastMonsterCoordinate).setInfo(CellInfo.EMPTY);
        maze.getCell(lastMonsterCoordinate).setMonsterTurn(nbTurn);
        maze.getCell(monster.getCoord()).setInfo(CellInfo.MONSTER);
        return maze.getCell(monster.getCoord());
    }
    
    /** Permet de savoir si un joueur à gagner
     * @return Un String correspondant au gagnant, "Monster" pour le monstre, "Hunter" pour le chasseur.
     */
    public String win(){
        if (maze.getCell(ShootedCase).getCoord().equals(maze.MonsterPose())){
            return HUNTER;
        }else if(maze.MonsterPose().equals(maze.getExit())){
            return MONSTER;
        }
        return "";
    }

    public void changeTurn(){
        if(turn.equals(HUNTER)){
            setTurn(MONSTER);
        }else{
            setTurn(HUNTER);
        }
    }

    public void playTurn(){
        boolean gagner = false;
        if(turn.equals(HUNTER)){
            incrementNbTurn();
            gagner = show.showWin();
        }
        if(!gagner){
            changeTurn();
            prochainTour();  
        }
    }

    public void prochainTour(){
        if(isBotTurn()){
            tourJeu();
        }else if(turn.equals(HUNTER) && isMonsterBot()){
            show.afficherLabyrinthe();
        }else if(turn.equals(MONSTER) && isHunterBot()){
            show.afficherLabyrinthe();
        }else{
            show.nextTurn();
        }
    }

    public boolean isBotTurn(){
        if(isHunterBot() && isMonsterBot()){
            return true;
        }else if(turn.equals(HUNTER) && isHunterBot()){
            return true;
        }else if(turn.equals(MONSTER) && isMonsterBot()){
            return true;
        }
        return false;
    }
    
    /**
     * Retourne le monstre
     * @return Monster
     */
    public Monster getMonster() {
        return monster;
    }

    /**
     * Retourne le chasseur
     * @return
     */
    public Hunter getHunter() {
        return hunter;
    }

    /**
     * Retourne le show
     * @return
     */
    public Show getShow() {
        return show;
    }

    /**
     * Permet de savoir si le monstre est une IA
     * @return
     */
    public boolean isMonsterBot() {
        return monsterBot;
    }

    /**
     * Permet de savoir si le chasseur est une IA
     * @return
     */
    public boolean isHunterBot() {
        return hunterBot;
    }

    /**
     * Retourne le labyrinthe
     * @return
     */
    public Mazes getMaze() {
        return maze;
    }

    /**
     * Retourne la case tirée par le chasseur
     * @return
     */
    public Coordinate getShootedCase() {
        return ShootedCase;
    }

    /**
     * Retourne le nombre de tour
     * @return
     */
    public int getNbTurn() {
        return nbTurn;
    }

    /**
     * Retourne le tour sous forme de String
     * @return
     */
    public String getTurn() {
        return turn;
    }

    /**
     * Modifie la case tirée par le chasseur
     * @param shootedCase
     */
    public void setShootedCase(Coordinate shootedCase) {
        ShootedCase = shootedCase;
    }

    /**
     * incrémente le nombre de tour
     */
    public void incrementNbTurn() {
        this.nbTurn ++;
    }

    /**
     * Modifie le tour
     * @param turn
     */
    public void setTurn(String turn) {
        this.turn = turn;
    }
    
    /**
     * Modifie la largeur du labyrinthe
     * @param widhtMaze
     */
    public void setWidhtMaze(int widhtMaze) {
        this.widhtMaze = widhtMaze;
    }

    /**
     * Modifie la hauteur du labyrinthe
     * @param heightMaze
     */
    public void setHeightMaze(int heightMaze) {
        this.heightMaze = heightMaze;
    }

    /**
     * Modifie la proportion de mur pour la génération du labyrinthe
     * @param wallProportion
     */
    public void setWallProportion(double wallProportion) {
        this.wallProportion = wallProportion;
    }

    /**
     * Modifie la proportion de boost pour la génération du labyrinthe
     * @param boostProportion
     */
    public void setBoostProportion(double boostProportion) {
        this.boostProportion = boostProportion;
    }

    public int getWidhtMaze() {
        return widhtMaze;
    }

    public int getHeightMaze() {
        return heightMaze;
    }

    public monsterVue getMonsterVue() {
        return monsterVue;
    }

    public hunterVue getHunterVue() {
        return hunterVue;
    }
}