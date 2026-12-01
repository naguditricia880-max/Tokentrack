# TokenTrack: Queue and Token Management System

TokenTrack is a beginner-friendly Java console application for assigning and managing service queue tokens. It demonstrates encapsulation, abstraction, inheritance, polymorphism, FIFO queue behavior, validation, and data integrity.

## Requirements

- Java 17 or later
- Windows, Linux, or macOS terminal

## Folder structure

```text
src/
  Main.java
  HelpDeskQueue.java
  QueueToken.java
  GeneralToken.java
  TechnicalToken.java
  AcademicToken.java
  TokenStatus.java
  TokenTrackTest.java
docs/
  UML.md
  PROJECT_DOCUMENTATION.md
  PRESENTATION_GUIDE.md
  REQUIREMENTS_TRACEABILITY.md
```

## Compile and run

From the project folder:

```powershell
javac -d out src\*.java
java -cp out Main
```

On Windows Command Prompt, the commands are the same.

On Linux/macOS, use `/` in paths:

```bash
javac -d out src/*.java
java -cp out Main
```

## Compile and run tests

```powershell
javac -d out src\*.java
java -cp out TokenTrackTest
```

The test class prints PASS or FAIL for each check. Its expected result is `39 PASS, 0 FAIL`.

## Console menu

1. Register a person and assign token
2. Display waiting queue
3. Check token position
4. Call next token
5. Mark current token as served
6. Skip current token
7. Search token
8. Display queue statistics
9. Exit

## Sample live demonstration

1. Choose option 1.
2. Enter `Alice`, `Course advice`, and `Academic`.
3. Register `Bob` with `Laptop repair` and `Technical`.
4. Choose option 2 to see FIFO order.
5. Choose option 4 to call Alice.
6. Choose option 5 to mark Alice served.
7. Choose option 7 and enter `1` to search Alice.
