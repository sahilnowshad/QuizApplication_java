package quiz.quizproject2;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class QuizApplication extends Application {

    @Override
    public void start(Stage stage) {

        LoginPage loginPage =
                new LoginPage(stage);

        Scene scene =
                loginPage.getScene();

        stage.setTitle(
                "JavaFX Quiz Application"
        );

        stage.setScene(scene);

        stage.show();
    }

    public static void main(
            String[] args) {

        launch(args);
    }
}