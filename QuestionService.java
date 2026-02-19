import java.util.Scanner;

public class QuestionService {
    Question[] questions = new Question[4];
    int score = 0;

    QuestionService() {
        questions[0] = new Question("Which of the following cannot be used as a variable name in C?",
                new String[] { "true", "friend", "export", "volatile" }, "volatile");

        questions[1] = new Question("What is the size of char in a 32-bit C compiler?",
                new String[] { "1 bit", "2 bits", "1 Byte", "2 Bytes" }, "1 Byte");

        questions[2] = new Question("The C-preprocessors are specified with which symbol?",
                new String[] { "#", "$", "' '", "&" }, "#");

        questions[3] = new Question("Which of the following is NOT a linear data structure?",
                new String[] { "Queue", "Stack", "Binary Tree", "Array" }, "Binary Tree");
    }

    public void displayQuiz() {
        int i = 0;
        Scanner scanner = new Scanner(System.in);
        for (Question question : questions) {
            System.out.println(question.getQuestion());

            String[] options = question.getOptions();
            for (String option : options) {
                System.out.println(option);
            }

            System.out.println();

            String answer = scanner.nextLine();

            checkAnswer(i, answer);

            i++;

        }

        scanner.close();
    }

    public void checkAnswer(int i, String userAnswer) {
        String correctAnswer = questions[i].getAnswer();

        if (correctAnswer.equals(userAnswer)) {
            score++;
        }
    }

    public void displayScore() {
        System.out.println("You scored : " + score);
    }
}
