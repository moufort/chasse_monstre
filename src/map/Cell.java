package map;

public class Cell {

    private CellInfo info;
    private int monsterTurn;
    private Coordinate coordinate;

    public Cell(Coordinate coordinate) {
        this.coordinate = coordinate;
        this.info = CellInfo.EMPTY;
        this.monsterTurn = 0;
    }

    public CellInfo getState() {
        return info;
    }
    
    public Coordinate getCoordinate() {
        return coordinate;
    }
    public int getMonsterTurn() {
        return monsterTurn;
    }

    public void setMonsterTurn(int monsterTurn) {
        this.monsterTurn = monsterTurn;
    }

    public void setInfo(CellInfo info){
        this.info = info;
    }

}

