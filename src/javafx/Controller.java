package javafx;

import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.ColorPicker;
import javafx.scene.control.TextField;

public class Controller {

    private Show show;
    private Main game;

    public Controller(Show show, Main game) {
        this.show = show;
        this.game = game;
        System.out.println(this);
    }

    public Controller() {
        this.game = Launch.game;
        this.show = game.getShow();
    }

    ////////////////// Afficher ecran /////////////////////////////

    public void afficherJouer() throws IOException{
        show.Charge("fxml/ChoixJoueur.fxml", "Jouer");
    }

    public void afficherParametre() throws IOException{
        show.Charge("fxml/Parametre.fxml", "Paramétre");
    }

    public void afficherMenu() throws IOException{
        show.Charge("fxml/Menu.fxml", "Jouer");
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

    public void playJcJ(){
        game.initializeGame();
    }

}
