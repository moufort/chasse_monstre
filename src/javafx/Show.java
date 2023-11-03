package javafx;

import javafx.scene.Scene;
import javafx.stage.Stage;

public class Show{

    private static Stage stage = new Stage();

    /** Permet d'afficher une scene et un titre à l'écran dans une fenêtre
     * @param scene la scene à afficher
     * @param title le titre de la scène à afficher
     */
    public static void showStage(Scene scene, String title){
        // stage.setFullScreen(true);
        stage.setTitle(title);
        stage.setScene(scene);
        stage.show();
    }
}