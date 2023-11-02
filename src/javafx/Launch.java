package javafx;

import javafx.application.Application;
import javafx.stage.Stage;

public class Launch extends Application {

    public static Game game;

    @Override
    public void start(Stage arg0) throws Exception {
        game = new Game();
        game.start();
    }

    public static void main(String[] args) {
        Application.launch(args);
    }
    
}
