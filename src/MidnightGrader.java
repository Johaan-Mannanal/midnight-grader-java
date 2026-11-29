
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;

public class MidnightGrader {
    public static void main(String[] args) throws java.io.IOException {
        var lines = Files.readAllLines(Path.of("examples/answer-key.csv"));
        var answerKey = new HashMap<Integer, String>();
	for (int i = 1; i < lines.size(); i++) {
            String[] fields = lines.get(i).split(",", -1);
            int questionNumber = Integer.parseInt(fields[0].trim());
            String answer = fields[1].trim();
            answerKey.put(questionNumber, answer);
        }
        var studentLines = Files.readAllLines(Path.of("examples/student-answers.csv"));
        var studentAnswers = new HashMap<Integer, String>();
	for (int i = 1; i < studentLines.size(); i++) {
            String[] fields = studentLines.get(i).split(",", -1);
            int questionNumber = Integer.parseInt(fields[0].trim());
            String answer = fields[1].trim();
            studentAnswers.put(questionNumber, answer);
        }
        System.out.println("Key: " + answerKey.get(2));
        System.out.println("Student: " + studentAnswers.get(2));
    }
}
