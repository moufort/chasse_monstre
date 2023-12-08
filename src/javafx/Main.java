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

    private Show show;
    private GraphicMazes m;
    private Controller controller;

    private Monster monster;
    private Hunter hunter;

    private boolean monsterBot;
    private boolean hunterBot;

    /** Cette fonction démarre le programme du jeu
     */
    public void start() throws Exception {
        show = new Show();
        // controller = new Controller(show, this);
        show.showMenu();
        // controller.afficherJouer();
    }

    /** Permet d'afficher un labyrinthe
     * @param player Un String désignant si il faut afficher le labyrinthe du monstre ou du chasseur
     */
    public void showMaze(String player){
        m.makeGraphicMazes(player);
    }

    // public void initialiserJcIA(String joueur){
    //     if(joueur.equals(MONSTER)){
            
    //     }
    // }
    
    /** Permet d'initialiser une partie
     */
    public void initializeGame(){
        Mazes maze = new Mazes(20, 20, 0.85,0.0);
        // monster = new Monster(maze.MonsterPose(), maze);
        
        m = new GraphicMazes(maze, this);
        // monster.initialize(maze);
        // hunter = new Hunter(maze);
        
        monster = new MonsterStrategy(maze.MonsterPose(), maze);
        hunter = new HunterStrategy(maze);

        monsterBot = true;
        hunterBot = true;

        monster.attach(m);
        hunter.attach(m);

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

    
}