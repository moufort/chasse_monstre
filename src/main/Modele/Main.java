package main.Modele;

import main.Vue.Show;
import main.Vue.hunterVue;
import main.Vue.monsterVue;
import main.Vue.TurnStrategy.IAcIAStrategy;
import main.Vue.TurnStrategy.JcIAStrategy;
import main.Vue.TurnStrategy.JcJStrategie;
import main.Vue.TurnStrategy.TurnStrategy;
import main.java.fr.univlille.iutinfo.utils.Subject;
import main.map.Cell;
import fr.univlille.iutinfo.cam.player.hunter.IHunterStrategy;
import fr.univlille.iutinfo.cam.player.monster.IMonsterStrategy;
import fr.univlille.iutinfo.cam.player.perception.ICellEvent;
import fr.univlille.iutinfo.cam.player.perception.ICellEvent.CellInfo;
import main.map.Coordinate;
import main.map.Mazes;
// import main.player.*;

import main.player.playerRework.HunterStrategy;
import main.player.playerRework.HunterStrategyIA;
import main.player.playerRework.MonsterStrategyIA;

// import main.player.Hunter;
// import main.player.Monster;
// import main.player.MonsterStrategy;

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

    private IMonsterStrategy monster;
    private IHunterStrategy hunter;

    private Mazes maze;
    private Coordinate ShootedCase;
    private Coordinate monsterPosition;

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

    private TurnStrategy turnStrategy;

    /** Cette fonction démarre le programme du jeu
     */
    public void start() throws Exception {
        show = new Show(this);
        
        controller = new Parametrage(show, this);
        controller.afficherMenu();
    }

    public void initializeMaze(){
        maze = new Mazes(widhtMaze, heightMaze, wallProportion,boostProportion);
        monsterPosition = maze.getEntry();
    }
    
    /** Permet d'initialiser une partie
     */
    public void initializeGame(boolean mBot, boolean hBot){
        initializeMaze();

        monsterBot = mBot;
        hunterBot = hBot;

        if(mBot){
            // monster = new MonsterStrategy(maze.MonsterPose(), maze);
            monster = new MonsterStrategyIA();
            monster.initialize(toMonsterTab(maze));
            monster.update((ICellEvent) maze.getCell(monsterPosition));
            monster.update((ICellEvent) maze.getCell(maze.getExit()));
        }else{
            // monster = new Monster(maze.MonsterPose(), maze);
        }

        if(hBot){
            hunter = new HunterStrategyIA();
            hunter.initialize(maze.getHeight(), maze.getWidth());
        }else{
            hunter = new HunterStrategy(maze);
        }

        initializeTurnStrategy(mBot, hBot);

        startGame();
    }

    private void initializeTurnStrategy(boolean mBot, boolean hBot) {
        if(mBot && hBot){
            turnStrategy = new IAcIAStrategy(this);
        }else if(!mBot && !hBot){
            turnStrategy = new JcJStrategie(this);
        }else{
            turnStrategy = new JcIAStrategy(this, mBot);
        }
    }

    /** Cette fonction initialise le Jeu
     */
    public void startGame(){
        nbTurn = 1;
        ShootedCase = null;
        turn = MONSTER;

        monsterVue = new monsterVue(maze, show, this);
        hunterVue = new hunterVue(new Mazes(widhtMaze, heightMaze, null), show, this);
        ((Subject) monster).attach(monsterVue);
        ((Subject) hunter).attach(hunterVue);
        turnStrategy.jouerTour(); 
    }

    
    /** Permet de modifier le labyrinthe en fonction du déplacement du monstre
     * @param lastMonsterCoordinate Les coordonées du monstre avant son déplacement
     */
    public Cell modifyLabyrinthe(Coordinate newMonsterCoordinate){
        maze.getCell(monsterPosition).setInfo(CellInfo.EMPTY);
        maze.getCell(monsterPosition).setMonsterTurn(nbTurn);
        maze.getCell(newMonsterCoordinate).setInfo(CellInfo.MONSTER);
        monsterPosition = newMonsterCoordinate;
        return maze.getCell(newMonsterCoordinate);
    }
    
    /** Permet de savoir si un joueur à gagner
     * @return Un String correspondant au gagnant, "Monster" pour le monstre, "Hunter" pour le chasseur.
     */
    public String win(){
        System.out.println("turn :" + turn);
        // System.out.println("Monsterposition " + monsterPosition);
        // System.out.println("shooted " + ShootedCase);
        if (monsterPosition.getCol() == maze.getCell(ShootedCase).getCoord().getCol() && monsterPosition.getRow() == maze.getCell(ShootedCase).getCoord().getRow()){
            return HUNTER;
        }else if(monsterPosition.getCol() == maze.getExit().getCol() && monsterPosition.getRow() == maze.getExit().getRow()){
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
            turnStrategy.jouerTour(); 
        }
    }

    /**Converti un tableau de Cell en tableau de boolean
     * @param maze le Mazes à convertir
     * @return un tableau de boolean à 2 dimenssions où true correspond à WALL et false correspond à EMPTY
     */
    public boolean[][] toMonsterTab(Mazes maze) {
        boolean[][] res = new boolean[maze.getHeight()][maze.getWidth()];
        for (int i = 0; i < maze.getWidth() ; i++) {
            for (int j = 0; j < maze.getHeight() ; j++) {
                if (maze.getCell(i, j).getState().equals(CellInfo.WALL)) {
                    res[j][i] = true;
                } else res[j][i] = false;
            }
        }
        return res;
    }
    
    /**
     * Retourne le monstre
     * @return Monster
     */
    public IMonsterStrategy getMonster() {
        return monster;
    }

    /**
     * Retourne le chasseur
     * @return
     */
    public IHunterStrategy getHunter() {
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

    public Coordinate getMonsterPosition() {
        return monsterPosition;
    }
}