package main.Modele.player;

import java.util.Stack;

import main.Modele.map.Coordinate;
import main.Modele.map.Mazes;
import main.Modele.map.Voisin;

public class MonsterStrategy extends Monster {
    private Boolean marques[][];
    private Coordinate lastHunterShot;
    private Stack<Coordinate> path = new Stack<>();
    private int index;

    public MonsterStrategy(Coordinate coord, Mazes maze) {
        super(coord, maze);
        marques = new Boolean[getMaze().length][getMaze()[0].length];
    }

    public void reinitialize() {
        for (int i = 0; i < marques.length; i++) {
            for (int j = 0; j < marques[0].length; j++) {
                marques[i][j] = false;
            }
        }
        path.clear();
        index = 1;
    }
    
    public Coordinate play(Coordinate lastHunterShot) {
        this.lastHunterShot = lastHunterShot;
        ///On continue notre chemin s'il est toujours valide
        if (!shootInvalidPath() && !path.isEmpty()) {
            index++;
            setCoord(path.get(index));
            return path.get(index);
        }

        reinitialize();
        path.add(getCoord());
        poserMarque(path.peek());

        ///On essaie de trouver un chemin, s'il n'y en a pas on agit aléatoirement
        if (!findPath()) {
            reinitialize();
            setCoord(nextNeighboor(getCoord()));
            return nextNeighboor(getCoord());
        }
        setCoord(path.get(index));
        return path.get(index);
    }

    private boolean shootInvalidPath() {
        for (int i = 0; i < path.size(); i++) {
            if (i > index && path.get(i).equals(lastHunterShot)) {
                return true;
            }
        }
        return false;
    }

    private boolean findPath() {
        Coordinate currentCoord;
        while (!path.isEmpty()) {
            currentCoord = path.peek();
            if (currentCoord.equals(getExit())) return true;
            else checkDeadEnd(currentCoord);
        }
        return false;
    }

    private void checkDeadEnd(Coordinate coord) {
        Coordinate neighboor = nextNeighboor(coord);
        if (neighboor == null) path.pop();
        else {
            poserMarque(neighboor);
            path.push(neighboor);
        }
    }

    private void poserMarque(Coordinate coord) {
        marques[coord.getRow()][coord.getCol()] = true;
    }

    private Coordinate nextNeighboor(Coordinate c) {
        for (Voisin v : Voisin.values()) {
            int x = c.getRow()+v.getDeltaX();
            int y = c.getCol()+v.getDeltaY();
            if (x >= 0 && y >= 0 && x < getMaze().length && y < getMaze()[0].length && !c.equals(lastHunterShot) && !getMaze()[x][y] && !marques[x][y]) { 
                return new Coordinate(x, y);
            }
        }
        return null;
    }
}
