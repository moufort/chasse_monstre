package main.Vue;

import javafx.scene.layout.VBox;
import main.Modele.Main;
import main.java.fr.univlille.iutinfo.utils.Subject;
import main.map.Cell;
import main.map.Coordinate;
import main.map.Mazes;

public class monsterVue extends PlayerVue{

    public monsterVue(Mazes maze, Show show, Main game) {
        super(show, game);
        VBox vbox = initialiseMaze(maze);
        this.scene = createScene(vbox);
    }

    public void afficheScene(){
        setLabel();
        if(game.getShootedCase() != null){
            Cell cellShootedCase = game.getMaze().getCell(game.getShootedCase());
            Case caseShootedCase = new Case(cellShootedCase, show);
            setGraphicMazeCell(game.getShootedCase(), caseShootedCase.showCase());
        }
        show.showStage(scene, "Monster");
    }

    @Override
    public void update(Subject subj) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'update'");
    }

    @Override
    public void update(Subject subj, Object data) {
        //recupere la coordone en donnée
        Coordinate coord = (Coordinate) data;

        // recupere la cellule ou se trouvait le monstre avant déplacement
        Cell cell = game.getMaze().getCell(coord);
        // recupere la cellule ou se trouve le monstre
        Cell cellMonster = game.modifyLabyrinthe(coord);
        
        // Crée une nouvelle case avec les info de la premiere cellule
        Case cases = new Case(cell, show);
         // Crée une nouvelle case avec les info de la seconde cellule
        Case cases2 = new Case(cellMonster, show);

        // Modifie les case dans la vue
        setGraphicMazeCell(coord, cases.showCase());
        setGraphicMazeCell(cellMonster.getCoordinate(), cases2.showCase());

        game.playTurn();
    }
}
