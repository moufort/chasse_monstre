package player;

import java.util.ArrayList;
import java.util.List;

import main.Strategy;
import main.java.fr.univlille.iutinfo.utils.Subject;
import map.Coordinate;

public abstract class Player extends Subject{
    protected List<Strategy> attached;
    protected Coordinate coord;
    protected boolean win;

    protected Player() {
        attached = new ArrayList<>();
    }

    public void attach(Strategy stg) {
        if (! attached.contains(stg)) {
            attached.add(stg);
        }
    }

    public void detach(Strategy stg) {
        if (attached.contains(stg)) {
            attached.remove(stg);
        }
    }

    protected void notifyStg() {
        for (Strategy o : attached) {
            o.update(this.coord);
        }
    }

}