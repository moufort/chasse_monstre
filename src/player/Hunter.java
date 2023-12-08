package player;

import java.util.ArrayList;
import java.util.List;

import javafx.Main;
import map.Boost;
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
            shootBoost(coord);
            win(coord);
            shootList.add(coord);
            
            if(!win){
                notifyObservers(coord);
            }
            return true;
        }
        //regarde si la case contient un boost flash
        
        return false;
    }

    /**
     * Permet de mettre à jour les cases du labyrinthe du chasseur
     * dans un rayon de 3 cases autour de la case tirée.
     * @param coord Coordonnées de la case tirée.
     */
    public void shootBoost(Coordinate coord){
        if(m.getCell(coord).getBoost() == Boost.FLASH){
            //met a jour les casse dans un rayon de 3 cases
            for(int i = coord.getRow() - 2; i <= coord.getRow() + 2; i++){
                for(int j = coord.getCol() - 2; j <= coord.getCol() + 2; j++){
                    if(i >= 0 && i < m.getWidth() && j >= 0 && j < m.getHeight()){
                        hunterMazes.getCell(new Coordinate(i, j)).setInfo(m.getCell(new Coordinate(i, j)).getState());
                        hunterMazes.getCell(new Coordinate(i, j)).setMonsterTurn(m.getCell(new Coordinate(i, j)).getMonsterTurn());
                    }        
                }
            }
        }       
    }

    public List<Coordinate> getShootList() {
        return shootList;
    }
}