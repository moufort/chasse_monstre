package main.Vue;

import java.io.IOException;
import java.net.URL;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import main.Modele.Main;
import main.java.fr.univlille.iutinfo.utils.*;
import main.map.Boost;
import main.map.Coordinate;
import main.map.Mazes;

/*
 * 
 * CLASSE VUE
 * 
 */
public class Show implements Observer{

    private static Stage stage;
    private Main game;

    public Show(Main game) {
        this.game = game;
        stage = new Stage();
    }

    /** Permet d'afficher une scene et un titre à l'écran dans une fenêtre
     * @param scene la scene à afficher
     * @param title le titre de la scène à afficher
     */
    public void showStage(Scene scene, String title){
        System.out.println(title);
        // stage.setFullScreen(true);
        stage.setTitle(title);
        stage.setScene(scene);
        stage.show();
    }
    
    /** Permet d'afficher une scene fxml
     * @param fichier Un string correspondant au chemin du fichier
     * @param title le titre de la scène à afficher
     */
    public void Charge(String fichier, String title) throws IOException {
        URL fxmlFileUrl = getClass().getResource(fichier);
        if (fxmlFileUrl == null) {
            System.out.println("Impossible de charger le fichier fxml");
            System.exit(-1);
        }
        FXMLLoader loader = new FXMLLoader();
        loader.setLocation(fxmlFileUrl);
        Parent root = loader.load();
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.setTitle(title);
        stage.show();
    }

    /** Permet le changement de joueur aprés que l'un est joué son tour
     * @param player Un String désignant si c'est le Monstre ou le Chasseur qui joue
     */
    public void nextTurn(String player){
        VBox v = new VBox(3);
        v.setPadding(new Insets (3 , 3 , 3 , 3));
        v.setAlignment(Pos.CENTER);
        Label label = new Label("C'est au tour du " + player + "\n Cliquez sur la fenêtre quand vous êtes prêt");
        v.getChildren().addAll(label);
        showStage(new Scene(v),"changement de joueur");

        v.setOnMouseClicked(e -> {
            if(player.equals(Main.MONSTER)){
                makeGraphicMazes(Main.MONSTER);
            }else{
                makeGraphicMazes(Main.HUNTER);
            }
        });
    }

    /** Permet de choisir quel vue afficher, monstre ou hunter
     * @param player Un String désignant si c'est le Monstre ou le Chasseur qui joue
     */
    public void makeGraphicMazes(String player){
        VBox v;
        game.getMaze().MonsterPose();
        if(player.equals(Main.MONSTER)){
            v = makeGraphicMazesPlayer(game.getMaze(), !game.isMonsterBot());
        }else{
            v = makeGraphicMazesPlayer(game.getHunter().getHunterMazes(), !game.isHunterBot());
        }
        showStage(new Scene(v), "jeu");
    }

    /** Permet d'afficher la vue du Joueur qui joue, lavue du Monstre pour le Monstre, la vue du Chasseur pour le Chasseur
     * @return Une VBox avec une grille de case correspondant à la vue du joueur
     */
    public VBox makeGraphicMazesPlayer(Mazes maze, boolean cliquable){
        VBox v = new VBox();
        HBox h;
        for(int i = 0; i < maze.getHeight(); i++){
            h = new HBox();
            for(int j = 0 ;j <  maze.getWidth() ; j++){
                h.getChildren().add(new Case(maze.getCell(j,i), this).showCase(cliquable));
                h.setSpacing(0.5);
            }
            v.getChildren().add(h);
            v.setSpacing(0.5);
        }
        return v;
    }
    
    /** Permet d'afficher une scene pour le gagnant si il y en as un.
     */
    public boolean showWin(){
        String win = game.win();
        if(win.equals(Main.MONSTER)){
            try {
                Charge("../../ressource/fxml/VictoireMonstre.fxml", "Monster Win");
            } catch (IOException e){ e.printStackTrace();}
            return true;
        }else if(win.equals(Main.HUNTER)){
            try {
                Charge("../../ressource/fxml/VictoireChasseur.fxml", "Hunter Win");
            } catch (IOException e){  e.printStackTrace();}
            return true;
        }
        return false;
    }

    /** A voir
     */
    public void boostWall(Coordinate coord){
        if(game.getMaze().getCell(coord).getBoost() == Boost.KILLWALL){
            //enleve un mur du labyrinthe de maniere aleatoire
            Coordinate c = game.getMaze().getRandomWall();
            game.getMaze().removeOneWall(c);
            System.out.println("mur enlevé en " + c.toString());
            game.getMaze().getCell(coord).setBoost(null);
        }
    }
    
    @Override
    public void update(Subject subj) {
        makeGraphicMazes(game.getTurn());
    }

    @Override
    public void update(Subject subj, Object data) {
        Coordinate c = (Coordinate) data;
        
        if(subj.equals(game.getMonster())){
            game.modifyLabyrinthe(c);
            game.incrementNbTurn();
            game.setTurn(Main.HUNTER);
            if(game.isHunterBot()){
                game.tourJeu(game.getTurn());
            }else if(game.isMonsterBot()){
                makeGraphicMazes(game.getTurn());
            }else{
                nextTurn(game.getTurn());
            }
        }else{
            game.setShootedCase(c);
            game.setTurn(Main.MONSTER);
            if(!showWin()){
               if(game.isMonsterBot()){
                    game.tourJeu(game.getTurn());
                }else if(game.isHunterBot()){
                    makeGraphicMazes(game.getTurn());
                }else{
                    nextTurn(game.getTurn());
                } 
            }
            
            
        }
    }
    
    public Main getGame() {
        return game;
    }
}