package main.player.playerRework;

import fr.univlille.iutinfo.cam.player.monster.IMonsterStrategy;
import fr.univlille.iutinfo.cam.player.perception.ICellEvent;
import fr.univlille.iutinfo.cam.player.perception.ICoordinate;
import main.java.fr.univlille.iutinfo.utils.Subject;
import main.map.Coordinate;

public class Monster extends Subject{
    protected IMonsterStrategy strat;
    private Coordinate coord;

    public Monster(ICellEvent monster, ICellEvent exit, boolean[][] maze) {
        this.coord = (Coordinate) monster.getCoord();
        this.strat = new MonsterStrategyIA();
        strat.initialize(maze);
        strat.update(monster);
        strat.update(exit);
    }

    public ICoordinate play() {
        ICoordinate oldCoord = coord;
        coord = (Coordinate) strat.play();
        notifyObservers(oldCoord);
        return oldCoord;
    }

    public void update(ICellEvent arg0) {
        strat.update(arg0);
    }

    public Coordinate getCoord() {
        return coord;
    }

    
}
