package player;

import java.util.Stack;

import map.Coordinate;
import map.Mazes;
import map.Voisin;

public class MonsterStrategy extends Monster {
    private Boolean marques[][];
    private Coordinate lastHunterShot;

    public MonsterStrategy(Coordinate coord, Mazes maze) {
        super(coord, maze);
        marques = new Boolean[getMaze().length][getMaze()[0].length];
        for (int i = 0; i < marques.length; i++) {
            for (int j = 0; j < marques[0].length; j++) {
                marques[i][j] = false;
            }
        }
    }
    
    public Coordinate play(Coordinate lastHunterShot) {
        this.lastHunterShot = lastHunterShot;
        Stack<Coordinate> p = new Stack<>();
        p.add(getCoord());
        poserMarque(p.peek());

        while (!p.isEmpty()) {
            Coordinate c = p.peek();
            if (c.equals(getExit())) {
                System.out.println("sortie trouvée !");
                break;
            } else {
                Coordinate c2 = getFirst(c);
                if (c2 == null) p.pop();
                else {
                    poserMarque(c2);
                    p.add(c2);
                }
            }
        }
        notifyObservers(p.get(1));
        return p.get(1);
    }

    private void poserMarque(Coordinate coord) {
        marques[coord.getRow()][coord.getCol()] = true;
    }

    private Coordinate getFirst(Coordinate c) {
        for (Voisin v : Voisin.values()) {
            int x = c.getRow()+v.getDeltaX();
            int y = c.getCol()+v.getDeltaY();
            if (x >= 0 && y >= 0 && !c.equals(lastHunterShot) && !getMaze()[x][y] && !marques[x][y]) { 
                System.out.println(x + " : " + y);
                return new Coordinate(x, y);
            }
        }
        return null;
    }
}
