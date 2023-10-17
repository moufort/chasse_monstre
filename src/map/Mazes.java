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
        cells[0][0].setInfo(CellInfo.EXIT);
    }

    public Cell getCell(int row, int col) {
        return cells[row][col];
    }

    public void showMaze() {
        for(int i = 0; i < row; i++) {
            for(int j = 0; j < col; j++)
                System.out.print(cells[i][j].getState().ordinal() + " ");
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Mazes mazes = new Mazes(5, 5);
        mazes.cells[2][4].setInfo(CellInfo.MONSTER);
        mazes.showMaze();
    }

}
