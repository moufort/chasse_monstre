package player;

import map.Cell;
import map.CellInfo;
import map.Coordinate;
import map.Mazes;

public class Hunter extends Player {

    private Mazes hunterMazes;
    private Mazes m;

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
        this.win = value;
    }

    public boolean getHunterWins() {
        return this.win;
    }

    public Mazes getHunterMazes() {
        return hunterMazes;
    }
    /*
     * Permet de savoir si le chasseur a gagné.
     */
    public boolean hunterWin(Coordinate coord){
        return m.getCell(coord).getCoordinate().equals(m.MonsterPose());
    }

    public boolean monsterWin(Coordinate coord){
        return m.getCell(coord).equals(m.getExit());
    }

    /**
     * Permet au chasseur d'effectuer un tir sur une cellule/case du labyrinthe.
     * @param coord Coordonnées d'un tir du chasseur.
     * @return Retourne 'true' si le tir a été effectué, 'false' si 
     * le tir n'a pas été effectué.
     */
    public boolean shoot(Coordinate coord){
        if(!m.getCell(coord).getState().equals(null)){
            if(m.getCell(coord).getState().equals(CellInfo.EXIT)){
                hunterMazes.getCell(coord).setInfo(CellInfo.EMPTY);
            }            
            else{
                hunterMazes.getCell(coord).setInfo(m.getCell(coord).getState());
                hunterMazes.getCell(coord).setMonsterTurn(m.getCell(coord).getMonsterTurn());
            }
            setHunterWins(hunterWin(coord));
            
            return true;
        }
        return false;
    }
}
