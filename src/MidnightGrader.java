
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
	int correct = 0;
	for (int question : new java.util.TreeSet<>(answerKey.keySet())) {
	    String expected = answerKey.get(question);
	    String actual = studentAnswers.getOrDefault(question, "");
            String status;
            if (actual.isEmpty()) {
                status = "unanswered";
            } else if (expected.equals(actual)) {
                status = "correct";
                correct++;
            } else {
                status = "incorrect";
            }
            System.out.println("Q" + question + ": " + status);
	}
	int total = answerKey.size();
	System.out.printf("Score: %d/%d (%.0f%%)%n", correct, total, 100.0 * correct / total);
    }
}
