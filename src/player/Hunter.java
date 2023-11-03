package player;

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

    /**
     * Permet au chasseur d'effectuer un tir sur une cellule/case du labyrinthe.
     * @param coord Coordonnées d'un tir du chasseur.
     * @return Retourne 'true' si le tir a été effectué, 'false' si 
     * le tir n'a pas été effectué.
     */
    public boolean shoot(Coordinate coord) {
        if(m.getCell(coord.getCol(), coord.getRow()).getState().equals(CellInfo.MONSTER)) {
           hunterMazes.getCell(coord.getCol(), coord.getRow()).setInfo(CellInfo.MONSTER);
           System.out.println("Monstre trouvé !\nVictoire du Chasseur !");
           return true; 
        } else if(m.getCell(coord.getCol(), coord.getRow()).getState().equals(CellInfo.WALL)) {
           hunterMazes.getCell(coord.getCol(), coord.getRow()).setInfo(CellInfo.WALL); 
           System.out.println("La case sur laquelle vous venez de tirer est un mur !");
           return true; 
        } else if(m.getCell(coord.getCol(), coord.getRow()).getState().equals(CellInfo.EXIT)) { 
           return true; 
        } else if(m.getCell(coord.getCol(), coord.getRow()).getState().equals(CellInfo.EMPTY)) {
           hunterMazes.getCell(coord.getCol(), coord.getRow()).setInfo(CellInfo.EMPTY); 
           System.out.println("La case sur laquelle vous venez de tirer est une case vide.");
           return true;
        } else if(m.getCell(coord.getCol(), coord.getRow()).getMonsterTurn() >= 0) {
           hunterMazes.getCell(coord.getCol(), coord.getRow()).setMonsterTurn(m.getCell(coord.getCol(), coord.getRow()).getMonsterTurn()); 
           System.out.println("La case sur laquelle vous venez de tirer fut occupée par le monstre lors du tour " + m.getCell(coord.getCol(), coord.getRow()).getMonsterTurn() + ".");
           return true;
        }
        return false;
    }

    public Mazes getHunterMazes() {
        return hunterMazes;
    }

    //////////////////// Proposition //////////////////////

    /**
     * Permet au chasseur d'effectuer un tir sur une cellule/case du labyrinthe.
     * @param coord Coordonnées d'un tir du chasseur.
     * @return Retourne 'true' si le tir a été effectué, 'false' si 
     * le tir n'a pas été effectué.
     */
    public boolean shoot2(Coordinate coord){
        if(!m.getCell(coord.getCol(), coord.getRow()).getState().equals(null)){
            if(m.getCell(coord.getCol(), coord.getRow()).getState().equals(CellInfo.EXIT)){
                hunterMazes.getCell(coord.getCol(), coord.getRow()).setInfo(CellInfo.EMPTY);
            }else{
                hunterMazes.getCell(coord.getCol(), coord.getRow()).setInfo(m.getCell(coord.getCol(), coord.getRow()).getState());
                hunterMazes.getCell(coord.getCol(), coord.getRow()).setMonsterTurn(m.getCell(coord.getCol(), coord.getRow()).getMonsterTurn());
            }
            return true;
        }
        return false;
    }

}
