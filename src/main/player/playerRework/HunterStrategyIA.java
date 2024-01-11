package main.player.playerRework;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

import fr.univlille.iutinfo.cam.player.hunter.IHunterStrategy;
import fr.univlille.iutinfo.cam.player.perception.ICellEvent;
import fr.univlille.iutinfo.cam.player.perception.ICoordinate;
import fr.univlille.iutinfo.cam.player.perception.ICellEvent.CellInfo;
import main.java.fr.univlille.iutinfo.utils.Subject;
import main.map.Cell;
import main.map.Coordinate;

public class HunterStrategyIA extends Subject implements IHunterStrategy {
    protected ICellEvent[][] maze;
    protected ICellEvent bestCell = new Cell(new Coordinate(0, 0));
    protected int height;
    protected int width;
    protected int turn = 0;

    @Override
    public void initialize(int arg0, int arg1) {
        this.maze = new ICellEvent[arg0][arg1];
        this.width = arg0;
        this.height = arg1;
    }

    @Override
    public void update(ICellEvent arg0) {
        setCell(arg0);
        updateBestCell(arg0);
    }

    @Override
    public ICoordinate play() {
        ICoordinate res;
        int range = 0;
        if (this.bestCell.getTurn() > 0) range = turn - bestCell.getTurn();
        if (range == 0) res = randomPick();
        else res = randomPick(coordInRange(bestCell.getCoord(), range));
        notifyObservers(res);
        return res;
    }

    private ArrayList<ICoordinate> coordInRange(ICoordinate coord, int range) {
        ArrayList<ICoordinate> res = new ArrayList<>();
        ICoordinate tmp;
        for (int i = -range; i <= range; i++) {
            for (int j = -range; j <= range; j++) {
                tmp = new Coordinate(coord.getRow()+i, coord.getCol()+j);
                if (Math.abs(i) + Math.abs(j) <= range && validCoord(tmp) 
                    && getCell(tmp).getState() != CellInfo.WALL
                    && (Math.abs(i) + Math.abs(j))%2 == range%2) {
                    res.add(tmp);
                }
            }
        }
        return res;
    }

    private boolean validCoord(ICoordinate coord) {
        return coord.getRow() > 0 && coord.getCol() > 0 &&  coord.getCol() < width &&  coord.getRow() < height;
    }

    private ICoordinate randomPick(ArrayList<ICoordinate> list) {
        Collections.shuffle(list);
        return list.get(0);
    }

    private ICoordinate randomPick() {
        Random rand = new Random();
        return new Coordinate(rand.nextInt(this.height-2)+1, rand.nextInt(this.width-2)+1);
    }

    private ICellEvent getCell(ICoordinate coord) {
        return this.maze[coord.getCol()][coord.getRow()];
    }

    private void setCell(ICellEvent cell) {
        this.maze[cell.getCoord().getCol()][cell.getCoord().getRow()] = cell;
    }

    private void updateBestCell(ICellEvent res) {
        if (res.getTurn() > this.bestCell.getTurn()) {
            this.bestCell = res;
        }
    }
}
