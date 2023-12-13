package main.player;

import main.map.CellInfo;
import main.map.Coordinate;
import main.map.Mazes;
import main.map.Voisin;

public class Monster extends Player{

    private boolean[][] maze;
    private Coordinate exit;

    public Monster(Coordinate coord, Mazes maze) {
        super();
        this.coord = coord;
        initialize(maze);
    }

    public Monster(Coordinate coord, boolean[][] maze) {
        super();
        this.coord = coord;
        this.maze =  maze;
    }

    public void initialize(boolean[][] maze) {
        this.maze =  maze;
    }

    public void initialize(Mazes maze) {
        this.exit = maze.getExit();
        initialize(toMonsterTab(maze));
    }

    public boolean setCoord(int x, int y) {
        return setCoord(new Coordinate(x, y));
    }

    public boolean setCoord(Coordinate coord) {
        if (coord.getCol() >= maze.length || coord.getCol() < 0 || coord.getRow() >= maze[0].length || coord.getRow() < 0) return false;
        Coordinate c = this.coord;
        this.coord = coord;
        notifyObservers(c);
        return true;
    }

    public Coordinate getCoord() {
        return this.coord;
    }

    public boolean[][] getMaze() {
        return maze;
    }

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
