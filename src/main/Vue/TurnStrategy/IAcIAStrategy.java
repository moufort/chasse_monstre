package main.Vue.TurnStrategy;

import main.Modele.Main;

public class IAcIAStrategy implements TurnStrategy {

    private Main game;

    public IAcIAStrategy(Main game) {
        this.game = game;
    }

    @Override
    public void jouerTour() {
        game.getShow().afficherLabyrinthe();
    }
    
}
