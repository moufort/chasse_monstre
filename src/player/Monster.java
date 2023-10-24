package player;

import java.util.Random;

import map.CellInfo;
import map.Coordinate;
import map.Mazes;

public class Monster extends Player {
    public void initialize(boolean[][] maze) {

    }
    public void setCoord(Coordinate coord) {
        this.coord = coord;
    }

    public Coordinate getCoord() {
        return this.coord;
    }
    
    public void move(Coordinate coord) {
        setCoord(coord);
    }

    /**Converti un tableau de Cell en tableau de boolean
     * @param maze le Mazes à convertir
     * @return un tableau de boolean à 2 dimenssions où true correspond à WALL et false correspond à EMPTY
     */
    public boolean[][] toMonsterTab(Mazes maze) {
        boolean[][] res = new boolean[maze.getRow()][maze.getCol()];
        for (int i = 0; i < maze.getRow(); i++) {
            for (int j = 0; j < maze.getCol(); j++) {
                if (maze.getCell(i, j).getState().equals(CellInfo.WALL)) {
                    res[i][j] = true;
                } else res[i][j] = false;
            }
        }
        return res;
    }

    /**Choisi une coordonnée pour le monstre qui lui permettra de bouger
     * (aléatoire pour le moment)
     * @return la coordonnée choisie par le monstre
     */
    public Coordinate play() {
        Random r = new Random();
        switch (r.nextInt(4)) {
            case 0:
            return new Coordinate(coord.getRow()-1, coord.getCol());
            case 1:
            return new Coordinate(coord.getRow(), coord.getCol()-1);
            case 2:
            return new Coordinate(coord.getRow()+1, coord.getCol());
        }
        return new Coordinate(coord.getRow(), coord.getCol()+1);
    }
}