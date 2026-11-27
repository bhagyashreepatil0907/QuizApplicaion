import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;


class Question {
    private final String questionText;
    private final String[] options;
    private final int correctOptionIndex;

    public Question(String questionText, String[] options, int correctOptionIndex) {
        this.questionText = questionText;
        this.options = options;
        this.correctOptionIndex = correctOptionIndex;
    }

    public String getQuestionText() {
        return questionText;
    }

    public String[] getOptions() {
        return options;
    }

    public int getCorrectOptionIndex() {
        return correctOptionIndex;
    }
}

public class QuizApplication extends JFrame implements ActionListener {
    private final List<Question> questionList;
    private int currentQuestionIndex = 0;
    private int score = 0;
    private int timeRemaining = 15; 

    private JLabel titleLabel;
    private JLabel timerLabel;
    private JLabel questionLabel;
    private JLabel progressLabel;
    private JRadioButton[] optionButtons;
    private ButtonGroup optionsGroup;
    private JButton nextButton;
    private Timer countdownTimer;

    public QuizApplication() {
        questionList = initializeQuestions();
        setupFrame();
        setupComponents();
        setupTimer();
        loadQuestion();
    }

    private List<Question> initializeQuestions() {
        List<Question> list = new ArrayList<>();
        list.add(new Question(
            "1. Which principle of OOP allows a subclass to provide a specific implementation of a superclass method?",
            new String[]{"Encapsulation", "Method Overriding", "Abstraction", "Method Overloading"},
            1
        ));
        list.add(new Question(
            "2. Which Java collection guarantees unique elements and maintains no specific order?",
            new String[]{"ArrayList", "LinkedList", "HashSet", "TreeMap"},
            2
        ));
        list.add(new Question(
            "3. What happens if an exception is not caught in a Java program?",
            new String[]{"The program ignores it", "Default exception handler terminates the thread", "It returns null", "Compiler fixes it automatically"},
            1
        ));
        list.add(new Question(
            "4. Which keyword prevents a class from being inherited in Java?",
            new String[]{"static", "private", "abstract", "final"},
            3
        ));
        list.add(new Question(
            "5. Which interface must a class implement to sort objects using custom comparison logic?",
            new String[]{"Serializable", "Cloneable", "Comparator", "Runnable"},
            2
        ));
        return list;
    }

    private void setupFrame() {
        setTitle("Java Swing Quiz Application");
        setSize(640, 420);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); 
        setResizable(false);
        setLayout(new BorderLayout());
    }

    private void setupComponents() {
      
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(33, 47, 61));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(14, 24, 14, 24));

        titleLabel = new JLabel("Java OOP & Core Quiz");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titleLabel.setForeground(Color.WHITE);

        timerLabel = new JLabel("Time Left: 15s");
        timerLabel.setFont(new Font("Segoe UI", Font.BOLD, 15));
        timerLabel.setForeground(new Color(241, 196, 15));

        headerPanel.add(titleLabel, BorderLayout.WEST);
        headerPanel.add(timerLabel, BorderLayout.EAST);
        add(headerPanel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setBackground(new Color(248, 249, 250));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(25, 30, 15, 30));

        questionLabel = new JLabel();
        questionLabel.setFont(new Font("Segoe UI", Font.BOLD, 15));
        questionLabel.setForeground(new Color(44, 62, 80));
        centerPanel.add(questionLabel);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 18)));

        optionButtons = new JRadioButton[4];
        optionsGroup = new ButtonGroup();

        for (int i = 0; i < 4; i++) {
            optionButtons[i] = new JRadioButton();
            optionButtons[i].setFont(new Font("Segoe UI", Font.PLAIN, 14));
            optionButtons[i].setBackground(new Color(248, 249, 250));
            optionButtons[i].setForeground(new Color(52, 73, 94));
            optionButtons[i].setFocusPainted(false);
            optionButtons[i].setCursor(new Cursor(Cursor.HAND_CURSOR));

            optionsGroup.add(optionButtons[i]);
            centerPanel.add(optionButtons[i]);
            centerPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        }
        add(centerPanel, BorderLayout.CENTER);

   
        JPanel footerPanel = new JPanel(new BorderLayout());
        footerPanel.setBackground(new Color(236, 240, 241));
        footerPanel.setBorder(BorderFactory.createEmptyBorder(12, 30, 12, 30));

        progressLabel = new JLabel();
        progressLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        progressLabel.setForeground(new Color(127, 140, 141));

        nextButton = new JButton("Next");
        nextButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        nextButton.setBackground(new Color(39, 174, 96));
        nextButton.setForeground(Color.WHITE);
        nextButton.setFocusPainted(false);
        nextButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        nextButton.setPreferredSize(new Dimension(110, 36));
        nextButton.addActionListener(this);

        footerPanel.add(progressLabel, BorderLayout.WEST);
        footerPanel.add(nextButton, BorderLayout.EAST);
        add(footerPanel, BorderLayout.SOUTH);
    }

    private void setupTimer() {
        countdownTimer = new Timer(1000, e -> {
            timeRemaining--;
            timerLabel.setText("Time Left: " + timeRemaining + "s");

            if (timeRemaining <= 5) {
                timerLabel.setForeground(new Color(231, 76, 60)); // Turn red in last 5s
            } else {
                timerLabel.setForeground(new Color(241, 196, 15));
            }

            if (timeRemaining <= 0) {
                countdownTimer.stop();
                evaluateAndAdvance(true); // Auto-advance on timeout
            }
        });
    }

    private void loadQuestion() {
        optionsGroup.clearSelection();
        timeRemaining = 15;
        timerLabel.setText("Time Left: 15s");
        timerLabel.setForeground(new Color(241, 196, 15));

        Question current = questionList.get(currentQuestionIndex);

        questionLabel.setText("<html><body style='width: 520px'>" + current.getQuestionText() + "</body></html>");

        String[] opts = current.getOptions();
        for (int i = 0; i < 4; i++) {
            optionButtons[i].setText(opts[i]);
        }

        progressLabel.setText("Question " + (currentQuestionIndex + 1) + " of " + questionList.size());

        if (currentQuestionIndex == questionList.size() - 1) {
            nextButton.setText("Submit");
            nextButton.setBackground(new Color(41, 128, 185));
        } else {
            nextButton.setText("Next");
            nextButton.setBackground(new Color(39, 174, 96));
        }

        countdownTimer.start();
    }

    private void evaluateAndAdvance(boolean isTimeout) {
        int selectedIndex = -1;
        for (int i = 0; i < 4; i++) {
            if (optionButtons[i].isSelected()) {
                selectedIndex = i;
                break;
            }
        }

        if (!isTimeout && selectedIndex == -1) {
            JOptionPane.showMessageDialog(
                this,
                "Please select an option before moving to the next question.",
                "Option Required",
                JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        countdownTimer.stop();

        if (selectedIndex == questionList.get(currentQuestionIndex).getCorrectOptionIndex()) {
            score++;
        }

        currentQuestionIndex++;
        if (currentQuestionIndex < questionList.size()) {
            loadQuestion();
        } else {
            showFinalResult();
        }
    }

    private void showFinalResult() {
        int total = questionList.size();
        double percentage = ((double) score / total) * 100;

        String summary = String.format(
            "Quiz Completed!\n\nFinal Score: %d / %d (%.1f%%)\n\nWould you like to restart the quiz?",
            score, total, percentage
        );

        int response = JOptionPane.showConfirmDialog(
            this,
            summary,
            "Quiz Results",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.INFORMATION_MESSAGE
        );

        if (response == JOptionPane.YES_OPTION) {
            currentQuestionIndex = 0;
            score = 0;
            loadQuestion();
        } else {
            System.exit(0);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == nextButton) {
            evaluateAndAdvance(false);
        }
    }

    public static void main(String[] args) {
        
        SwingUtilities.invokeLater(() -> {
            QuizApplication app = new QuizApplication();
            app.setVisible(true);
        });
    }
}