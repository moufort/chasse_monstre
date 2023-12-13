package main.player;

import java.util.Stack;

import main.map.Coordinate;
import main.map.Mazes;
import main.map.Voisin;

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
    }
    
    public Coordinate play(Coordinate lastHunterShot) {
        Boolean pathCancel = false;
        for (Coordinate coord : path) {
            if (coord.equals(lastHunterShot)) {
                pathCancel = true;
            }
        }
        if (!pathCancel && !path.isEmpty()) {
            index++;
            setCoord(path.get(index));
            return path.get(index);
        }
        this.lastHunterShot = lastHunterShot;
        path.clear();
        reinitialize();
        path.add(getCoord());
        poserMarque(path.peek());

        while (!path.isEmpty()) {
            Coordinate c = path.peek();
            if (c.equals(getExit())) {
                System.out.println("chemin trouvé");
                break;
            } else {
                Coordinate c2 = getFirst(c);
                if (c2 == null) {
                    path.pop();
                }
                else {
                    poserMarque(c2);
                    path.push(c2);
                }
            }
        }
        if (path.isEmpty()) {
            reinitialize();
            setCoord(getFirst(getCoord()));
            return getFirst(getCoord());
        }
        index = 1;
        setCoord(path.get(index));
        return path.get(index);
    }

    private void poserMarque(Coordinate coord) {
        marques[coord.getRow()][coord.getCol()] = true;
    }

    private Coordinate getFirst(Coordinate c) {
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
