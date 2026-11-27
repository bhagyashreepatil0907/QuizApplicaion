# Java Swing Quiz Application

A desktop Graphical User Interface (GUI) Quiz Application built with **Java Swing**, featuring Object-Oriented Programming (OOP) principles, a per-question countdown timer, and instant score evaluation.

---

## Features

* **Clean & Responsive GUI:** Built with `javax.swing` components (`JFrame`, `JPanel`, `JRadioButton`, `ButtonGroup`) styled for readability.
* **Object-Oriented Design:** Encapsulates quiz data inside a dedicated `Question` model class for clean separation of concerns.
* **15-Second Countdown Timer:** Each question includes a live timer powered by `javax.swing.Timer` that turns red in the final 5 seconds and automatically advances when time expires.
* **Input Validation:** Prevents accidental skipping by prompting the user if no option is selected before clicking **Next** or **Submit**.
* **Score Summary & Replay:** Displays the final score and percentage upon completion, with an option to immediately restart the quiz.

---

## Prerequisites

* **Java Development Kit (JDK):** Version 8 or higher (`JDK 11`, `17`, or `21` recommended).
* **IDE or Terminal:** Any Java IDE (IntelliJ IDEA, Eclipse, VS Code) or a command-line terminal with `javac` and `java` configured in your system `PATH`.

---

## Project Structure

```text
QuizApplication/
├── QuizApplication.java   # Main application source code and Question model
└── README.md              # Project documentation
```

---

## How to Compile and Run

1. **Open your terminal or command prompt** and navigate to the folder containing `QuizApplication.java`.
2. **Compile the Java source file:**
   ```bash
   javac QuizApplication.java
   ```
3. **Run the compiled application:**
   ```bash
   java QuizApplication
   ```

---

## How to Customize Questions

To add, edit, or remove questions, locate the `initializeQuestions()` method in `QuizApplication.java` and update the `list.add(...)` entries:

```java
list.add(new Question(
    "Your question text goes here?",
    new String[]{"Option A", "Option B", "Option C", "Option D"},
    0 // Index of the correct option (0 = Option A, 1 = Option B, etc.)
));
```

To adjust the time allowed per question, update the `timeRemaining` variable in `QuizApplication.java` (default is `15` seconds).

---

## License

This project is open-source and free to use for educational and coursework purposes.