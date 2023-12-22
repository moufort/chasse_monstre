package main.Vue;

import javafx.scene.layout.VBox;
import main.java.fr.univlille.iutinfo.utils.Observer;
import main.java.fr.univlille.iutinfo.utils.Subject;
import main.map.Mazes;

public class hunterVue extends PlayerVue implements Observer{

    public hunterVue(Mazes maze) {
        VBox vbox = initialiseMaze(maze);
        this.scene = createScene(vbox);
    }

    @Override
    public void update(Subject subj) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'update'");
    }

    @Override
    public void update(Subject subj, Object data) {
         ((VBox) scene.getRoot()).getChildren().get()
    }

    
    
}
