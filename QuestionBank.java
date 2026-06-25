package quiz.quizproject2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class QuestionBank {

    public static List<Question> getQuestions() {

        List<Question> questions = new ArrayList<>();

        questions.add(new Question(
                "Java is?",
                new String[]{
                        "Programming Language",
                        "Database",
                        "OS",
                        "Browser"
                },
                0
        ));

        questions.add(new Question(
                "What is JVM?",
                new String[]{
                        "Java Virtual Machine",
                        "Java Visual Machine",
                        "Java Variable Method",
                        "None"
                },
                0
        ));

        questions.add(new Question(
                "Capital of India?",
                new String[]{
                        "Delhi",
                        "Mumbai",
                        "Chennai",
                        "Kolkata"
                },
                0
        ));

        questions.add(new Question(
                "Which company created Java?",
                new String[]{
                        "Sun Microsystems",
                        "Microsoft",
                        "Google",
                        "Apple"
                },
                0
        ));

        questions.add(new Question(
                "Which keyword creates an object?",
                new String[]{
                        "new",
                        "create",
                        "object",
                        "class"
                },
                0
        ));

        questions.add(new Question(
                "Java is platform?",
                new String[]{
                        "Independent",
                        "Dependent",
                        "Linux Only",
                        "Windows Only"
                },
                0
        ));

        questions.add(new Question(
                "Which symbol ends a statement?",
                new String[]{
                        ";",
                        ":",
                        ",",
                        "."
                },
                0
        ));

        questions.add(new Question(
                "Which loop checks condition first?",
                new String[]{
                        "while",
                        "do while",
                        "foreach",
                        "none"
                },
                0
        ));

        questions.add(new Question(
                "HTML stands for?",
                new String[]{
                        "Hyper Text Markup Language",
                        "High Text Machine Language",
                        "Hyper Tool Markup Language",
                        "None"
                },
                0
        ));

        questions.add(new Question(
                "CSS is used for?",
                new String[]{
                        "Styling",
                        "Database",
                        "Programming",
                        "Security"
                },
                0
        ));

        Collections.shuffle(questions);

        return questions.subList(0, 5);
    }
}