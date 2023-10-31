package javafx;

import javafx.application.Application;
import javafx.stage.Stage;

public class Launch extends Application {

    @Override
    public void start(Stage arg0) throws Exception {
        Game game = new Game();
        game.start();
    }

    public static void main(String[] args) {
        Application.launch(args);
    }
    
}
