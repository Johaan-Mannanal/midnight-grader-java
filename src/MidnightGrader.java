
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;

public class MidnightGrader {
    public static void main(String[] args) throws java.io.IOException {
        var lines = Files.readAllLines(Path.of("examples/answer-key.csv"));
        if (lines.isEmpty() || !lines.get(0).equals("question,answer")) {
            System.out.println("Answer key must start with question,answer.");
            return;
        }        
	var answerKey = new HashMap<Integer, String>();
	for (int i = 1; i < lines.size(); i++) {
            String[] fields = lines.get(i).split(",", -1);
            int questionNumber = Integer.parseInt(fields[0].trim());
            String answer = fields[1].trim();
            answerKey.put(questionNumber, answer);
        }
        if (answerKey.isEmpty()) {
            System.out.println("Answer key has no questions.");
            return;
        }
        var studentLines = Files.readAllLines(Path.of("examples/student-answers.csv"));
        if (studentLines.isEmpty() || !studentLines.get(0).equals("question,answer")) {
            System.out.println("Student file must start with question,answer.");
            return;
        }        
	var studentAnswers = new HashMap<Integer, String>();
	for (int i = 1; i < studentLines.size(); i++) {
            String[] fields = studentLines.get(i).split(",", -1);
            int questionNumber = Integer.parseInt(fields[0].trim());
            String answer = fields[1].trim();
            studentAnswers.put(questionNumber, answer);
        }
	var reportRows = new java.util.ArrayList<String>();
	reportRows.add("question,expected,student,status");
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
	    reportRows.add(question + "," + expected + "," + actual + "," + status);
            System.out.println("Q" + question + ": " + status);
	}
	int total = answerKey.size();
	System.out.printf("Score: %d/%d (%.0f%%)%n", correct, total, 100.0 * correct / total);
	Files.write(Path.of("output/results.csv"), reportRows);
    }
}
