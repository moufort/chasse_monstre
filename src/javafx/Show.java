package javafx;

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
import main.java.fr.univlille.iutinfo.utils.Observer;
import main.java.fr.univlille.iutinfo.utils.Subject;
import map.Coordinate;
import map.Mazes;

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
                Launch.game.showMaze(Main.MONSTER);
            }else{
                Launch.game.showMaze(Main.HUNTER);
            }
            
        });
    }

    // public void showWin(String winner){
    //     VBox v = new VBox(3);
    //     v.setPadding(new Insets (3 , 3 , 3 , 3));
    //     v.setAlignment(Pos.CENTER);
    //     Label label = new Label("Le gagnant est le " + winner);
    //     v.getChildren().addAll(label);
    //     showStage(new Scene(v),"changement de joueur");

    //     v.setOnMouseClicked(e -> {
    //         showMenu();
    //     });
    // }

    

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

    /** Permet de choisir quel vue afficher, monstre ou hunter
     * @param player Un String désignant si c'est le Monstre ou le Chasseur qui joue
     */
    public void makeGraphicMazes(String player){
        VBox v;
        game.getMaze().MonsterPose();
        if(player.equals(Main.MONSTER)){
            v = makeGraphicMazesPlayer(game.getMaze());
        }else{
            v = makeGraphicMazesPlayer(Launch.game.getHunter().getHunterMazes());
        }
        game.getShow().showStage(new Scene(v), "jeu");
    }

    /** Permet d'afficher la vue du Joueur qui joue, lavue du Monstre pour le Monstre, la vue du Chasseur pour le Chasseur
     * @return Une VBox avec une grille de case correspondant à la vue du joueur
     */
    public VBox makeGraphicMazesPlayer(Mazes maze){
        VBox v = new VBox();
        HBox h;
        for(int i = 0; i < maze.getHeight(); i++){
            h = new HBox();
            for(int j = 0 ;j <  maze.getWidth() ; j++){
                h.getChildren().add(new Case(game.getMaze().getCell(j,i), this).showCase());
                h.setSpacing(0.5);
            }
            v.getChildren().add(h);
            v.setSpacing(0.5);
        }
        return v;
    }

    public Main getGame() {
        return game;
    }

    @Override
    public void update(Subject subj) {
    }

    @Override
    public void update(Subject subj, Object data) {
        if(data.toString().equals(Main.MONSTER) || (data.toString().equals(Main.HUNTER))){
            // showWin((String) data);
        }else{
            Coordinate c = (Coordinate) data;
            if(subj.equals(Launch.game.getMonster())){
                game.modifyLabyrinthe(c);
                game.incrementNbTurn();
                game.setTurn(Main.HUNTER);
                game.getShow().nextTurn(game.getTurn());
            }else{
                game.setShootedCase(c);
                game.setTurn(Main.MONSTER);
                game.getShow().nextTurn(game.getTurn());
            }
        }
    }


    // @Override
    // public void update(Subject subj, Object data) {
    //     if(!data.toString().equals(Main.MONSTER) && !(data.toString().equals(Main.HUNTER))){
    //         Coordinate c = (Coordinate) data;
    //         if(subj.equals(Launch.game.getMonster())){
    //             modifyLabyrinthe(c);
    //             nbTurn ++;
    //             turn = Main.HUNTER;
    //             game.getShow().nextTurn(turn);
    //         }else{
    //             setShootedCase(c);
    //             turn = Main.MONSTER;
    //             game.getShow().nextTurn(turn);
    //         }
    //     }
        
    // }
}