package map;
 
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

import main.java.fr.univlille.iutinfo.utils.Subject;


public class Mazes extends Subject{
    private int width;
    private int height;
    private Cell[][] maze;
    private List<Coordinate> listWall;
    private Random random;
    private Coordinate entry;
    private Coordinate exit;
    private Double obstaclePercentage;

    /**
    * Constructeur de la classe Mazes.
     * @param width
     * @param height
     */
    public Mazes(int width, int height, Double obstaclePercentage) {
        if (width % 2 == 0) this.width = width+1;
        else this.width = width;
        if (height % 2 == 0) this.height = height+1;
        else this.height = height;
        this.listWall = new ArrayList<Coordinate>(width*height);
        this.maze = new Cell[this.height][this.width];
        this.random = new Random();
        this.obstaclePercentage = obstaclePercentage;
        initializeMaze();
        generateMaze(1 ,1);
        setDistantEntryAndExit();
        removeWall();
    }

    /**
     * Constructeur de la classe Mazes.
     * @param width
     * @param height
     * @param cellInfo
     */
    public Mazes(int width, int height, CellInfo cellInfo) {
        if (width % 2 == 0) this.width = width+1;
        else this.width = width;
        if (height % 2 == 0) this.height = height+1;
        else this.height = height;
        
        this.maze = new Cell[this.height][this.width];
        for (int i = 0; i < height ; i++) {
            for (int j = 0; j < width ; j++) {
                maze[i][j] = new Cell(new Coordinate(i, j));
                maze[i][j].setInfo(cellInfo);
            }
        }
    }



    /**
     * Initialise le maze avec des murs
     */
    private void initializeMaze() {
        for (int i = 0; i < height ; i++) {
            for (int j = 0; j < width ; j++) {
                maze[i][j] = new Cell(new Coordinate(i, j));
                maze[i][j].setInfo(CellInfo.WALL);
                if(i != 0 && j != 0 && i !=  width-1 && j != height-1){
                    System.out.println(i+ " , "+ j);
                    listWall.add(new Coordinate(i, j));
                }
                
            }
        }
    }
    /**
     * Génère le labyrinthe en utilisant l'algorithme de backtracking de manière récursive
     * @param x correspond à la position x de la cellule
     * @param y correspond à la position y de la cellule 
     */
    private void generateMaze(int x, int y) {
        maze[y][x].setInfo(CellInfo.EMPTY);
        int[][] directions = {{0, 2}, {2, 0}, {0, -2}, {-2, 0}};
        //change l'ordre des directions
        shuffleArray(directions);
        // pour chaque direction
        for (int[] direction : directions) {
            int dx = direction[1];
            int dy = direction[0];
            int nextX = x + dx;
            int nextY = y + dy;
            // si la cellule suivante est dans le labyrinthe et est un mur
            if (nextX > 0 && nextX < width && nextY > 0 && nextY < height && maze[nextY][nextX].getState()==CellInfo.WALL) {
                int wallX = x + dx / 2;
                int wallY = y + dy / 2;
                maze[wallY][wallX].setInfo(CellInfo.EMPTY);
                listWall.remove(new Coordinate(wallY, wallX));
                generateMaze(nextX, nextY);
            }
        }
    }
    /**
     * Place l'entrée et la sortie du labyrinthe à des positions aléatoires et suffisamment éloignées l'une de l'autre
     */
    private void setDistantEntryAndExit() {
        int sideEntry;
        int sideExit;
        int xExit=0;
        int yExit = 0;
        int xEntry = 0;
        int yEntry =0;
        boolean out = false;
        // tant que l'entrée et la sortie sont trop proches
        do {
            sideEntry = random.nextInt(4); // côté pour l'entrée aléatoire
            sideExit = random.nextInt(4); // côté pour la sortie aléatoire
            
            // en fonction du côté obtenu, oon choisit une position aléatoire sur ce côté pour l'entrée
            switch (sideEntry) {   
                case 0: // Haut
                    xEntry = random.nextInt(width-2) + 1;
                    yEntry = 1;
                    break;
                case 1: // Droite
                    xEntry = width-2;
                    yEntry = random.nextInt(height-2) + 1;
                    break;
                case 2: // Bas
                    xEntry = random.nextInt(width-2) + 1;
                    yEntry = height-2;
                    break;
                case 3: // Gauche
                    xEntry = 1;
                    yEntry = random.nextInt(height-2) + 1;  ;
                    break;
            }
            // en fonction du côté obtenu, on choisit une position aléatoire sur ce côté pour la sortie
            switch (sideExit) {
                case 0: // Haut
                    xExit = random.nextInt(width) ;
                    yExit = 0;
                    break;
                case 1: // Droite
                    xExit = width-1;
                    yExit = random.nextInt(height) ;
                    break;
                case 2: // Bas
                    xExit = random.nextInt(width)   ;
                    yExit = height-1;
                    break;
                case 3: // Gauche
                    xExit = 0;
                    yExit = random.nextInt(height)  ;
                    break;
            }
            if (this.isAccessible(xEntry, yEntry)&& this.isAccessible(xExit, yExit)){
                out = true; 
            }
            
        }
        while ( !out || sideEntry == sideExit);

        maze[xEntry][yEntry].setInfo(CellInfo.MONSTER); 
        maze[xExit][yExit].setInfo(CellInfo.EXIT);
        listWall.remove(new Coordinate(xEntry, yEntry));

        setEntry(new Coordinate(xEntry, yEntry));
        setExit(new Coordinate(xExit, yExit));
    }


    /**
     * regarde si la cell est accessible ou non, c a dire un des 4 voisins est vide
     * @param x
     * @param y
     * @return true si la cell est accessible
     */
    public boolean isAccessible(int x, int y) {
        // regarde si la cell est accessible ou non, c a dire un des 4 voisins est vide
        for (Voisin v : Voisin.values()) {
            int xVoisin = x + v.getDeltaX();
            int yVoisin = y + v.getDeltaY();
            try{
                if (maze[yVoisin][xVoisin].getState() == CellInfo.EMPTY) {
                    return true;
                }
            }catch(ArrayIndexOutOfBoundsException e){}
        }
        return false;
    }



    /** melange les direction de génération du labyrinthe
     * @param array tableau de direction
     */
    private void shuffleArray(int[][] array) {
        int index;
        int tempX;
        int tempY;
        for (int i = array.length - 1; i > 0; i--) {
            index = random.nextInt(i + 1);
            tempX = array[index][0];
            tempY = array[index][1];
            array[index][0] = array[i][0];
            array[index][1] = array[i][1];
            array[i][0] = tempX;
            array[i][1] = tempY;
        }
    }

    /**
     * supprime 10% des murs du labyrinthe
     */
    public void removeWall() {
        int nbWall = (int) (listWall.size()*(1 - obstaclePercentage));
        for (int i = 0; i < nbWall; i++) {
            int index = random.nextInt(listWall.size());
            Coordinate coord = listWall.get(index);
            maze[coord.getRow()][coord.getCol()].setInfo(CellInfo.EMPTY);
            listWall.remove(index);
        }
    }

    // affiche le labyrinthe
    // retourne les coordonnées du monster
    public void printMaze() {
        Coordinate res = new Coordinate(0, 0);
        for (int i = 0; i < height ; i++) {
            for (int j = 0; j < width ; j++) {
                Cell c = maze[i][j];
                if (c.getState() == CellInfo.WALL) {
                    System.out.print( "#" ); // Red color for #
                } else if (c.getState() == CellInfo.MONSTER) {
                    System.out.print("\u001B[32m" + "A" + "\u001B[0m"); // Green color for entry
                    res = c.getCoordinate();
                } else if (c.getState() == CellInfo.EXIT) {
                    System.out.print("\u001B[34m" + "E" + "\u001B[0m"); // Blue color for exit
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }        
    }

    /**
     * retourne la position du monstre
     * @return la position du monstre
     */
    public Coordinate MonsterPose(){
        Coordinate res = new Coordinate(0, 0);
        for (int i = 0; i < height ; i++) {
            for (int j = 0; j < width ; j++) {
                Cell c = maze[i][j];
                if (c.getState() == CellInfo.MONSTER) {
                    return res = c.getCoordinate();
                }
            }
        }          
        return res;

    }

    /**
     * retourne la cellule aux coordonnées données
     * @param width de la cellule
     * @param height de la cellule
     * @return la cellule
     */
    public Cell getCell(int width, int height) {
        return maze[height][width];
    }

    public Cell getCell(Coordinate coord) {
        return maze[coord.getRow()][coord.getCol()];
    }

    /**
     * retourne la largeur du labyrinthe
     * @return la largeur du labyrinthe
     */
    public int getWidth() {
        return width;
    }
    /**
     * retourne la hauteur du labyrinthe
     * @return la hauteur du labyrinthe
     */
    public int getHeight() {
        return height;
    }

    public Coordinate getEntry() {
        return entry;
    }

    public Coordinate getExit() {
        return exit;
    }

    public void setEntry(Coordinate entry) {
        this.entry = entry;
    }
    public void setExit(Coordinate exit) {
        this.exit = exit;
    }

    public  Cell[][] getMaze(){
        return this.maze;
    }

    public static void main(String[] args) {
        Mazes mazes = new Mazes(10, 10, 0.3);
        mazes.printMaze();
        System.out.println(mazes.getEntry().getRow() + " " + mazes.getEntry().getCol());
        System.out.println(mazes.MonsterPose().getRow() + " " + mazes.MonsterPose().getCol());
    }

}
