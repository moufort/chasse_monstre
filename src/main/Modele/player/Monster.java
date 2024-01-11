package main.Modele.player;

import fr.univlille.iutinfo.cam.player.perception.ICellEvent.CellInfo;
import main.Modele.map.Coordinate;
import main.Modele.map.Mazes;
import main.Modele.map.Voisin;

public class Monster extends Player{

    private boolean[][] maze;
    private Coordinate exit;

    /**
     * Constructeur de la classe Monster
     * @param coord
     * @param maze
     */
    public Monster(Coordinate coord, Mazes maze) {
        super();
        this.coord = coord;
        initialize(maze);
    }

    /**
     * Constructeur de la classe Monster
     * @param coord
     * @param maze
     */
    public Monster(Coordinate coord, boolean[][] maze) {
        super();
        this.coord = coord;
        this.maze =  maze;
    }

    /**
     * Initialise le labyrinthe de boolean
     * @param maze
     */
    public void initialize(boolean[][] maze) {
        this.maze =  maze;
    }

    /**
     * Initialise le labyrinthe de Mazes
     * @param maze
     */
    public void initialize(Mazes maze) {
        this.exit = maze.getExit();
        initialize(toMonsterTab(maze));
    }

    /**
     * Modifie la coordonnée du Monster
     * @param x
     * @param y
     * @return
     */
    public boolean setCoord(int x, int y) {
        return setCoord(new Coordinate(x, y));
    }

    /**
     * Modifie la coordonnée du Monster
     * @param coord
     * @return
     */
    public boolean setCoord(Coordinate coord) {
        if (coord.getCol() >= maze.length || coord.getCol() < 0 || coord.getRow() >= maze[0].length || coord.getRow() < 0) return false;
        Coordinate c = this.coord;
        this.coord = coord;
        notifyObservers(c);
        return true;
    }

    /**
     * Retourne la coordonnée du Monster
     * @return Coordinate
     */
    public Coordinate getCoord() {
        return this.coord;
    }

    /**
     * Retourne le labyrinthe de boolean
     * @return boolean[][]
     */
    public boolean[][] getMaze() {
        return maze;
    }

    /**
     * Retourne la sortie du labyrinthe
     * @return Coordinate
     */
    public Coordinate getExit() {
        return exit;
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

    /**Vérifie que la coordonnée en paramètre est valide pour un déplacement, c'est-à-dire que la case n'est pas un mur 
     * et que la cordonnée est à la distance définie par les vecteurs de l'enum Voisin en partant des coordonnées du Monster
     * Si elle est correspondante, alors le Monster effectue le mouvement
     * @param newCoord la coordonnée à tseter
     * @return un booléen indiquant true si le Monster a pu se déplacer
     */
    public boolean isValidMove(Coordinate newCoord) {
        if (newCoord.getCol() >= maze.length || newCoord.getCol() < 0 || newCoord.getRow() >= maze[0].length || newCoord.getRow() < 0) return false;
        if(maze[newCoord.getRow()][newCoord.getCol()]) {
            return false;
        }
        int x;
        int y;
        for (Voisin v : Voisin.values()) {
            x = coord.getCol()+v.getDeltaX();
            y = coord.getRow()+v.getDeltaY();
            if (newCoord.getCol() == x && newCoord.getRow() == y) return setCoord(newCoord);
        }
        return false;
    }
}
