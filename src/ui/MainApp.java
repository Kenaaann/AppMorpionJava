package ui;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.geometry.VPos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MainApp extends Application{
    @Override
    public void start (Stage stage){
        Scene scene = new Scene(createLayout(), 400, 400);
        stage.setTitle("Morpion");
        stage.setScene(scene);
        stage.show();
    }

    public VBox createLayout(){
        Label title = new Label("Morpion");
        title.setStyle("-fx-font-size: 34px;");
        Label nameCreator = new Label("By Kenan");
        nameCreator.setStyle("-fx-font-size: 23px; -fx-text-fill: lightblue;");

        GridPane grille = new GridPane();

        VBox root = new VBox(20, title, nameCreator, grille);
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: linear-gradient(to bottom, #f4f4f2 0%, #e6e6e2 70%, #8a8a84 100%);");
        return root;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
