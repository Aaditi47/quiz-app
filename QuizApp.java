import java.util.*;

public class QuizApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] questions = {
            "Java is a?",
            "Which keyword is used for inheritance?",
            "Which is not a data type?",
            "Size of int in Java?",
            "Which loop is used for fixed iterations?"
        };

        String[][] options = {
            {"1. Language", "2. Animal", "3. Car", "4. Food"},
            {"1. this", "2. super", "3. extends", "4. final"},
            {"1. int", "2. float", "3. string", "4. char"},
            {"1. 2 bytes", "2. 4 bytes", "3. 8 bytes", "4. 1 byte"},
            {"1. while", "2. do-while", "3. for", "4. if"}
        };

        int[] answers = {1, 3, 3, 2, 3};
        int score = 0;

        for (int i = 0; i < questions.length; i++) {
            System.out.println("\n" + questions[i]);
            for (String opt : options[i]) {
                System.out.println(opt);
            }

            System.out.print("Enter answer: ");
            int userAns = sc.nextInt();

            if (userAns == answers[i]) {
                score++;
            }
        }

        System.out.println("\nYour Score: " + score + "/" + questions.length);
    }
}
