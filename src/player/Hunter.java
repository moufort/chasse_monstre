package player;

import map.Coordinate;
import map.Mazes;

public class Hunter extends Player {

    private Mazes m;

    public void initialize(int nbRows, int nbCols) {
        m = new Mazes(nbRows, nbCols);
    }

    boolean shoot(Coordinate coord) {
        
        return true;
    }
}