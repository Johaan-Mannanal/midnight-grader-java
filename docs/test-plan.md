# Manual test checklist

Run the grader from the project folder using the commands in the [README](../README.md). For invalid inputs, edit a copy of the sample so you can run the original quiz again afterward.

## Scores and reports

- [x] The [sample quiz](../examples/student-answers.csv) scores 3/4 (75%). Question 2 is incorrect because the student answered C and the key says A.
- [x] The [blank-answer sample](../examples/student-answers-missing.csv) has a row containing `3,`. Question 3 is unanswered and the score is 3/4.
- [x] The [missing-row sample](../examples/student-answers-omitted.csv) skips question 3 entirely. It produces the same report as the blank-answer sample, including the row `3,D,,unanswered`.
- [x] The [reordered sample](../examples/student-answers-reordered.csv) starts with question 3. The report still lists questions 1 through 4 in order and matches the original sample report.
- [x] Using the answer key as the student file gives 4/4 (100%). Answering X on all four sample questions gives 0/4 (0%).
- [x] For all six quizzes above, the status on each CSV row agrees with the terminal.
- [x] Running with no arguments gives the same output as passing the sample key and student file explicitly.
- [x] Grading the sample quiz and blank-answer sample together produces two reports. Each matches the CSV from grading that quiz on its own.

## Input errors

- [x] A missing key or student file produces an error naming the missing file.
- [x] A key containing only the header produces `Answer key has no questions.`
- [x] An empty file or an incorrect header produces a message identifying which file needs the `question,answer` header.
- [x] A row with an extra field or a nonnumeric question number produces an error with the file type and line number in either input.
- [x] Repeating a question number in either file produces an error naming the duplicate question and the file type.
- [x] A blank answer in the key produces an error with its line number. The same blank in a student file counts as unanswered.
