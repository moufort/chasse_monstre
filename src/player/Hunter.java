package player;

import java.util.ArrayList;
import java.util.List;

import javafx.Main;
import map.CellInfo;
import map.Coordinate;
import map.Mazes;

public class Hunter extends Player {

    private Mazes hunterMazes;
    private Mazes m;
    private boolean win;
    private List<Coordinate> shootList = new ArrayList<>();

    public Hunter(Mazes m) {
        this.m = m;
        this.hunterMazes = new Mazes(m.getWidth(), m.getHeight(), (CellInfo) null);
        win = false;
    }

    public Mazes getHunterMazes() {
        return hunterMazes;
    }

    public void win(Coordinate coord){
        if (m.getCell(coord).getCoordinate().equals(m.MonsterPose())){
            win = true;
            notifyObservers(Main.HUNTER);
        }else if(m.MonsterPose().equals(m.getExit())){
            win = true;
            notifyObservers(Main.MONSTER);
        }
    }

    /**
     * Permet au chasseur d'effectuer un tir sur une cellule/case du labyrinthe.
     * @param coord Coordonnées d'un tir du chasseur.
     * @return Retourne 'true' si le tir a été effectué, 'false' si 
     * le tir n'a pas été effectué.
     */
    public boolean shoot(Coordinate coord){
        if(!m.getCell(coord).getState().equals(null) && !m.getCell(coord).getState().equals(CellInfo.EXIT)){
            hunterMazes.getCell(coord).setInfo(m.getCell(coord).getState());
            hunterMazes.getCell(coord).setMonsterTurn(m.getCell(coord).getMonsterTurn());
            win(coord);
            shootList.add(coord);
            if(!win){
                notifyObservers(coord);
            }
            return true;
        }
        return false;
    }

    public List<Coordinate> getShootList() {
        return shootList;
    }
}