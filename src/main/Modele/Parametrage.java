package main.Modele;

import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.ColorPicker;
import javafx.scene.control.TextField;
import main.Launch;
import main.Vue.CaseInfo;
import main.Vue.Show;

public class Parametrage {

    private Show show;
    private Main game;

    public Parametrage(Show show, Main game) {
        this.show = show;
        this.game = game;
    }

    public Parametrage() {
        this.game = Launch.getGame();
        this.show = game.getShow();
    }

    ////////////////// Afficher ecran /////////////////////////////

    public void afficherJouer() throws IOException{
        show.Charge("../../ressource/fxml/ChoixJoueur.fxml", "Jouer");
    }

    public void afficherParametre() throws IOException{
        //show.Charge("../../ressource/fxml/Parametre.fxml", "Paramétre");
        show.Charge("../../ressource/fxml/Parametrev2.fxml", "Paramétre");
    }

    public void afficherMenu() throws IOException{
        show.Charge("../../ressource/fxml/Menu.fxml", "Menu");
    }


    ////////////////// Parametre /////////////////////////////

    @FXML
    private TextField widhtMaze;

    // @FXML
    // private TextField heightMaze;

    @FXML
    private TextField wallProportion;

    @FXML
    private TextField boostProportion;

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
        // if(isInt(Integer.parseInt(widhtMaze.getText()))){
            game.setWidhtMaze(Integer.parseInt(widhtMaze.getText()));
            game.setHeightMaze(Integer.parseInt(widhtMaze.getText()));
        // }

        if(isPercentage(Integer.parseInt(wallProportion.getText()))){
            game.setWallProportion(Double.parseDouble(wallProportion.getText())/100);
        }

        if(isPercentage(Integer.parseInt(boostProportion.getText()))){
            game.setBoostProportion(Double.parseDouble(boostProportion.getText())/100);
        }
        CaseInfo.WALL.setColor(wallColor.getValue());
        CaseInfo.EMPTY.setColor(emptyColor.getValue());
        CaseInfo.MONSTER.setColor(monsterColor.getValue());
        CaseInfo.HUNTER.setColor(hunterColor.getValue());
        CaseInfo.EXIT.setColor(exitColor.getValue());
        try {
            afficherMenu();
        }catch (IOException e){e.printStackTrace();}
    }

    // public boolean isInt(int i){
    //     if()

    // }

    public boolean isPercentage(int i){
        return i <= 100 && i >= 0;
    }


    ////////////////// ChoixJoueur /////////////////////////////

    public void playJcJ(){
        game.initializeGame(false, false);
    }

    public void playJcIA() throws IOException{
        show.Charge("../../ressource/fxml/ChoixCamp.fxml", "Choix Personnage");
    }

    public void playIAcIA(){
        game.initializeGame(true, true);
    }

    /////////////// ChoixCamp ////////////////////////
    
    public void playMonstercIA(){
        game.initializeGame(false, true);
    }

    public void playHuntercIA(){
        game.initializeGame(true, false);
    }

    /////////////// Victoire ////////////////////////

    public void restart(){
        game.initializeGame(game.isMonsterBot(), game.isHunterBot());
    }

}
