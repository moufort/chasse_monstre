package main;

import javafx.application.Application;
import javafx.stage.Stage;
import main.Modele.Main;

public class Launch extends Application {

    private static Main game;

    @Override
    public void start(Stage arg0) throws Exception {
        game = new Main();
        game.start();
    }
 
    public static void main(String[] args) {
        Application.launch(args);
    }

    public static Main getGame() {
        return game;
    }
    
}
 