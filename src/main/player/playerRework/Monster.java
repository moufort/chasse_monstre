package main.player.playerRework;

import fr.univlille.iutinfo.cam.player.monster.IMonsterStrategy;
import fr.univlille.iutinfo.cam.player.perception.ICellEvent;
import fr.univlille.iutinfo.cam.player.perception.ICoordinate;

public class Monster {
    protected IMonsterStrategy strat;

    public Monster(ICellEvent monster, ICellEvent exit, boolean[][] maze) {
        this.strat = new MonsterStrategyIA();
        strat.initialize(maze);
        strat.update(monster);
        strat.update(exit);
    }

    public ICoordinate play() {
        return strat.play();
    }

    public void update(ICellEvent arg0) {
        strat.update(arg0);
    }
}
