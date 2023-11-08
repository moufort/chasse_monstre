package player;

import map.CellInfo;
import map.Coordinate;
import map.Mazes;
import main.java.fr.univlille.iutinfo.utils.*;

public class Monster extends Player{

    boolean[][] maze;

    public Monster(Coordinate coord) {
        super();
        this.coord = coord;
    }

    public void initialize(boolean[][] maze) {
        this.maze =  maze;
    }

    public void initialize(Mazes maze) {
        initialize(toMonsterTab(maze));
    }

    public boolean setCoord(int x, int y) {
        if (x >= maze.length || x < 0 || y >= maze[0].length || y < 0) return false;
        this.coord = new Coordinate(x, y);
        return true;
    }

    public void setCoord(Coordinate coord) {
        this.coord = coord;
    }

    public Coordinate getCoord() {
        return this.coord;
    }

    /**Converti un tableau de Cell en tableau de boolean
     * @param maze le Mazes à convertir
     * @return un tableau de boolean à 2 dimenssions où true correspond à WALL et false correspond à EMPTY
     */
    public boolean[][] toMonsterTab(Mazes maze) {
        boolean[][] res = new boolean[2 * maze.getHeight() + 1][2 * maze.getWidth() + 1];
        for (int i = 0; i < 2 * maze.getWidth() + 1; i++) {
            for (int j = 0; j < 2 * maze.getHeight() + 1; j++) {
                if (maze.getCell(i, j).getState().equals(CellInfo.WALL)) {
                    res[j][i] = true;
                } else res[j][i] = false;
            }
        }
        return res;
    }

    public boolean isValidMove(Coordinate newCoord) {
        if(!maze[newCoord.getRow()][newCoord.getCol()]) {
            setCoord(newCoord);
            return true;
        }
        return false;
    }
}
