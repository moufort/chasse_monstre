package javafx;

import java.io.IOException;
import java.net.URL;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class Controller {

    private Show show;
    private Main game;

    @FXML
    private Button jouerMenuBouton;
    @FXML
    private Button parametreMenuBouton;

    public Controller(Show show, Main game) {
        this.show = show;
        this.game = game;
    }

    public void afficherJouer() throws IOException{
        show.Charge("fxml/ChoixJoueur.fxml", "Jouer");
    }

    public void afficherParametre() throws IOException{
        show.Charge("fxml/Parametre.fxml", "Jouer");
    }


}
