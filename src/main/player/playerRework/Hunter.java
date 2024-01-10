package main.player.playerRework;

import fr.univlille.iutinfo.cam.player.hunter.IHunterStrategy;
import fr.univlille.iutinfo.cam.player.perception.ICellEvent;
import fr.univlille.iutinfo.cam.player.perception.ICellEvent.CellInfo;
import fr.univlille.iutinfo.cam.player.perception.ICoordinate;
import main.java.fr.univlille.iutinfo.utils.Subject;
import main.map.Boost;
import main.map.Cell;
import main.map.Coordinate;
import main.map.Mazes;

public class Hunter extends Subject{
    protected IHunterStrategy strat;


    public Hunter(int row, int col) {
        this.strat = new HunterStrategyIA();
        strat.initialize(row, col);
    }
    public Hunter(Mazes maze) {
        this.strat = new HunterStrategy(maze);
    }

    public ICoordinate play() {
        ICoordinate coord = strat.play();
        notifyObservers(coord);
        return coord;
    }


    public void update(ICellEvent arg0) {
        strat.update(arg0);
    } 
}