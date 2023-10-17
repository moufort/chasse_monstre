package javafx;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class main extends Application{

    public static Stage stage;

    @Override
    public void start(Stage arg0) throws Exception {
        stage = new Stage();
        showMenu();
    }

    public static void main(String[] args) {
        Application.launch(args);
    }

    public void showMenu(){
        
        VBox v = new VBox(3);
        v.setPadding(new Insets (3 , 3 , 3 , 3));
        v.setAlignment(Pos.CENTER);
        Label label = new Label("Menu");
        Button jouer = new Button("Jouer");
        Button param = new Button("Paramétre");

        jouer.setOnMousePressed(e -> {
            showJouer();
        });
        param.setOnMouseClicked(e -> {
            showParam();
        });

        v.getChildren().addAll(label,jouer,param);


        Scene scene = new Scene(v, 0, 0);
        stage.setTitle("MonsterHunter");
        stage.setScene(scene);
        stage.show();
    }

     public void showJouer(){
        HBox h = new HBox(2);
        Button monster = new Button("Jouer le Monstre");
        Button hunter = new Button("Jouer le Chasseur");
        System.out.println("hfuirhoun");
        Scene scene = new Scene(h);
        stage.setTitle("MonsterHunter");
        stage.setScene(scene);
        System.out.println("hfuirhoun");
        stage.show();

        System.out.println("hfuirhoun");
     }

     public void showParam(){}

     public void showMonster(){}

     public void showHunter(){}
    
}