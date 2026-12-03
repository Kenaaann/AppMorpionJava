package ui;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.Plateau;
import player.PlayerAI;
import player.PlayerHuman;
import ui.utilitaires.ChangePage;

public class Accueil extends Application{
    private PlayerHuman playerHuman = null;
    private PlayerAI playerAI = null;
    private Plateau plateau = new Plateau();

    public PlayerHuman getPlayerHuman(){
        return this.playerHuman;
    }

    public PlayerAI getPlayerAI(){
        return this.playerAI;
    }

    public Plateau getPlateau(){
        return this.plateau;
    }

    @Override
    public void start (Stage stage){
        Scene scene = new Scene(createAccueil(stage), 400, 600);
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }

    public VBox createAccueil(Stage stage){
        stage.setTitle("Accueil");

        Label title = new Label("Morpion");
        title.setStyle("-fx-font-size: 34px;");
        Label nameCreator = new Label("By Kenan");
        nameCreator.setStyle("-fx-font-size: 23px; -fx-text-fill: lightblue;");

        VBox topCenter = new VBox(title, nameCreator);
        topCenter.setAlignment(Pos.TOP_CENTER);

        TextField username = new TextField();
        username.setPromptText("Entrez votre username");
        username.setMaxWidth(300);

        Button cross = new Button("X");
        cross.setStyle("-fx-background-color: lightgray; -fx-text-fill: black; -fx-min-width: 100px");
        cross.setCursor(Cursor.HAND);

        Button circle = new Button("O");
        circle.setStyle("-fx-background-color: lightgray; -fx-text-fill: black; -fx-min-width: 100px");
        circle.setCursor(Cursor.HAND);

        cross.setOnAction(e -> {
            cross.setStyle("-fx-background-color: lightblue; -fx-text-fill: black; -fx-min-width: 100px");
            circle.setStyle("-fx-background-color: lightgray; -fx-text-fill: black; -fx-min-width: 100px");
            this.playerHuman = new PlayerHuman(username.getText(), 'X');
            this.playerAI = new PlayerAI("KenanAI", 'O', this.playerHuman.getSigne());
        });

        circle.setOnAction(e -> {
            circle.setStyle("-fx-background-color: lightblue; -fx-text-fill: black; -fx-min-width: 100px");
            cross.setStyle("-fx-background-color: lightgray; -fx-text-fill: black; -fx-min-width: 100px");
            this.playerHuman = new PlayerHuman(username.getText(), 'O');
            this.playerAI = new PlayerAI("KenanAI", 'X', this.playerHuman.getSigne());
        });

        HBox buttons = new HBox(20, cross, circle);
        buttons.setAlignment(Pos.CENTER);

        Label erreur = new Label("");
        erreur.setStyle("-fx-text-fill: red;");

        Button validation = new Button("Démarrer");
        validation.setStyle("-fx-background-color: black; -fx-text-fill: white; -fx-min-width: 200px");
        validation.setCursor(Cursor.HAND);
        validation.setOnAction(e -> {
            if(username.getText().isEmpty() || this.playerHuman == null ||this.playerAI == null){
                erreur.setText("Veuillez remplir votre username et cocher votre signe.");
            } else{
                PlayingGrid playingGrid = new PlayingGrid();
                ChangePage.changePageWithFade(stage, playingGrid.createLayout(this.playerHuman, this.playerAI, this.plateau, stage));
            }
        });

        VBox content = new VBox(20, username, buttons, erreur, validation);
        content.setAlignment(Pos.CENTER);

        VBox root = new VBox(20, topCenter, content);
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: linear-gradient(to bottom, #f4f4f2 0%, #e6e6e2 70%, #8a8a84 100%);");
        return root;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
