package main.Vue;

import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import main.java.fr.univlille.iutinfo.utils.Subject;
import main.map.Cell;
import main.map.Coordinate;
import main.map.Mazes;

public class monsterVue extends PlayerVue{

    public monsterVue(Mazes maze, Show show) {
        super(show);
        VBox vbox = initialiseMaze(maze);
        this.scene = createScene(vbox);
    }

    public void afficheScene(){
        show.showStage(scene, "Monster");
    }

    @Override
    public void update(Subject subj) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'update'");
    }

    @Override
    public void update(Subject subj, Object data) {
        Coordinate coord = (Coordinate) data;
        // Cell cell = (Cell) data;
        VBox vbox = ((VBox) scene.getRoot());
        HBox hbox = ((HBox) vbox.getChildren().get(coord.getRow()));

        Case case2 = (Case) hbox.getChildren().get(0);

        Case case = (Case) hbox.getChildren().get(coord.getCol()); // Probleme DE HBox, recuperer correctement une case sachant que il y a une vBox, avec des HBox, avec des Cellules dans chaques HBox        Node node = new Case(cell, this, show).showCase();
        Coordinate coord = cell.getCoordinate();
        ((HBox) ((VBox) scene.getRoot()).getChildren().get(coord.getRow())).getChildren().set(coord.getCol(), node);


        show.nextTurn();
    }

    //Faire en sorte que la boucle de jeu tourne apres le Update    
}
