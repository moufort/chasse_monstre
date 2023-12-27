package main.Vue;

import javafx.scene.layout.VBox;
import javafx.scene.Node;
import javafx.scene.layout.HBox;
import main.java.fr.univlille.iutinfo.utils.Subject;
import main.map.Cell;
import main.map.Coordinate;
import main.map.Mazes;

public class hunterVue extends PlayerVue{

    public hunterVue(Mazes maze, Show show) {
        super(show);
        VBox vbox = initialiseMaze(maze);
        this.scene = createScene(vbox);
    }

    public void afficheScene(){
        show.showStage(scene, "Hunter");
    }

    @Override
    public void update(Subject subj) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'update'");
    }

    @Override
    public void update(Subject subj, Object data) {
        Cell cell = (Cell) data;
        Node node = new Case(cell, this, show).showCase();
        Coordinate coord = cell.getCoordinate();
        ((HBox) ((VBox) scene.getRoot()).getChildren().get(coord.getRow())).getChildren().set(coord.getCol(), node);
    }
}
