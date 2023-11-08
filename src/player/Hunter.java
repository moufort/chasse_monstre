package player;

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
        if(!m.getCell(coord.getCol(), coord.getRow()).getState().equals(null)){
            if(m.getCell(coord.getCol(), coord.getRow()).getState().equals(CellInfo.EXIT)){
                hunterMazes.getCell(coord.getCol(), coord.getRow()).setInfo(CellInfo.EMPTY);
            } else if(m.getCell(coord.getCol(), coord.getRow()).getState().equals(CellInfo.MONSTER)) {
                hunterMazes.getCell(coord.getCol(), coord.getRow()).setInfo(CellInfo.MONSTER);
                setHunterWins(true);
            }else{
                hunterMazes.getCell(coord.getCol(), coord.getRow()).setInfo(m.getCell(coord.getCol(), coord.getRow()).getState());
                hunterMazes.getCell(coord.getCol(), coord.getRow()).setMonsterTurn(m.getCell(coord.getCol(), coord.getRow()).getMonsterTurn());
            }
            return true;
        }
        return false;
    }

}
