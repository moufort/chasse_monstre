package player;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import map.CellInfo;
import map.Coordinate;
import map.Mazes;

public class Monster extends Player {
    static final int DOWN = 0;
    static final int RIGHT = 1;
    static final int UP = 2;
    static final int LEFT = 3;

    boolean[][] maze;

    public Monster(Coordinate coord) {
        super();
        this.coord = coord;
    }

    public void initialize(boolean[][] maze) {
        this.maze =  maze;
    }

    public void initialize(Mazes maze) {
        initialize(toMonsterTab(maze));
    }

    public void setCoord(Coordinate coord) {
        this.coord = coord;
    }

    public Coordinate getCoord() {
        return this.coord;
    }
    
    public void move(Coordinate coord) {
        setCoord(coord);
    }

    /**Converti un tableau de Cell en tableau de boolean
     * @param maze le Mazes à convertir
     * @return un tableau de boolean à 2 dimenssions où true correspond à WALL et false correspond à EMPTY
     */
    public boolean[][] toMonsterTab(Mazes maze) {
        boolean[][] res = new boolean[2 * maze.getHeight() + 1][2 * maze.getWidth() + 1];
        for (int i = 0; i < 2 * maze.getWidth() + 1; i++) {
            for (int j = 0; j < 2 * maze.getHeight() + 1; j++) {
                if (maze.getCell(i, j).getState().equals(CellInfo.WALL)) {
                    res[j][i] = true;
                } else res[j][i] = false;
            }
        }
        return res;
    }

    /**Choisi une coordonnée pour le monstre qui lui permettra de bouger
     * @return la coordonnée choisie par le monstre
     */
    public Coordinate play() {
        ArrayList<Integer> moveList = new ArrayList<>(); 
        if (coord.getRow() != maze.length-1 && !maze[coord.getRow()+1][coord.getCol()]) moveList.add(DOWN);
        if (coord.getCol() != maze[0].length-1 && !maze[coord.getRow()][coord.getCol()+1]) moveList.add(RIGHT);
        if (coord.getRow() != 0 && !maze[coord.getRow()-1][coord.getCol()]) moveList.add(UP);
        if (coord.getCol() != 0 && !maze[coord.getRow()][coord.getCol()-1]) moveList.add(LEFT);

        switch (moveList.get(askMove(moveList))) {
            case 0:
                setCoord(new Coordinate(coord.getRow()+1, coord.getCol()));
                break;
            case 1:
                setCoord(new Coordinate(coord.getRow(), coord.getCol()+1));
                break;
            case 2:
                setCoord(new Coordinate(coord.getRow()-1, coord.getCol()));
                break;
            case 3:
                setCoord(new Coordinate(coord.getRow(), coord.getCol()-1));
                break;
        }

        System.out.println("Monster coordonnée :  colonne : " + coord.getCol() + "   ligne :  " + coord.getRow());

        return coord;
    }

    /** Demande au joueur l'action qu'il veut faire parmis celles disponibles
     * @param moveList liste des déplacements possibles
     * @return le choix du joueur sous forme d'int (r   ndom pour le moment)
     */
    public int askMove(List<Integer> moveList) {
        Random r = new Random();
        return r.nextInt(moveList.size());
    }

    public boolean[][] getMaze() {
        return maze;
    }

    

//////////////////// Proposition //////////////////////

    /** Bouge la position du monstre en fonction d'une case donnée par le joueur
     * @param newCoord les nouvelles coordonée donnée par le joueur
     * @return un boolean qui indique si le déplacement est réussi
     */
    public boolean play(Coordinate newCoord) {
        boolean valide = false;
        if(!maze[newCoord.getRow()][newCoord.getCol()]){
            if (coord.getRow() != maze.length-1 && newCoord.getCol() == coord.getCol() && newCoord.getRow() == coord.getRow()+1) valide = move(DOWN);
            else if (coord.getCol() != maze[0].length-1 && newCoord.getCol() == coord.getCol()+1 && newCoord.getRow() == coord.getRow()) valide = move(RIGHT);
            else if (coord.getRow() != 0 && newCoord.getCol() == coord.getCol() && newCoord.getRow() == coord.getRow()-1) valide = move(UP);
            else if (coord.getCol() != 0 && newCoord.getCol() == coord.getCol()-1 && newCoord.getRow() == coord.getRow()) valide = move(LEFT);
        }
        return valide;
    }

    /** déplace le monstre selon une direction donnée
     * @param direction Le numéro de la direction
     * @return un boolean qui indique si le déplacement est réussi
     */
    public boolean move(int direction) {
        boolean valide = false;
        switch (direction) {
            case 0:
                setCoord(new Coordinate(coord.getRow()+1, coord.getCol()));
                valide = true;
                break;
            case 1:
                setCoord(new Coordinate(coord.getRow(), coord.getCol()+1));
                valide = true;
                break;
            case 2:
                setCoord(new Coordinate(coord.getRow()-1, coord.getCol()));
                valide = true;
                break;
            case 3:
                setCoord(new Coordinate(coord.getRow(), coord.getCol()-1));
                valide = true;
                break;
        }
        return valide;
    }
}
