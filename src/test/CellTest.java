package test;

import static org.junit.Assert.assertTrue;
import org.junit.Test;
import main.map.Cell;
import main.map.CellInfo;
import main.map.Coordinate;

public class CellTest {
    // test la methode getState
    @Test
    public void test_getState(){
        Cell cell = new Cell(new Coordinate(0, 0));
        assertTrue(cell.getState() == CellInfo.EMPTY);
    }
    // test si a la création d'une cellule, celle-ci est bien vide
    @Test
    public void test_empty_cell(){
        Cell cell = new Cell(new Coordinate(0, 0));
        assertTrue(cell.getState() == CellInfo.EMPTY);
    }
    // test si la cellule est n'est  plus vide après avoir utiliser la méthode setInfo
    @Test
    public void test_setInfo(){
        Cell cell = new Cell(new Coordinate(0, 0));
        cell.setInfo(CellInfo.WALL);
        assertTrue(cell.getState() != CellInfo.EMPTY);
    }    
}
