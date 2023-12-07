package javafx;

import java.io.IOException;
import java.net.URL;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ColorPicker;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class Controller {

    private Show show;
    private Main game;

    public Controller(Show show, Main game) {
        this.show = show;
        this.game = game;
    }

    ////////////////// MENU /////////////////////////////

    public void afficherJouer() throws IOException{
        show.Charge("fxml/ChoixJoueur.fxml", "Jouer");
    }

    public void afficherParametre() throws IOException{
        show.Charge("fxml/Parametre.fxml", "Jouer");
    }


    ////////////////// Parametre /////////////////////////////

    @FXML
    private TextField longeurCase;

    @FXML
    private TextField hauteurCase;

    @FXML
    private ColorPicker wallColor;

    @FXML
    private ColorPicker emptyColor;

    @FXML
    private ColorPicker monsterColor;

    @FXML
    private ColorPicker hunterColor;

    @FXML
    private ColorPicker exitColor;

    public void sauvegarderParam(){
        CaseInfo.WALL.setColor(wallColor.getValue());
        CaseInfo.EMPTY.setColor(emptyColor.getValue());
        CaseInfo.MONSTER.setColor(monsterColor.getValue());
        CaseInfo.HUNTER.setColor(hunterColor.getValue());
        CaseInfo.EXIT.setColor(exitColor.getValue());
    }


    ////////////////// ChoixJoueur /////////////////////////////

    public void afficherMenu() throws IOException{
        show.Charge("fxml/Parametre.fxml", "Jouer");
    }

}
