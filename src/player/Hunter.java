package player;

import map.CellInfo;
import map.Coordinate;
import map.Mazes;

public class Hunter extends Player {

    private Mazes hunterMazes;
    private Mazes m;
    private Monster monster;

    public Hunter(Mazes m, Monster monster) {
        this.m = m;
        this.monster = monster;
    }

    /**
     * Initialisation du labyrinthe visible par le chasseur.
     * @param nbRows Nombres de lignes du labyrinthe.
     * @param nbCols Nombres de colonnes du labyrinthe.
     */
    public void initialize(int nbRows, int nbCols) {
        hunterMazes = new Mazes(nbRows, nbCols);
    }

    /**
     * @param coord Coordonnées d'un tir du chasseur.
     * @return Retourne 'true' si le tir a été effectué, 'false' si 
     * le tir n'a pas été effectué.
     */
    boolean shoot(Coordinate coord) {
        if((coord.getCol() == monster.getCoord().getCol()) && (coord.getRow() == monster.getCoord().getRow())) {
           //m.getCell(coord.getCol(), coord.getRow()).setInfo(CellInfo.HUNTER);
           System.out.println("Monstre trouvé !\nVictoire du Chasseur !");
           return true; 
        } else if(m.getCell(coord.getCol(), coord.getRow()).getState().equals(CellInfo.WALL)) {
           System.out.println("La case sur laquelle vous venez de tirer est un mur !");
           return true; 
        } else if(m.getCell(coord.getCol(), coord.getRow()).getState().equals(CellInfo.EXIT)) {
           return true; 
        } else if(m.getCell(coord.getCol(), coord.getRow()).getState().equals(CellInfo.EMPTY)) {
           System.out.println("La case sur laquelle vous venez de tirer est une case vide.");
           return true;
        }
        return false;
    }
}
