package test;

import map.Coordinate;
import map.Mazes;
import player.Hunter;
import player.Monster;

import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class HunterTest {

    private static Mazes mazes;
    private static Monster monster;
    private static Hunter hunter;

    @Test
    public void testHunter() {
        mazes = new Mazes(5, 5);
        monster = new Monster(new Coordinate(2, 3));
        hunter = new Hunter(mazes, monster);
        hunter.initialize(mazes.getHeight(), mazes.getWidth());
        assertTrue(hunter.shoot(new Coordinate(1, 4)));
        assertTrue(hunter.shoot(new Coordinate(10, 3)));
    }

}