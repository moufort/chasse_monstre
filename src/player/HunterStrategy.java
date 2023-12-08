package player;


import java.util.ArrayList;
import java.util.Random;
import map.CellInfo;
import map.Coordinate;
import map.Mazes;

public class HunterStrategy extends Hunter{

    public HunterStrategy(Mazes m) {
        super(m);
    }
    
    public Coordinate play(int turn) {
        int range = 0;
        int cellValue;
        Coordinate bestValueCoord = new Coordinate(0, 0);
        for (Coordinate coord : getShootList()) {
            cellValue = getHunterMazes().getMaze()[coord.getCol()][coord.getRow()].getMonsterTurn();
            if (cellValue - turn > range) {
                range =  cellValue - turn;
                bestValueCoord = coord;
            }
        }
        ArrayList<Coordinate> coordList = new ArrayList<>();
        Coordinate currCoord;

        for (int i = 0; i < range; i++) {
            for (int j = 0; i + j < range; j++) {
                currCoord = new Coordinate(bestValueCoord.getRow() + i, bestValueCoord.getCol() + j);
                if (bestValueCoord.getRow() + i > 0 && bestValueCoord.getRow() + i < getHunterMazes().getMaze().length 
                    && bestValueCoord.getCol() + j > 0 && bestValueCoord.getCol() + j < getHunterMazes().getMaze()[0].length 
                    && getHunterMazes().getCell(currCoord).getState() != CellInfo.WALL) 
                    coordList.add(currCoord);
            }
        }
        Random rand = new Random();
        Coordinate coord = coordList.get(rand.nextInt(coordList.size()));
        notifyObservers(coord);
        return coord;
    }
}
