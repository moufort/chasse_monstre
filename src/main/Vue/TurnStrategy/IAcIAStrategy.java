package main.Vue.TurnStrategy;

import main.Modele.Main;

public class IAcIAStrategy implements TurnStrategy {

    private Main game;

    public IAcIAStrategy(Main game) {
        this.game = game;
        System.out.println("IA C IA");
    }

    @Override
    public void jouerTour() {
        game.getShow().afficherLabyrinthe();
    }
    
}
