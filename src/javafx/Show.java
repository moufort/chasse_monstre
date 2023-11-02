package javafx;

import javafx.scene.Scene;
import javafx.stage.Stage;

public class Show{

    private static Stage stage = new Stage();

    /*
     * Permet d'afficher une scene et un titre à l'écran
     */
    public static void showStage(Scene scene, String title){
        // stage.setMaximized(true);
        // stage.setFullScreen(true);
        stage.setTitle(title);
        stage.setScene(scene);
        stage.show();
    }
}