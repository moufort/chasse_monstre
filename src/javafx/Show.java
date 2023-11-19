package javafx;

import java.util.function.UnaryOperator;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ColorPicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;
import javafx.scene.control.TextFormatter.Change;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Show{

    private static Stage stage = new Stage();

    /** Permet d'afficher une scene et un titre à l'écran dans une fenêtre
     * @param scene la scene à afficher
     * @param title le titre de la scène à afficher
     */
    public static void showStage(Scene scene, String title){
        System.out.println(title);
        // stage.setFullScreen(true);
        stage.setTitle(title);
        stage.setScene(scene);
        stage.show();
    }

    /** Permet d'afficher la section paramètre du menu (encore vide pour l'instant)
     */
    public static void showParam(){
        VBox v = new VBox();

        HBox tailleCase = new HBox();

        UnaryOperator<Change> filter = change -> {
            String input = change.getText();
            if (input.matches("[0-9]*")) { 
                return change;
            }
            return null;
        };

        Label widthLabel = new Label("Largeur :");

        TextField widthField = new TextField();
        widthField.setTextFormatter(new TextFormatter(filter));

        Label heightLabel = new Label("Hauteur :");

        TextField heightField = new TextField();
        heightField.setTextFormatter(new TextFormatter(filter));

        tailleCase.getChildren().addAll(widthLabel,widthField , heightLabel, heightField);

        v.getChildren().addAll(tailleCase);

        HBox ColorCase;

        for(CaseInfo c : CaseInfo.values()){
            ColorCase = new HBox();
            Label ColorLabel = new Label("Couleur de la case " + c.name() + " : ");
            ColorPicker colorPicker = new ColorPicker();
            ColorCase.getChildren().addAll(ColorLabel, colorPicker);
            v.getChildren().addAll(ColorCase);
        } 

        

        Show.showStage(new Scene(v), "Paramètre");
    }

    /** Permet d'afficher le menu de départ
     */
    public static void showMenu(){
        VBox v = new VBox(3);
        v.setPadding(new Insets (3 , 3 , 3 , 3));
        v.setAlignment(Pos.CENTER);
        Label label = new Label("Menu");
        Button jouer = new Button("Jouer");
        Button param = new Button("Paramètres");

        jouer.setOnMousePressed(e -> {
            showSelectPlayer();
        });
        param.setOnMouseClicked(e -> {
            showParam();
        });

        v.getChildren().addAll(label,jouer,param);

        Show.showStage(new Scene(v), "MonsterHunter");
    }

    /** Permet le changement de joueur aprés que l'un est joué son tour
     * @param player Un String désignant si c'est le Monstre ou le Chasseur qui joue
     */
    public static void nextTurn(String player){
        VBox v = new VBox(3);
        v.setPadding(new Insets (3 , 3 , 3 , 3));
        v.setAlignment(Pos.CENTER);
        Label label = new Label("C'est au tour du " + player + "\n Cliquez sur la fenêtre quand vous êtes prêt");
        v.getChildren().addAll(label);
        Show.showStage(new Scene(v),"changement de joueur");

        v.setOnMouseClicked(e -> {
            if (Launch.game.getMonster().getMonsterWin()){
                stage.close();
            }
            else if (Launch.game.getHunter().getHunterWins()) {
                stage.close();
            }
            else if(player.equals(Main.MONSTER)){
                Launch.game.showMaze(Main.MONSTER,true);
            }else{
                Launch.game.showMaze(Main.HUNTER, true);
            }
            
        });
    }

    public static void showSelectPlayer(){
        VBox v = new VBox(3);
        v.setPadding(new Insets (3 , 3 , 3 , 3));
        v.setAlignment(Pos.CENTER);
        Label label = new Label("Choisissez le type de joueur :");
        Button JcJ = new Button("JcJ");
        Button JcIA = new Button("JcIA");
        Button IAcIA = new Button("IAcIA");

        JcJ.setOnMousePressed(e -> {
            Launch.game.initializeGame();
        });
        JcIA.setOnMouseClicked(e -> {

        });
        IAcIA.setOnMouseClicked(e -> {

        });

        v.getChildren().addAll(label,JcJ,JcIA, IAcIA);

        Show.showStage(new Scene(v), "MonsterHunter");
    }
}