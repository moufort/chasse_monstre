package map;
 
import java.util.Random;


public class Mazes {
    private int width;
    private int height;
    private Cell[][] maze;
    private Random random;

    /**
    * Constructeur de la classe Mazes.
     * @param width
     * @param height
     */
    public Mazes(int width, int height) {
        this.width = 2*width;
        this.height = height;
        this.maze = new Cell[2 * this.height + 1][2 * this.width + 1];
        this.random = new Random();
        initializeMaze();
        generateMaze(1, 1);
        setDistantEntryAndExit();
    }

    /**
     * Constructeur de la classe Mazes.
     * @param width
     * @param height
     * @param cellInfo
     */
    public Mazes(int width, int height, CellInfo cellInfo) {
        this.width = 3*width;
        this.height = height;
        this.maze = new Cell[2 * this.height + 1][2 * this.width + 1];
        for (int i = 0; i < 2 * height + 1; i++) {
            for (int j = 0; j < 2 * width + 1; j++) {
                maze[i][j] = new Cell(new Coordinate(i, j));
                maze[i][j].setInfo(cellInfo);
            }
        }
    }

    /**
     * Initialise le maze avec des murs
     */
    private void initializeMaze() {
        for (int i = 0; i < 2 * height + 1; i++) {
            for (int j = 0; j < 2 * width + 1; j++) {
                maze[i][j] = new Cell(new Coordinate(i, j));
                maze[i][j].setInfo(CellInfo.WALL);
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
            if (nextX > 0 && nextX < 2 * width && nextY > 0 && nextY < 2 * height && maze[nextY][nextX].getState()==CellInfo.WALL) {
                int wallX = x + dx / 2;
                int wallY = y + dy / 2;
                maze[wallY][wallX].setInfo(CellInfo.EMPTY);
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
        int xS=0;
        int yS = 0;
        int xE = 0;
        int yE =0;
        // tant que l'entrée et la sortie sont trop proches
        do {
            sideEntry = random.nextInt(4); // côté pour l'entrée aléatoire
            sideExit = random.nextInt(4); // côté pour la sortie aléatoire
            
            // en fonction du côté obtenu, oon choisit une position aléatoire sur ce côté pour l'entrée
            switch (sideEntry) {   
                case 0: // Haut
                    xS = random.nextInt(width) * 2 + 1;
                    yS = 1;
                    break;
                case 1: // Droite
                    xS = 2 * width-1;
                    yS = random.nextInt(height) * 2 + 1;
                    break;
                case 2: // Bas
                    xS = random.nextInt(width) * 2 + 1;
                    yS = 2 * height-1;
                    break;
                case 3: // Gauche
                    xS = 1;
                    yS = random.nextInt(height) * 2 + 1;
                    break;
            }
            // en fonction du côté obtenu, on choisit une position aléatoire sur ce côté pour la sortie
            switch (sideExit) {
                case 0: // Haut
                    xE = random.nextInt(width) * 2 + 1;
                    yE = 0;
                    break;
                case 1: // Droite
                    xE = 2 * width;
                    yE = random.nextInt(height) * 2 + 1;
                    break;
                case 2: // Bas
                    xE = random.nextInt(width) * 2 + 1;
                    yE = 2 * height;
                    break;
                case 3: // Gauche
                    xE = 0;
                    yE = random.nextInt(height) * 2 + 1;
                    break;
            }

        }// tant que l'entrée et la sortie sont trop proches
         while (Math.abs(xS - xE) < width && Math.abs(yS - yE) < height);

        maze[yS][xS].setInfo(CellInfo.MONSTER); 
        maze[yE][xE].setInfo(CellInfo.EXIT);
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

    // affiche le labyrinthe
    // retourne les coordonnées du monster
    public Coordinate printMaze() {
        Coordinate res = new Coordinate(0, 0);
        for (int i = 0; i < 2 * height + 1; i++) {
            for (int j = 0; j < 2 * width + 1; j++) {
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

    public static void main(String[] args) {
        Mazes mazes = new Mazes(5, 5);
        mazes.printMaze();
    }

}
