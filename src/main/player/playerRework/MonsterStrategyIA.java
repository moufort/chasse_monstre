package main.player.playerRework;

import java.util.Stack;

import fr.univlille.iutinfo.cam.player.monster.IMonsterStrategy;
import fr.univlille.iutinfo.cam.player.perception.ICellEvent;
import fr.univlille.iutinfo.cam.player.perception.ICoordinate;
import main.map.Coordinate;
import main.map.Voisin;

public class MonsterStrategyIA extends Strategy implements IMonsterStrategy {
    protected boolean[][] maze;
    protected ICoordinate coord = null;
    protected ICoordinate exit = null;
    protected Boolean marques[][];
    protected Stack<ICoordinate> path = new Stack<>();
    protected int index;

    @Override
    public void initialize(boolean[][] arg0) {
        this.marques = new Boolean[arg0.length][arg0[0].length];
        this.maze = arg0;
    }
    
    public void reinitialize() {
        for (int i = 0; i < marques.length; i++) {
            for (int j = 0; j < marques[0].length; j++) {
                marques[i][j] = false;
            }
        }
        path.clear();
        index = 1;
    }
    
    public ICoordinate play() {
        if (coord == null) return null;
        ///On continue notre chemin s'il est toujours valide
        if (!shootInvalidPath() && !path.isEmpty()) {
            index++;
            setCoord(path.get(index));
            return path.get(index);
        }

        reinitialize();
        path.add(this.coord);
        poserMarque(path.peek());

        ///On essaie de trouver un chemin, s'il n'y en a pas on agit aléatoirement
        if (this.exit == null || !findPath()) {
            reinitialize();
            setCoord(nextNeighboor(this.coord));
            return nextNeighboor(this.coord);
        }
        
        setCoord(path.get(index));
        return path.get(index);
    }

    private boolean shootInvalidPath() {
        for (int i = 0; i < path.size(); i++) {
            if (i > index && path.get(i).equals(updCell)) {
                return true;
            }
        }
        return false;
    }

    private boolean findPath() {
        ICoordinate currentCoord;
        while (!path.isEmpty()) {
            currentCoord = path.peek();
            if (currentCoord.equals(this.exit)) return true;
            else checkDeadEnd(currentCoord);
        }
        return false;
    }

    private void checkDeadEnd(ICoordinate coord) {
        ICoordinate neighboor = nextNeighboor(coord);
        if (neighboor == null) path.pop();
        else {
            poserMarque(neighboor);
            path.push(neighboor);
        }
    }

    private void poserMarque(ICoordinate ICoordinate) {
        marques[ICoordinate.getRow()][ICoordinate.getCol()] = true;
    }

    private ICoordinate nextNeighboor(ICoordinate coord2) {
        for (Voisin v : Voisin.values()) {
            int x = coord2.getRow()+v.getDeltaX();
            int y = coord2.getCol()+v.getDeltaY();
            if (x >= 0 && y >= 0 && x < this.maze.length && y < this.maze[0].length && !coord2.equals(updCell) && !this.maze[x][y] && !marques[x][y]) { 
                return new Coordinate(x, y);
            }
        }
        return null;
    }

    public boolean setCoord(ICoordinate ICoordinate) {
        if (ICoordinate.getCol() >= maze.length || ICoordinate.getCol() < 0 || ICoordinate.getRow() >= maze[0].length || ICoordinate.getRow() < 0) return false;
        this.coord = ICoordinate;
        return true;
    }

    @Override 
    public void update(ICellEvent arg0) {
        switch (arg0.getState()) {
            case MONSTER:
                this.coord = arg0.getCoord();
                break;

            case EXIT:
                this.exit = arg0.getCoord();
                break;

            default:
                super.update(arg0);
                break;
        }
    }
}
