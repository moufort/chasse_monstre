package main.Vue;

import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import main.Modele.Main;
import main.java.fr.univlille.iutinfo.utils.Observer;
import main.java.fr.univlille.iutinfo.utils.Subject;
import main.map.Coordinate;
import main.map.Mazes;

public class PlayerVue implements Observer{

    protected Show show;
    protected Scene scene;
    protected Main game;

    public PlayerVue(Show show, Main game) {
        this.show = show;
        this.game = game;
    }

    /** Permet d'afficher une scene et un titre à l'écran dans une fenêtre
     * @param scene la scene à afficher
     * @param title le titre de la scène à afficher
     */
    public void afficheScene(Scene scene, String title){
        // if(game.isHunterBot() && game.isHunterBot()){
        //     scene.setOnKeyPressed(e -> {
        //         game.tourJeu();
        //     });
        // }
        show.showStage(scene, title);
    }

    /** Permet d'afficher la vue du Joueur qui joue, lavue du Monstre pour le Monstre, la vue du Chasseur pour le Chasseur
     * @return Une VBox avec une grille de case correspondant à la vue du joueur
     */
    public VBox initialiseMaze(Mazes maze){
        VBox v = new VBox();
        HBox h;
        for(int i = 0; i < maze.getHeight(); i++){
            h = new HBox();
            for(int j = 0 ;j <  maze.getWidth() ; j++){
                h.getChildren().add(new Case(maze.getCell(j,i), show).showCase());
                h.setSpacing(0.5);
            }
            v.getChildren().add(h);
            v.setSpacing(0.5);
        }
        return v;
    }

    public Scene createScene(VBox vbox) {
        VBox v = new VBox();
        HBox h = new HBox();

        v.setSpacing(20);
        v.setAlignment(Pos.CENTER);
        h.setAlignment(Pos.CENTER);

        Label l = new Label("Tour de jeu :" + game.getNbTurn());

        VBox jeu = vbox;

        ScrollPane scrollPane = new ScrollPane(jeu);
        double taille = (game.getHeightMaze()+1.75)*25 -2.5 ;
        if(taille < 700){
            scrollPane.setPrefSize(taille, taille);
        }else{
            scrollPane.setPrefSize(700, 700);
        }
        
        h.getChildren().add(scrollPane);
        v.getChildren().addAll(l,h);

        return new Scene(v);
    }

    public void setGraphicMazeCell(Coordinate coord, Node node){
        int x = coord.getCol();
        int y = coord.getRow();
        ((HBox) getGraphicMaze().getChildren().get(y)).getChildren().set(x, node);
    }

    // public Case getGraphicMazeCell(Coordinate coord){
    //     int x = coord.getCol();
    //     int y = coord.getRow();
    //     Node cases = ((Node) ((HBox) getGraphicMaze().getChildren().get(y)).getChildren().get(x));
    //     return (Case) cases;
    // }

    public VBox getGraphicMaze(){
        return (VBox) getScrollPane().contentProperty().getValue();
    }

    public ScrollPane getScrollPane(){
        // ScrollPane scroll = (ScrollPane) ((HBox) getSceneChildren().getChildren().get(0)).getChildren().get(0);
        // System.out.println("Scroll :" scr);
        return (ScrollPane) ((HBox) getSceneChildren().getChildren().get(1)).getChildren().get(0); 
    }

    public VBox getSceneChildren(){
        return ((VBox) scene.getRoot());
    }

    public void setLabel(){
        Label l = new Label("Tour de jeu :" + game.getNbTurn());
        getSceneChildren().getChildren().set(0, l);
    }

    @Override
    public void update(Subject subj) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'update'");
    }

    @Override
    public void update(Subject subj, Object data) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'update'");
    }
}