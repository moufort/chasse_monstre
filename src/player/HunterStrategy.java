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
        Coordinate bestValueCoord = getHighestValue();
        int range = 0;
        if (getMonsterTurn(bestValueCoord) != 0) range = turn - getMonsterTurn(bestValueCoord);
        
        
        ArrayList<Coordinate> coordList = new ArrayList<>();
        Coordinate currCoord;

        for (int i = 0; i < range; i++) {
            System.out.println("Pour i = " + i);
            for (int j = 0; i + j < range; j++) {
                System.out.println("-> " + j);

                currCoord = new Coordinate(bestValueCoord.getRow() + i, bestValueCoord.getCol() + j);
                if (getHunterMazes().validCoord(bestValueCoord) && 
                        (getHunterMazes().getCell(currCoord).getState() == null 
                        || getHunterMazes().getCell(currCoord).getState() != CellInfo.WALL)) 
                    coordList.add(currCoord);
            }
        }
        
        return randomShoot(coordList);
    }

    private Coordinate randomShoot(ArrayList<Coordinate> coordList ) {
        Random rand = new Random();
        Coordinate coord = null;

        switch (coordList.size()) {
            case 0:
                coord = new Coordinate(rand.nextInt(getHunterMazes().getHeight()), rand.nextInt(getHunterMazes().getWidth()));
                break;
            case 1:
                coord = coordList.get(0);
                break;
            default:
                coord = coordList.get(rand.nextInt(coordList.size()));    
                break;
        }
        shoot(coord);
        return coord;
    }

    private Coordinate getHighestValue() {
        Coordinate res = new Coordinate(0, 0);
        int value = 0;
        for (Coordinate coord : getShootList()) {
            if (value < getMonsterTurn(coord)) {
                value = getMonsterTurn(coord);
                res = coord;
            }
        }
        return res;
    }

    private int getMonsterTurn(Coordinate coord) {
        return getHunterMazes().getMaze()[coord.getRow()][coord.getCol()].getMonsterTurn();
    }
}
