package ui;

import java.time.chrono.ThaiBuddhistChronology;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.Cursor;
import model.Plateau;
import player.PlayerAI;
import player.PlayerHuman;

public class PlayingGrid extends Application{
    private PlayerHuman playerH = null;
    private PlayerAI playerAI = null;
    private Plateau plateau = new Plateau();

    @Override
    public void start (Stage stage){
        Scene scene = new Scene(createLayout(this.playerH, this.playerAI, this.plateau), 400, 500);
        stage.setTitle("Morpion");
        stage.setScene(scene);
        stage.show();
    }

    public VBox createLayout(PlayerHuman playerHuman, PlayerAI playerAI, Plateau plateau){
        Label title = new Label("Morpion");
        title.setStyle("-fx-font-size: 34px;");
        Label nameCreator = new Label("By Kenan");
        nameCreator.setStyle("-fx-font-size: 23px; -fx-text-fill: lightblue;");

        GridPane grille = new GridPane();

        Button[][] cases = new Button[3][3];
        for(int i = 0; i < 3; i++){
            for(int j = 0; j < 3; j++){
                cases[i][j] = new Button();
                cases[i][j].setPrefSize(120, 120);
                if(i == 0 && j == 0) cases[i][j].setStyle("-fx-font-size: 34px; -fx-background-color: transparent; -fx-border-color: black; -fx-border-width: 0 1 1 0;");
                else if(i == 0 && j == 1) cases[i][j].setStyle("-fx-font-size: 34px; -fx-background-color: transparent; -fx-border-color: black; -fx-border-width: 0 1 1 1;");
                else if(i == 0 && j == 2) cases[i][j].setStyle("-fx-font-size: 34px; -fx-background-color: transparent; -fx-border-color: black; -fx-border-width: 0 0 1 1;");
                else if(i == 1 && j == 0) cases[i][j].setStyle("-fx-font-size: 34px; -fx-background-color: transparent; -fx-border-color: black; -fx-border-width: 1 1 1 0;");
                else if(i == 1 && j == 1) cases[i][j].setStyle("-fx-font-size: 34px; -fx-background-color: transparent; -fx-border-color: black;");
                else if(i == 1 && j == 2) cases[i][j].setStyle("-fx-font-size: 34px; -fx-background-color: transparent; -fx-border-color: black; -fx-border-width: 1 0 1 1;");
                else if(i == 2 && j == 0) cases[i][j].setStyle("-fx-font-size: 34px; -fx-background-color: transparent; -fx-border-color: black; -fx-border-width: 1 1 0 0;");
                else if(i == 2 && j == 1) cases[i][j].setStyle("-fx-font-size: 34px; -fx-background-color: transparent; -fx-border-color: black; -fx-border-width: 1 1 0 1;");
                else if(i == 2 && j == 2) cases[i][j].setStyle("-fx-font-size: 34px; -fx-background-color: transparent; -fx-border-color: black; -fx-border-width: 1 0 0 1;");
                cases[i][j].setCursor(Cursor.HAND);
                GridPane.setRowIndex(cases[i][j], i);
                GridPane.setColumnIndex(cases[i][j], j);
                grille.getChildren().add(cases[i][j]);
            }
        }

        grille.setAlignment(Pos.CENTER);

        VBox root = new VBox(20, title, nameCreator, grille);
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: linear-gradient(to bottom, #f4f4f2 0%, #e6e6e2 70%, #8a8a84 100%);");
        return root;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
