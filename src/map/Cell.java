package map;

import javafx.event.Event;

public class Cell {

    private CellInfo info;
    private int monsterTurn;
    private Coordinate coordinate;
    private Boost boost;

    public Cell(Coordinate coordinate) {
        this.coordinate = coordinate;
        this.info = CellInfo.EMPTY;
        this.monsterTurn = 0;
        this.boost = null;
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

    public void setBoost(Boost boost) {
        this.boost = boost;
    }

    public Boost getBoost() {
        return boost;
    }

    public String toString(){
        return "Cell : " + coordinate.toString() + " " + info.toString() + " " + monsterTurn + " " + boost.toString() + "\n";
    }

}
