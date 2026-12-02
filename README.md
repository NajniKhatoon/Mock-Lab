# 5COSC019W — Mock Lab Exam (formative)

## Candidate  (Task 0 — fill this in first)
Name:
Student ID:
Declaration: I confirm this work is entirely my own, completed alone under
exam conditions, without help from any other person or any AI assistant.

## Getting started
1. Unzip, then in IntelliJ: File → Open → the folder containing pom.xml.
   The project needs JDK 25 (File → Project Structure → SDK). If Maven reports
   "release version 25 not supported", the project is using an older JDK.
2. Run SportsCentreApplication and open http://localhost:8080/swagger-ui.html
3. Search for TODO (Ctrl+Shift+F) to find every task.

## The files you work in
| File                                     | Task  | Status              |
|------------------------------------------|-------|---------------------|
| model/FitnessClass.java                  | 1     | already exists      |
| model/SwimSession.java                   | 2     | NEW — you create it |
| exception/ActivityNotFoundException.java | 3     | already exists      |
| service/ActivityService.java             | 3, 5  | already exists      |
| exception/GlobalExceptionHandler.java    | 3, 5  | already exists      |
| controller/ActivityController.java       | 4     | already exists      |
| exception/InvalidActivityException.java  | 5     | NEW — you create it |

Everything else is PROVIDED — do not edit it (except uncommenting the
sample data after Task 2).

## Submitting
Zip the whole project folder (the one that contains pom.xml and src),
name it  Mock_<student ID>.zip  and upload it to the Mock Lab Exam on
Blackboard. Upload a safety copy after Task 3, and replace it with your
final version before the timer ends.
Do not log out until Blackboard confirms your submission.
