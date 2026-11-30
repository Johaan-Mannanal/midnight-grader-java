# Midnight Grader

Midnight Grader grades multiple-choice practice quizzes and saves a report for each attempt.

## The Problem

A score of 3/4 tells you that you missed one question. To decide what to study next, you need to know which question it was and whether you picked the wrong answer or skipped it.

## How It Works

The grader reads the answer key once and looks up each student answer by question number, so the rows can arrive in any order. It prints the score in the terminal and saves the expected answer, student answer, and result for each question. You can grade several attempts against the same key in one run.

![How Midnight Grader reads, checks, and scores a quiz](docs/system-diagram.png)

## Tech Stack

- Java 21 and the Java standard library for reading files, matching answers, and writing reports.
- Local CSV files for the answer key, quiz attempts, and grading reports.
- Git and GitHub for version control and sharing the project.

## Run the sample quiz

Install a Java 21 JDK. Midnight Grader uses the Java standard library, so you can run the source file directly. From a terminal, run these commands to download the project and grade the included sample.

```sh
git clone https://github.com/Johaan-Mannanal/midnight-grader-java.git
cd midnight-grader-java
java --version
java src/MidnightGrader.java
```

The sample answer key has `2,A` for question 2 and the student file has `2,C`. Here’s the terminal output for that quiz.

```text
Q1: correct
Q2: incorrect
Q3: correct
Q4: correct
Score: 3/4 (75%)
```

Open `output/results.csv` to see the answers side by side. The row for question 2 reads `2,A,C,incorrect`.

## Grade your own quiz

Use the same header in both input files. Here are the first two questions from the sample key.

```csv
question,answer
1,B
2,A
```

Each question is worth one point. The grader matches answers by question number, so you can put the rows in any order. Leave the answer blank (for example, `3,`) or skip the row entirely to mark a question unanswered.

From the project folder, pass the key first and the student file second. Replace the example paths with your own when you’re ready.

```sh
java src/MidnightGrader.java examples/answer-key.csv examples/student-answers.csv
```

To grade two quizzes against the same key, add the second student file to the command.

```sh
java src/MidnightGrader.java examples/answer-key.csv examples/student-answers.csv examples/student-answers-missing.csv
```

Both samples score 3/4. The first report, `output/results-1.csv`, shows the wrong answer on question 2. The second, `output/results-2.csv`, shows question 3 as unanswered. You can add more student files to the same command. Reports are numbered in the order you list the files.

## Roadmap

- [x] Draw the system diagram and make sample quizzes.
- [x] Read and validate the quiz files.
- [x] Grade each question, print the score, and export the results.
- [x] Grade several student files against one key in a single run.
- [ ] Support questions worth different numbers of points.
- [ ] Keep a history of earlier attempts.

[Homework 9 design PDF](docs/homework-9-design.pdf) · [Design notes](docs/design.md) · [Eisenhower matrix](docs/eisenhower-matrix.md) · [Editable diagram](docs/system-diagram.drawio) · [Test checklist](docs/test-plan.md)

## Demo

[Watch the Midnight Grader walkthrough](https://youtu.be/vezBbjXM7FY) (3 minutes).
