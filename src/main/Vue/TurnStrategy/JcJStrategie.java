package main.Vue.TurnStrategy;

import main.Modele.Main;

public class JcJStrategie implements TurnStrategy {

    private Main game;

    public JcJStrategie(Main game) {
        this.game = game;
        System.out.println("J C J");
    }

    @Override
    public void jouerTour() {
        game.getShow().nextTurn();
    }
    
}
