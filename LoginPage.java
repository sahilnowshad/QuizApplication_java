package quiz.quizproject2;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class LoginPage {

    private Stage stage;

    public LoginPage(Stage stage) {
        this.stage = stage;
    }

    public Scene getScene() {

        Label title = new Label("Quiz Application");

        TextField nameField = new TextField();
        nameField.setPromptText("Enter Your Name");

        Button startButton = new Button("Start Quiz");

        VBox root = new VBox(15);
        root.setPadding(new Insets(20));

        root.getChildren().addAll(
                title,
                nameField,
                startButton
        );

        startButton.setOnAction(e -> {

            String name = nameField.getText().trim();

            if (name.isEmpty()) {

                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setContentText("Please Enter Name");
                alert.showAndWait();

                return;
            }

            QuizPage quizPage =
                    new QuizPage(stage, name);

            stage.setScene(quizPage.getScene());
        });

        return new Scene(root, 400, 250);
    }
}
