package player;

import map.Coordinate;
import map.Mazes;

public class Hunter extends Player {

    public void initialize(int nbRows, int nbCols) {
        Mazes m = new Mazes(nbRows, nbCols);
    }

    boolean shoot(Coordinate coord) {
        
        return true;
    }
}