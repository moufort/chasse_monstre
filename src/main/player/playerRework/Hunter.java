package main.player.playerRework;

import fr.univlille.iutinfo.cam.player.hunter.IHunterStrategy;
import fr.univlille.iutinfo.cam.player.perception.ICellEvent;
import fr.univlille.iutinfo.cam.player.perception.ICoordinate;

public class Hunter {
    protected IHunterStrategy strat;

    public Hunter(int row, int col) {
        this.strat = new HunterStrategyIA();
        strat.initialize(row, col);
    }    

    public ICoordinate play() {
        return strat.play();
    }

    public void update(ICellEvent arg0) {
        strat.update(arg0);
    }
}
