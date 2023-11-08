package player;

import map.Cell;
import map.CellInfo;
import map.Coordinate;
import map.Mazes;

public class Hunter extends Player {

    private Mazes hunterMazes;
    private Mazes m;
    private boolean hunterWins;

    public Hunter(Mazes m) {
        this.m = m;
        initialize(m.getWidth(), m.getHeight());
    }

    /**
     * Initialisation du labyrinthe visible par le chasseur.
     * @param nbRows Nombres de lignes du labyrinthe.
     * @param nbCols Nombres de colonnes du labyrinthe.
     */
    public void initialize(int nbCols, int nbRows) {
        this.hunterMazes = new Mazes(nbCols, nbRows, null);
    }
    
    public void setHunterWins(boolean value) {
        this.hunterWins = value;
    }

    public boolean getHunterWins() {
        return this.hunterWins;
    }

    public Mazes getHunterMazes() {
        return hunterMazes;
    }

    public boolean monsterWin(){
        return true;

    }

    /**
     * Permet au chasseur d'effectuer un tir sur une cellule/case du labyrinthe.
     * @param coord Coordonnées d'un tir du chasseur.
     * @return Retourne 'true' si le tir a été effectué, 'false' si 
     * le tir n'a pas été effectué.
     */
    public boolean shoot(Coordinate coord){
        Cell mCell = m.getCell(coord.getCol(), coord.getRow());
        Cell hunterMazesCell = hunterMazes.getCell(coord.getCol(), coord.getRow());
        if(!mCell.getState().equals(null)){
            if(mCell.getState().equals(CellInfo.EXIT)){
                hunterMazesCell.setInfo(CellInfo.EMPTY);
            } else if(mCell.getState().equals(CellInfo.MONSTER)) {
                hunterMazesCell.setInfo(CellInfo.MONSTER);
                setHunterWins(true);
            }else{
                hunterMazesCell.setInfo(mCell.getState());
                hunterMazesCell.setMonsterTurn(mCell.getMonsterTurn());
            }
            return true;
        }
        return false;
    }

}
