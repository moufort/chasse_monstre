package map;

public class Mazes {
    private Cell[][] cells;
    private int row;
    private int col;
    
    public Mazes(int row, int col) {
        this.row = row;
        this.col = col;
        cells = new Cell[row][col];
        for(int i = 0; i < row; i++) {
            for(int j = 0; j < col; j++)
                cells[i][j] = new Cell(new Coordinate(i, j));
        }
        
    }


    public void showMaze() {
        for(int i = 0; i < row; i++) {
            for(int j = 0; j < col; j++)
                System.out.print(cells[i][j].getState().ordinal() + " ");
            System.out.println();
        }
    }

    // générer le labyrinthe qui relie la case de Monster et la case de Exit
    public void generateMaze() {
        setEntrance();
        setExit();


                
    }

     public Cell getCell(int row, int col) {
        return cells[row][col];
    }
    // placer la case de Monster(la case entre) dans une position aléatoire
    public void setEntrance() {
        int row = (int)(Math.random() * getRow());
        int col = (int)(Math.random() * getCol());
        cells[row][col].setInfo(CellInfo.MONSTER);
    }

    // placer la case de Exit dans une position aléatoire
    public void setExit() {
        int row = (int)(Math.random() * getRow());
        int col = (int)(Math.random() * getCol());
        cells[row][col].setInfo(CellInfo.EXIT);
    }




    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public static void main(String[] args) {
        Mazes mazes = new Mazes(5, 5);
        mazes.generateMaze();
        mazes.showMaze();
    }

}
