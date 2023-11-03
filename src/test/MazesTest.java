package test;

import static org.junit.Assert.assertTrue;
import org.junit.Test;
import org.junit.Assert.*;
import map.CellInfo;
import map.*;

public class MazesTest {    
    // test si il y a une entrée et une sortie
    @Test
    public void test_entry_exit(){
        int entry = 0;
        int exit = 0;
        for(int i = 0; i < 100; i++){
            Mazes mazes = new Mazes(5, 5);
            for(int j = 0; j < 2*mazes.getWidth()+1; j++){
                for(int k = 0; k < 2*mazes.getHeight()+1; k++){
                    if(mazes.getCell(j, k).getState() == CellInfo.MONSTER){
                        entry++;
                    }
                    if(mazes.getCell(j, k).getState() == CellInfo.EXIT){
                        exit++;
                    }
                }
            }
        }
        assertTrue(entry == 100);
        assertTrue(exit == 100);
    }
    // test si les sortie sont bien au bord du labyrinthe
    @Test
    public void test_exit_border(){
        for(int i = 0; i < 100; i++){
            Mazes mazes = new Mazes(5, 5);
            for(int j = 0; j < 2*mazes.getWidth()+1; j++){
                for(int k = 0; k < 2*mazes.getHeight()+1; k++){
                    if(mazes.getCell(j, k).getState() == CellInfo.EXIT){
                        assertTrue(j == 0 || j == 2*mazes.getWidth() || k == 0 || k == 2*mazes.getHeight());
                    }
                }
            }
        }
    }
    // test si l'entée est bien au bord du labyrinthe + 1
    @Test
    public void test_entry_border(){
        for(int i = 0; i < 100; i++){
            Mazes mazes = new Mazes(5, 5);
            for(int j = 0; j < 2*mazes.getWidth()+1; j++){
                for(int k = 0; k < 2*mazes.getHeight()+1; k++){
                    if(mazes.getCell(j, k).getState() == CellInfo.MONSTER){
                        assertTrue(j == 1 || j == 2*mazes.getWidth()-1 || k == 1 || k == 2*mazes.getHeight()-1);
                    }
                }
            }
        }
    }
}
