package test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.Test;
import map.CellInfo;
import map.*;

public class MazesTest {    
    // test si il y a une entrée 
    @Test
    public void test_entry(){
        int entry = 0;
        
        for(int i = 0; i < 100; i++){
            Mazes mazes = new Mazes(5, 5);
            for(int j = 0; j < mazes.getWidth(); j++){
                for(int k = 0; k < mazes.getHeight(); k++){
                    if(mazes.getCell(j, k).getState() == CellInfo.MONSTER){
                        entry++;
                    }
                }
            }
        }
        assertEquals(entry , 100);
    }

    // test si il y a une sortie
    @Test
    public void test_exit(){
        int exit = 0;
        for(int i = 0; i < 100; i++){
            Mazes mazes = new Mazes(5, 5);
            for(int j = 0; j < mazes.getWidth(); j++){
                for(int k = 0; k < mazes.getHeight(); k++){
                    if(mazes.getCell(j, k).getState() == CellInfo.EXIT){
                        exit++;
                    }
                }
            }
        }
        assertEquals(exit , 100);
    }

    // test si les sortie sont bien au bord du labyrinthe
    @Test
    public void test_exit_border(){
        int onBorderer = 0;
        for(int i = 0; i < 100; i++){
            Mazes mazes = new Mazes(10, 10);
            for(int j = 0; j < mazes.getWidth(); j++){
                for(int k = 0; k < mazes.getHeight(); k++){
                    if(mazes.getCell(j, k).getState() == CellInfo.EXIT){
                        if(j == 0 || j == mazes.getWidth()-1 || k == 0 || k == mazes.getHeight()-1)
                            onBorderer ++;
                    }
                }
            }
        }
        assertEquals(100, onBorderer);
    }
    // test si l'entée est bien au bord du labyrinthe + 1
    @Test
    public void test_entry_border(){
        int onBorderer = 0;
        for(int i = 0; i < 100; i++){
            Mazes mazes = new Mazes(5, 5);
            for(int j = 0; j < mazes.getWidth(); j++){
                for(int k = 0; k < mazes.getHeight(); k++){
                    if(mazes.getCell(j, k).getState() == CellInfo.MONSTER){
                        if(j == 1 || j == mazes.getWidth()-2 || k == 1 || k == mazes.getHeight()-2){
                            onBorderer ++;
                        }
                    }
                }
            }
        }
        assertEquals(100, onBorderer);
    }
}
