package main.player;

import java.util.ArrayList;
import java.util.List;

import main.map.Boost;
import main.map.Cell;
import main.map.CellInfo;
import main.map.Coordinate;
import main.map.Mazes;

public class Hunter extends Player {

    private Mazes hunterMazes;
    private Mazes m;
    private Cell bestMonsterTurn;

    public Hunter(Mazes m) {
        this.m = m;
        this.hunterMazes = new Mazes(m.getWidth(), m.getHeight(), (CellInfo) null);
        this.bestMonsterTurn = new Cell(new Coordinate(0, 0));
    }

    public Mazes getHunterMazes() {
        return hunterMazes;
    }

    /**
     * Permet au chasseur d'effectuer un tir sur une cellule/case du labyrinthe.
     * @param coord Coordonnées d'un tir du chasseur.
     * @return Retourne 'true' si le tir a été effectué, 'false' si 
     * le tir n'a pas été effectué.
     */
    public boolean shoot(Coordinate coord){
        if(!m.getCell(coord).getState().equals(null)){
            
            if (m.getCell(coord).getState().equals(CellInfo.EXIT)) hunterMazes.getCell(coord).setInfo(CellInfo.WALL);
            else hunterMazes.getCell(coord).setInfo(m.getCell(coord).getState());

            hunterMazes.getCell(coord).setMonsterTurn(m.getCell(coord).getMonsterTurn());
            shootBoost(coord);

            if (this.hunterMazes.getCell(coord).getMonsterTurn() > this.bestMonsterTurn.getMonsterTurn()) {
                this.bestMonsterTurn = this.hunterMazes.getCell(coord);
            }
            
            notifyObservers(coord);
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
            m.getCell(coord).setBoost(null);
        }       
    }

    public Cell getBestCell() {
        return bestMonsterTurn;
    }
}