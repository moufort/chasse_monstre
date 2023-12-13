package main.player;


import java.util.ArrayList;
import java.util.Random;
import main.map.CellInfo;
import main.map.Coordinate;
import main.map.Mazes;

public class HunterStrategy extends Hunter{

    public HunterStrategy(Mazes m) {
        super(m);
    }
    
    public Coordinate play(int turn) {
        int range = 0;
        int cellValue;
        Coordinate bestValueCoord = new Coordinate(0, 0);
        for (Coordinate coord : getShootList()) {
            cellValue = getHunterMazes().getMaze()[coord.getRow()][coord.getCol()].getMonsterTurn();
            System.out.println(cellValue);
            if (cellValue - turn > range) {
                range =  cellValue - turn;
                bestValueCoord = coord;
                System.out.println(range);
            }
        }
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
        Random rand = new Random();
        Coordinate coord = null;

        switch (coordList.size()) {
            case 0:
                coord = new Coordinate(rand.nextInt(getHunterMazes().getHeight()-2)+1, rand.nextInt(getHunterMazes().getWidth()-2)+1);
                break;
            case 1:
                coord = coordList.get(0);
                break;
            default:
                coord = coordList.get(rand.nextInt(coordList.size()));    
                break;
        }
        System.out.println(coord.getCol() + " : " + coord.getRow());
        shoot(coord);
        return coord;
    }
}
