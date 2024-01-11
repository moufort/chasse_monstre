package main.Modele.player;


import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;
import fr.univlille.iutinfo.cam.player.perception.ICellEvent.CellInfo;
import main.Modele.map.Coordinate;
import main.Modele.map.Mazes;

public class HunterStrategy extends Hunter{

    public HunterStrategy(Mazes m) {
        super(m);
    }
    
    public Coordinate play() {
        Coordinate res;
        int range = 0;
        if (getBestCell().getTurn() > 0) range = getTurn() - getBestCell().getTurn();
        if (range == 0) res = randomPick();
        else res = randomPick(coordInRange(getBestCell().getCoord(), range));
        shoot(res);
        return res;
    }

    private ArrayList<Coordinate> coordInRange(Coordinate coord, int range) {
        ArrayList<Coordinate> res = new ArrayList<>();
        Coordinate tmp;
        for (int i = -range; i <= range; i++) {
            for (int j = -range; j <= range; j++) {
                tmp = new Coordinate(coord.getRow()+i, coord.getCol()+j);
                if (Math.abs(i) + Math.abs(j) <= range && getHunterMazes().validCoord(tmp) 
                    && getHunterMazes().getCell(tmp).getState() != CellInfo.WALL
                    && (Math.abs(i) + Math.abs(j))%2 == range%2) {
                    res.add(tmp);
                }
            }
        }
        return res;
    }

    private Coordinate randomPick(ArrayList<Coordinate> list) {
        Collections.shuffle(list);
        return list.get(0);
    }

    private Coordinate randomPick() {
        Random rand = new Random();
        return new Coordinate(rand.nextInt(getHunterMazes().getHeight()-2)+1, rand.nextInt(getHunterMazes().getWidth()-2)+1);
    }
}
