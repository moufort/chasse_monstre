package main.player.playerRework;

import java.util.Stack;

import fr.univlille.iutinfo.cam.player.monster.IMonsterStrategy;
import fr.univlille.iutinfo.cam.player.perception.ICellEvent;
import fr.univlille.iutinfo.cam.player.perception.ICoordinate;
import main.java.fr.univlille.iutinfo.utils.Subject;
import main.map.Coordinate;

public class MonsterStrategyIA extends Subject implements IMonsterStrategy {
    protected boolean[][] maze;
    protected ICoordinate coord = null;
    protected ICoordinate exit = null;
    protected Boolean marques[][];
    protected Stack<ICoordinate> path = new Stack<>();
    protected int index;
    private ICellEvent updCell;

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

    public ICoordinate play(){
        // ICoordinate oldCoordinate = coord;
        ICoordinate oldCoordinate = serachWay();
        notifyObservers(oldCoordinate);
        return oldCoordinate;
    }
    
    public ICoordinate serachWay() {
        if (coord == null) return null;
        ///On continue notre chemin s'il est toujours valide

        if (!shootInvalidPath() && !path.isEmpty()) {
            index++;
            System.out.println(path.get(index));
            setCoord(path.get(index));
            notifyObservers(coord);
            return path.get(index);
        }


        reinitialize();
        path.add(this.coord);
        poserMarque(path.peek());

        ///On essaie de trouver un chemin, s'il n'y en a pas on agit aléatoirement
        if (this.exit == null || !findPath()) {
            reinitialize();
            setCoord(nextNeighboor(this.coord));
            return this.coord;
        }
        
        setCoord(path.get(index));
        return path.get(index);
    }

    private boolean shootInvalidPath() {
        for (int i = 0; i < path.size(); i++) {
            if (i > index && equalsCoord(path.get(i), updCell.getCoord())) return true;
        }
        return false;
    }

    private boolean findPath() {
        ICoordinate currentCoord;
        while (!path.isEmpty()) {
            currentCoord = path.peek();
            if (currentCoord.getCol() == this.exit.getCol() && currentCoord.getRow() == this.exit.getRow()) return true;
            else {
                checkDeadEnd(currentCoord);

            }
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
        for (Voisin v : orderVoisin()) {
            int x = coord2.getRow()+v.getDeltaX();
            int y = coord2.getCol()+v.getDeltaY();
            if (x >= 0 && y >= 0 && x < this.maze.length && y < this.maze[0].length 
                && (updCell == null || !equalsCoord(coord2, updCell.getCoord())) 
                && !this.maze[x][y] && !marques[x][y]) { 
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

    private boolean equalsCoord(ICoordinate coord,  ICoordinate other) {
        return coord.getCol() == other.getCol() && coord.getRow() == other.getRow();
    }

    private Voisin[] orderVoisin() {
        Voisin v1;
        Voisin v2;
        if (coord.getCol() > exit.getCol()) v1 = Voisin.GAUCHE;
        else v1 = Voisin.DROITE;
        if(coord.getRow() > exit.getRow()) v2 = Voisin.HAUT;
        else v2 = Voisin.BAS;
        return Voisin.values(v1, v2);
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
                this.updCell = arg0;
                break;
        }
    }

    /**
     * Enumération des différents voisins
     */
    public enum Voisin {
        DROITE(0, 1),
        BAS(1, 0),
        GAUCHE(0, -1),
        HAUT(-1, 0);

        private int deltaX, deltaY;

        /**
         * Retourne le déplacement en X
         * @return
         */
        public int getDeltaX() {
            return deltaX;
        }

        /**
         * Retourne le déplacement en Y
         * @return
         */
        public int getDeltaY() {
            return deltaY;
        }

        /**
         * Constructeur de la classe Voisin
         * @param x
         * @param y
         */
        private Voisin(int x, int y) {
            deltaX = x;
            deltaY = y;
        }

        static public Voisin[] values(Voisin v1, Voisin v2) {
            Voisin[] res = new Voisin[4];
            for (Voisin voisin : values()) {
                if (voisin.equals(v1)) res[0] = voisin;
                else if (voisin.equals(v2)) res[1] = voisin;
                else if (res[2] == null) res[2] = voisin;
                else res[3] = voisin;
            }
            return res;
        }
    }
}
