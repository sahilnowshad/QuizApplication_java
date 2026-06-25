package quiz.quizproject2;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.util.List;

public class QuizPage {

    private Stage stage;
    private String userName;

    private List<Question> questions;

    private int currentQuestion = 0;
    private int score = 0;

    private Label questionLabel;
    private Label timerLabel;
    private Label progressLabel;

    private ProgressBar progressBar;

    private ToggleGroup group;

    private RadioButton[] options =
            new RadioButton[4];

    private Timeline timeline;
    private int timeLeft = 30;

    public QuizPage(Stage stage, String userName) {

        this.stage = stage;
        this.userName = userName;

        questions = QuestionBank.getQuestions();
    }

    public Scene getScene() {

        questionLabel = new Label();

        timerLabel = new Label();

        progressLabel = new Label();

        progressBar = new ProgressBar();

        group = new ToggleGroup();

        VBox root = new VBox(15);
        root.setPadding(new Insets(20));

        root.getChildren().addAll(
                progressLabel,
                progressBar,
                timerLabel,
                questionLabel
        );

        for (int i = 0; i < 4; i++) {

            options[i] = new RadioButton();

            options[i].setToggleGroup(group);

            root.getChildren().add(options[i]);
        }

        Button nextButton =
                new Button("Next");

        root.getChildren().add(nextButton);

        nextButton.setOnAction(e -> {

            checkAnswer();

            currentQuestion++;

            if (currentQuestion < questions.size()) {

                loadQuestion();

            } else {

                finishQuiz();
            }
        });

        loadQuestion();

        return new Scene(root, 600, 450);
    }

    private void loadQuestion() {

        Question q =
                questions.get(currentQuestion);

        questionLabel.setText(
                q.getQuestion()
        );

        String[] opts =
                q.getOptions();

        for (int i = 0; i < 4; i++) {

            options[i].setText(opts[i]);
        }

        group.selectToggle(null);

        progressLabel.setText(
                "Question "
                        + (currentQuestion + 1)
                        + "/"
                        + questions.size()
        );

        progressBar.setProgress(
                (double)(currentQuestion + 1)
                        / questions.size()
        );

        startTimer();
    }

    private void checkAnswer() {

        RadioButton selected =
                (RadioButton)
                        group.getSelectedToggle();

        if (selected == null)
            return;

        int selectedIndex = -1;

        for (int i = 0; i < 4; i++) {

            if (selected == options[i]) {

                selectedIndex = i;
                break;
            }
        }

        if (selectedIndex ==
                questions.get(currentQuestion)
                        .getCorrectAnswer()) {

            score++;
        }
    }

    private void startTimer() {

        if (timeline != null)
            timeline.stop();

        timeLeft = 30;

        timerLabel.setText(
                "Time Left: "
                        + timeLeft
        );

        timeline = new Timeline(

                new KeyFrame(
                        Duration.seconds(1),

                        e -> {

                            timeLeft--;

                            timerLabel.setText(
                                    "Time Left: "
                                            + timeLeft
                            );

                            if (timeLeft <= 0) {

                                timeline.stop();

                                currentQuestion++;

                                if (currentQuestion
                                        < questions.size()) {

                                    loadQuestion();

                                } else {

                                    finishQuiz();
                                }
                            }
                        })
        );

        timeline.setCycleCount(
                Timeline.INDEFINITE
        );

        timeline.play();
    }

    private void finishQuiz() {

        if (timeline != null)
            timeline.stop();

        ResultPage resultPage =
                new ResultPage(
                        stage,
                        userName,
                        score,
                        questions.size()
                );

        stage.setScene(
                resultPage.getScene()
        );
    }
}