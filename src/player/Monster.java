package player;

import java.util.Random;

import map.Coordinate;

public class Monster {
    private Coordinate coord;

    public void initialize() {
        
    }

    public Coordinate getCoord() {
        return coord;
    }
    public void setCoord(Coordinate coord) {
        this.coord = coord;
    }
    
    public void move(Coordinate coord) {
        setCoord(coord);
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
