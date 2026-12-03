package ui;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.Cursor;
import model.Game;
import model.Plateau;
import player.PlayerAI;
import player.PlayerHuman;
import ui.utilitaires.ChangePage;

public class PlayingGrid extends Application{
    private PlayerHuman playerH = null;
    private PlayerAI playerAI = null;
    private Plateau plateau = new Plateau();
    private int cptHuman = 0;
    private int cptAI = 0;

    @Override
    public void start (Stage stage){
        Scene scene = new Scene(createLayout(this.playerH, this.playerAI, this.plateau, stage), 400, 500);
    }

    public VBox createLayout(PlayerHuman playerHuman, PlayerAI playerAI, Plateau plateau, Stage stage){
        stage.setTitle("Morpion");
        this.playerH = playerHuman;
        this.playerAI = playerAI;
        this.plateau = plateau;

        Label title = new Label("Morpion");
        title.setStyle("-fx-font-size: 34px;");
        Label nameCreator = new Label("By Kenan");
        nameCreator.setStyle("-fx-font-size: 23px; -fx-text-fill: lightblue;");

        VBox v = new VBox(3, title, nameCreator);
        v.setAlignment(Pos.CENTER);

        Label playerH2 = new Label(this.playerH.getName());
        playerH2.setStyle("-fx-font-size: 25px;");
        playerH2.setMinWidth(150);
        playerH2.setAlignment(Pos.CENTER_LEFT);
        playerH2.setPadding(new Insets(0, 0, 0, 50));

        Label playerAI2 = new Label(this.playerAI.getName());
        playerAI2.setStyle("-fx-font-size: 25px;");
        playerAI2.setMinWidth(150);
        playerAI2.setAlignment(Pos.CENTER_RIGHT);
        playerAI2.setPadding(new Insets(0, 50, 0, 0));

        Label score = new Label(cptHuman + " : " + cptAI);
        score.setStyle("-fx-font-size: 25px;");
        score.setMinWidth(60);
        score.setAlignment(Pos.CENTER);

        Label messageGagnant = new Label();
        messageGagnant.setStyle("-fx-font-size: 20px;");
        
        Button rejouer = new Button();
        rejouer.setStyle("-fx-background-color: transparent;");
        rejouer.setDisable(true);

        HBox h = new HBox(20, playerH2, score, playerAI2);
        h.setAlignment(Pos.CENTER);

        GridPane grille = new GridPane();

        Game game = new Game(playerHuman, playerAI, plateau);

        Button[][] cases = new Button[3][3];
        for(int i = 0; i < 3; i++){
            for(int j = 0; j < 3; j++){
                cases[i][j] = new Button();
                cases[i][j].setPrefSize(120, 120);
                cases[i][j].setStyle(getStyleCase(i, j));
                cases[i][j].setCursor(Cursor.HAND);
                GridPane.setRowIndex(cases[i][j], i);
                GridPane.setColumnIndex(cases[i][j], j);
                grille.getChildren().add(cases[i][j]);

                final int fi = i;
                final int fj = j;

                cases[i][j].setOnAction(e -> {
                    if(game.getCurrentPlayer() != playerHuman) return;
                    
                    game.getPlateau().addSigne(fi, fj, playerHuman.getSigne());
                    cases[fi][fj].setText(String.valueOf(playerHuman.getSigne()));
                    cases[fi][fj].setDisable(true);

                    if(game.verifierVictoire()){
                        messageGagnant.setText(playerHuman.getName() + " a gagné !");
                        rejouer.setStyle("-fx-font-size: 22px; -fx-background-color: lightblue;");
                        rejouer.setText("Rejouer");
                        rejouer.setDisable(false);
                        rejouer.setCursor(Cursor.HAND);
                        cptHuman++;
                        score.setText(cptHuman + " : " + cptAI);
                        surlignerVictoire(game.getPlateau().trouverAlignementGagnant(playerHuman.getSigne()), cases);
                        desactiverButtons(cases);
                        return;
                    }
                    else if(game.verifierEgalite()) {
                        messageGagnant.setText("Égalité !");
                        rejouer.setStyle("-fx-font-size: 22px; -fx-background-color: lightblue;");
                        rejouer.setText("Rejouer");
                        rejouer.setDisable(false);
                        rejouer.setCursor(Cursor.HAND);
                        desactiverButtons(cases);
                        return;
                    }
                    game.changerJoueur();
                    jouerIA(game, cases, messageGagnant, score, rejouer);
                });
            }
        }

        if(game.getCurrentPlayer() == playerAI){
            jouerIA(game, cases, messageGagnant, score, rejouer);
        }

        rejouer.setOnAction(e -> {
            messageGagnant.setText("");
            rejouer.setText("");
            rejouer.setDisable(true);
            rejouer.setStyle("-fx-background-color: transparent;");
            reset(game, cases, messageGagnant);
            score.setText(cptHuman + " : " + cptAI);
            if(game.getCurrentPlayer() == playerAI){
                jouerIA(game, cases, messageGagnant, score, rejouer);
            }
        });

        grille.setAlignment(Pos.CENTER);

        Button accueil = new Button("Retour à l'accueil");
        accueil.setStyle("-fx-background-color: transparent; -fx-underline: true; -fx-min-width: 300px");
        accueil.setCursor(Cursor.HAND);
        accueil.setOnAction(e -> {
            Accueil accueil1 = new Accueil();
            ChangePage.changePageWithFade(stage, accueil1.createAccueil(stage));
        });

        VBox root = new VBox(20, v, h, messageGagnant, rejouer, grille, accueil);
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: linear-gradient(to bottom, #f4f4f2 0%, #e6e6e2 70%, #8a8a84 100%);");
        return root;
    }

    private void jouerIA(Game game, Button[][] cases, Label messageGagnant, Label score, Button rejouer){
        int[] coup = this.playerAI.joeurUnTour(game.getPlateau());
        game.getPlateau().addSigne(coup[0], coup[1], this.playerAI.getSigne());
        cases[coup[0]][coup[1]].setText(String.valueOf(this.playerAI.getSigne()));
        cases[coup[0]][coup[1]].setDisable(true);

        if(game.verifierVictoire()){
            messageGagnant.setText(this.playerAI.getName() + " a gagné !");
            rejouer.setStyle("-fx-font-size: 22px; -fx-background-color: lightblue;");
            rejouer.setText("Rejouer");
            rejouer.setDisable(false);
            rejouer.setCursor(Cursor.HAND);
            cptAI++;
            score.setText(this.cptHuman + " : " + this.cptAI);
            surlignerVictoire(game.getPlateau().trouverAlignementGagnant(this.playerAI.getSigne()), cases);
            desactiverButtons(cases);
            return;
        }
        if(game.verifierEgalite()) {
            messageGagnant.setText("Égalité !");
            rejouer.setStyle("-fx-font-size: 22px; -fx-background-color: lightblue;");
            rejouer.setText("Rejouer");
            rejouer.setDisable(false);
            rejouer.setCursor(Cursor.HAND);
            desactiverButtons(cases);
            return;
        }
        game.changerJoueur();
    }

    private String getStyleCase(int i, int j){
        if(i == 0 && j == 0) return "-fx-font-size: 34px; -fx-background-color: transparent; -fx-border-color: black; -fx-border-width: 0 1 1 0;";
        else if(i == 0 && j == 1) return "-fx-font-size: 34px; -fx-background-color: transparent; -fx-border-color: black; -fx-border-width: 0 1 1 1;";
        else if(i == 0 && j == 2) return "-fx-font-size: 34px; -fx-background-color: transparent; -fx-border-color: black; -fx-border-width: 0 0 1 1;";
        else if(i == 1 && j == 0) return "-fx-font-size: 34px; -fx-background-color: transparent; -fx-border-color: black; -fx-border-width: 1 1 1 0;";
        else if(i == 1 && j == 1) return "-fx-font-size: 34px; -fx-background-color: transparent; -fx-border-color: black;";
        else if(i == 1 && j == 2) return "-fx-font-size: 34px; -fx-background-color: transparent; -fx-border-color: black; -fx-border-width: 1 0 1 1;";
        else if(i == 2 && j == 0) return "-fx-font-size: 34px; -fx-background-color: transparent; -fx-border-color: black; -fx-border-width: 1 1 0 0;";
        else if(i == 2 && j == 1) return "-fx-font-size: 34px; -fx-background-color: transparent; -fx-border-color: black; -fx-border-width: 1 1 0 1;";
        else return "-fx-font-size: 34px; -fx-background-color: transparent; -fx-border-color: black; -fx-border-width: 1 0 0 1;";
    }

    private void reset(Game game, Button[][] cases, Label messageGagnant){
        for(int i = 0; i < cases.length; i++){
            for(int j = 0; j < cases[i].length; j++){
                cases[i][j].setText("");
                cases[i][j].setDisable(false);
                cases[i][j].setStyle(getStyleCase(i, j));
            }
        }
        game.reset();
        this.plateau = game.getPlateau();
    }

    private void desactiverButtons(Button[][] cases){
        for(int i = 0; i < 3; i++){
            for(int j = 0; j < 3; j++){
                cases[i][j].setDisable(true);
            }
        }
    }

    private void surlignerVictoire(int[][] alignement, Button[][] cases){
        for(int[] a : alignement) cases[a[0]][a[1]].setStyle(getStyleCase(a[0], a[1]) + "-fx-background-color: lightgreen; -fx-font-size: 34px;");
    }

    public static void main(String[] args) {
        launch(args);
    }
}
