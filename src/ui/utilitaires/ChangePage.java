package ui.utilitaires;

import javafx.animation.FadeTransition;
import javafx.scene.Parent;
import javafx.stage.Stage;
import javafx.util.Duration;

public class ChangePage {
    public static void changePageWithFade(Stage stage, Parent nextPage) {
        Parent currentPage = stage.getScene().getRoot();

        FadeTransition fadeOut = new FadeTransition(Duration.millis(180), currentPage);
        fadeOut.setFromValue(1);
        fadeOut.setToValue(0);
        fadeOut.setOnFinished(event -> {
            nextPage.setOpacity(0);
            stage.getScene().setRoot(nextPage);

            FadeTransition fadeIn = new FadeTransition(Duration.millis(220), nextPage);
            fadeIn.setFromValue(0);
            fadeIn.setToValue(1);
            fadeIn.play();
        });
        fadeOut.play();
    }
}
