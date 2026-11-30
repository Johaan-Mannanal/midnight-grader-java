import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;

public class MidnightGrader {
    public static void main(String[] args) throws java.io.IOException {
        if (args.length == 1) {
            System.out.println("Usage: provide an answer-key CSV followed by one or more student CSVs.");
            return;
        }
        var keyPath = Path.of(args.length > 0 ? args[0] : "examples/answer-key.csv");
        if (Files.notExists(keyPath)) {
            System.out.println("Missing answer key: " + keyPath);
            return;
        }
        var lines = Files.readAllLines(keyPath);
        if (lines.isEmpty() || !lines.get(0).equals("question,answer")) {
            System.out.println("Answer key must start with question,answer.");
            return;
        }
        var answerKey = new HashMap<Integer, String>();
        for (int i = 1; i < lines.size(); i++) {
            // Keep the empty field in "3," so a blank answer can be identified after splitting.
            String[] fields = lines.get(i).split(",", -1);
            if (fields.length != 2) {
                System.out.println("Answer key line " + (i + 1) + " must have exactly two fields.");
                return;
            }
            int questionNumber;
            try {
                questionNumber = Integer.parseInt(fields[0].trim());
            } catch (NumberFormatException e) {
                System.out.println("Answer key line " + (i + 1) + " needs a whole number for the question.");
                return;
            }
            String answer = fields[1].trim();
            if (answer.isEmpty()) {
                System.out.println("Answer key line " + (i + 1) + " has a blank answer.");
                return;
            }
            if (answerKey.containsKey(questionNumber)) {
                System.out.println("Duplicate question " + questionNumber + " in answer key.");
                return;
            }
            answerKey.put(questionNumber, answer);
        }
        if (answerKey.isEmpty()) {
            System.out.println("Answer key has no questions.");
            return;
        }
        if (args.length <= 2) {
            var studentPath = Path.of(args.length == 2 ? args[1] : "examples/student-answers.csv");
            gradeStudent(answerKey, studentPath, Path.of("output/results.csv"));
            return;
        }

        for (int i = 1; i < args.length; i++) {
            var reportPath = Path.of("output/results-" + i + ".csv");
            System.out.println(args[i] + " -> " + reportPath);
            gradeStudent(answerKey, Path.of(args[i]), reportPath);
        }
    }

    private static void gradeStudent(HashMap<Integer, String> answerKey,
                                     Path studentPath, Path reportPath) throws java.io.IOException {
        if (Files.notExists(studentPath)) {
            System.out.println("Missing student file: " + studentPath);
            return;
        }
        var studentLines = Files.readAllLines(studentPath);
        if (studentLines.isEmpty() || !studentLines.get(0).equals("question,answer")) {
            System.out.println("Student file must start with question,answer.");
            return;
        }
        var studentAnswers = new HashMap<Integer, String>();
        for (int i = 1; i < studentLines.size(); i++) {
            String[] fields = studentLines.get(i).split(",", -1);
            if (fields.length != 2) {
                System.out.println("Student file line " + (i + 1) + " must have exactly two fields.");
                return;
            }
            int questionNumber;
            try {
                questionNumber = Integer.parseInt(fields[0].trim());
            } catch (NumberFormatException e) {
                System.out.println("Student file line " + (i + 1) + " needs a whole number for the question.");
                return;
            }
            String answer = fields[1].trim();
            if (studentAnswers.containsKey(questionNumber)) {
                System.out.println("Duplicate question " + questionNumber + " in student file.");
                return;
            }
            studentAnswers.put(questionNumber, answer);
        }
        var reportRows = new java.util.ArrayList<String>();
        reportRows.add("question,expected,student,status");
        int correct = 0;
        for (int question : new java.util.TreeSet<>(answerKey.keySet())) {
            String expected = answerKey.get(question);
            String actual = studentAnswers.getOrDefault(question, ""); // A missing row counts as a blank answer.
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
        Files.write(reportPath, reportRows);
    }
}
