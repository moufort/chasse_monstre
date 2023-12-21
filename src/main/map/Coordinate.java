package main.map;

/**
 * Classe qui représente une coordonnée
 */
public class Coordinate {
    private int row;
    private int col;

    /**
     * Constructor de la clase Coordinate
     * @param row
     * @param col
     */
    public Coordinate(int row, int col) {
        this.row = row;
        this.col = col;
    }
    
    /**
     * Retourne la ligne de la coordonnée
     * @return
     */
    public int getRow() {
        return row;
    }

    /**
     * Modifie la ligne de la coordonnée
     * @param row
     */
    public void setRow(int row) {
        this.row = row;
    }

    /**
     * Retourne la colonne de la coordonnée
     * @return
     */
    public int getCol() {
        return col;
    }

    /**
     * Modifie la colonne de la coordonnée
     * @param col
     */
    public void setCol(int col) {
        this.col = col;
    }

    /**
     * Retourne la coordonnée sous forme de chaine de caractères
     * @return String
     */
    public String toString(){
        return "(" + row + "," + col + ")";
    }

    /**
     * Methode qui compare deux coordonnées entre elles
     * @param obj
     * @return boolean
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Coordinate other = (Coordinate) obj;
        if (row != other.row)
            return false;
        if (col != other.col)
            return false;
        return true;
    }

   
}
