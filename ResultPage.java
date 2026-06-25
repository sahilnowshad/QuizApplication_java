package quiz.quizproject2;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class ResultPage {

    private Stage stage;

    private String userName;

    private int score;

    private int total;

    public ResultPage(
            Stage stage,
            String userName,
            int score,
            int total) {

        this.stage = stage;
        this.userName = userName;
        this.score = score;
        this.total = total;
    }

    public Scene getScene() {

        double percentage =
                score * 100.0 / total;

        String grade;

        if (percentage >= 90)
            grade = "A+";
        else if (percentage >= 80)
            grade = "A";
        else if (percentage >= 70)
            grade = "B";
        else if (percentage >= 60)
            grade = "C";
        else
            grade = "Fail";

        Label result =
                new Label(
                        "Name : "
                                + userName
                                + "\n\nScore : "
                                + score + "/"
                                + total
                                + "\n\nPercentage : "
                                + String.format("%.2f",
                                percentage)
                                + "%"
                                + "\n\nGrade : "
                                + grade
                );

        Button restart =
                new Button("Restart");

        Button exit =
                new Button("Exit");

        restart.setOnAction(e -> {

            LoginPage page =
                    new LoginPage(stage);

            stage.setScene(
                    page.getScene()
            );
        });

        exit.setOnAction(e -> {

            stage.close();
        });

        VBox root = new VBox(20);

        root.setPadding(
                new Insets(20)
        );

        root.getChildren().addAll(
                result,
                restart,
                exit
        );

        return new Scene(
                root,
                500,
                350
        );
    }
}
