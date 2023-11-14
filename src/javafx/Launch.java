package javafx;

import javafx.application.Application;
import javafx.stage.Stage;

public class Launch extends Application {

    public static Main game;

    @Override
    public void start(Stage arg0) throws Exception {
        game = new Main();
        game.start();
    }
 
    public static void main(String[] args) {
        Application.launch(args);
    }
    
}
 