package ui;

import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;
import java.util.List;
import java.util.stream.Collectors;
import javax.swing.*;
import javax.swing.Timer;
import javax.swing.text.*;
import models.Result;

public class TypingParagraphUI extends JFrame {
    Color bgDark = new Color(10, 10, 16);
    Color bgCard = new Color(255, 255, 255, 12);
    Color bgGlass = new Color(255, 255, 255, 8);
    Color accent1 = new Color(139, 69, 255);
    Color accent2 = new Color(0, 186, 255);
    Color accent3 = new Color(255, 107, 107);
    Color textPrimary = new Color(255, 255, 255, 230);
    Color textSecondary = new Color(255, 255, 255, 160);
    Color textDimmed = new Color(180, 180, 180); // light gray
    Color correctColor = new Color(0, 200, 120); // bright green
    Color incorrectColor = new Color(220, 50, 50);//red color later used for interactive 
    JTextPane paragraphDisplay;
    JTextArea typingArea;
    JLabel wpmLabel, accuracyLabel, timerLabel;
    JButton startBtn, submitBtn;
    JPanel difficultyPanel, testPanel;
    String currentParagraph = "";
    String difficulty = "";
    Timer timer;
    long startTime;
    int correctChars = 0;
    int totalChars = 0;
    boolean testStarted = false;
    String username = "Player";

    public TypingParagraphUI(String username) {
        this.username = username;
        // Prompt for username

        setTitle("TypeX - Typing Test");
        setSize(1200, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(bgDark);
        setLayout(new BorderLayout());

        add(createHeader(), BorderLayout.NORTH);

        JPanel mainPanel = new JPanel(new CardLayout());
        mainPanel.setBackground(bgDark);

        difficultyPanel = createDifficultyPanel();
        testPanel = createTestPanel();

        mainPanel.add(difficultyPanel, "difficulty");
        mainPanel.add(testPanel, "test");

        add(mainPanel, BorderLayout.CENTER);
        setVisible(true);
    }

    private JPanel createHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(bgGlass);
        header.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(255, 255, 255, 20)),
                BorderFactory.createEmptyBorder(20, 40, 20, 40)));

        JLabel title = new JLabel("⚡ TypeX - Speed Typing Arena");
        title.setFont(new Font("SF Pro Display", Font.BOLD, 24));
        title.setForeground(accent1);

        JLabel userLabel = new JLabel("👤 " + username);
        userLabel.setFont(new Font("SF Pro Display", Font.PLAIN, 16));
        userLabel.setForeground(textSecondary);

        header.add(title, BorderLayout.WEST);
        header.add(userLabel, BorderLayout.EAST);

        return header;
    }

    private JPanel createDifficultyPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(bgDark);
        panel.setBorder(BorderFactory.createEmptyBorder(100, 50, 50, 50));

        JLabel titleLabel = new JLabel("Choose Your Difficulty");
        titleLabel.setFont(new Font("SF Pro Display", Font.BOLD, 36));
        titleLabel.setForeground(textPrimary);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitleLabel = new JLabel("Select a challenge level to begin");
        subtitleLabel.setFont(new Font("SF Pro Display", Font.PLAIN, 16));
        subtitleLabel.setForeground(textSecondary);
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        panel.add(titleLabel);
        panel.add(Box.createVerticalStrut(10));
        panel.add(subtitleLabel);
        panel.add(Box.createVerticalStrut(60));

        JPanel buttonsPanel = new JPanel(new GridLayout(1, 3, 30, 0));
        buttonsPanel.setBackground(bgDark);
        buttonsPanel.setMaximumSize(new Dimension(900, 200));

        buttonsPanel
                .add(createDifficultyCard("Easy", "≤40 words", "Beginner friendly", new Color(0, 200, 100), "easy"));
        buttonsPanel.add(createDifficultyCard("Medium", "41-80 words", "Balanced challenge", accent2, "medium"));
        buttonsPanel.add(createDifficultyCard("Hard", ">80 words", "Expert level", accent3, "hard"));

        panel.add(buttonsPanel);

        return panel;
    }

    private JPanel createDifficultyCard(String title, String words, String desc, Color color, String level) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(color);
        card.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
        card.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel wordsLabel = new JLabel(words);
        wordsLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        wordsLabel.setForeground(Color.WHITE);
        wordsLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel descLabel = new JLabel(desc);
        descLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        descLabel.setForeground(Color.WHITE);
        descLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(Box.createVerticalStrut(20));
        card.add(titleLabel);
        card.add(Box.createVerticalStrut(10));
        card.add(wordsLabel);
        card.add(Box.createVerticalStrut(5));
        card.add(descLabel);
        card.add(Box.createVerticalStrut(20));

        card.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                selectDifficulty(level);
            }
        });

        return card;
    }

    // Karnik's
    private JPanel createTestPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(bgDark);
        panel.setBorder(BorderFactory.createEmptyBorder(40, 60, 40, 60));

        JPanel statsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 50, 10)) {
            @Override
            protected void paintComponent(Graphics g) {
                g.setColor(getBackground()); // fully clear
                g.fillRect(0, 0, getWidth(), getHeight());
                super.paintComponent(g);
            }
        };
        statsPanel.setOpaque(true);
        statsPanel.setBackground(new Color(20, 20, 30));

        timerLabel = createStatLabel("⏱ Time: 0s");
        wpmLabel = createStatLabel("⚡ WPM: 0");
        accuracyLabel = createStatLabel("🎯 Accuracy: 100%");

        statsPanel.add(timerLabel);
        statsPanel.add(wpmLabel);
        statsPanel.add(accuracyLabel);

        // Paragraph display
        paragraphDisplay = new JTextPane() {
            @Override
            protected void paintComponent(Graphics g) {

                g.setColor(getBackground());
                g.fillRect(0, 0, getWidth(), getHeight());
                super.paintComponent(g);
            }
        };
        paragraphDisplay.setOpaque(true);
        paragraphDisplay.setEditable(false);
        paragraphDisplay.setBackground(Color.BLACK);
        paragraphDisplay.setForeground(textDimmed);
        paragraphDisplay.setFont(new Font("JetBrains Mono", Font.PLAIN, 20));

        JScrollPane paragraphScroll = new JScrollPane(paragraphDisplay);
        paragraphScroll.setBackground(bgDark);
        paragraphScroll.setBorder(null);
        paragraphScroll.setPreferredSize(new Dimension(0, 250));

        typingArea = new JTextArea();
        typingArea.setBackground(bgCard);
        typingArea.setForeground(textPrimary);
        typingArea.setCaretColor(accent1);
        typingArea.setFont(new Font("JetBrains Mono", Font.PLAIN, 20));
        typingArea.setLineWrap(true);
        typingArea.setWrapStyleWord(true);
        typingArea.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(accent1.darker(), 2),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)));
        typingArea.setEnabled(false);

        typingArea.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                if (testStarted) {
                    updateDisplay();
                    updateStats();
                }

            }
        });

        JScrollPane typingScroll = new JScrollPane(typingArea);
        typingScroll.setBackground(bgDark);
        typingScroll.setBorder(null);
        typingScroll.setPreferredSize(new Dimension(0, 200));

        JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 20));
        buttonsPanel.setBackground(bgDark);

        startBtn = createActionButton("▶ Start", accent1);
        startBtn.addActionListener(e -> {
            typingArea.setEnabled(true);
            typingArea.requestFocus();
            startBtn.setEnabled(false);
            submitBtn.setEnabled(true);
            startTest();
        });

        submitBtn = createActionButton("✓ Submit", accent2);
        submitBtn.setEnabled(false);
        submitBtn.addActionListener(e -> submitTest());

        JButton backBtn = createActionButton("← Back", new Color(100, 100, 100));
        backBtn.addActionListener(e -> {
            resetTest();
            Container parent = testPanel.getParent();
            CardLayout layout = (CardLayout) parent.getLayout();
            layout.show(parent, "difficulty");
        });

        buttonsPanel.add(startBtn);
        buttonsPanel.add(submitBtn);
        buttonsPanel.add(backBtn);

        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBackground(bgDark);

        contentPanel.add(statsPanel);
        contentPanel.add(Box.createVerticalStrut(30));
        contentPanel.add(paragraphScroll);
        contentPanel.add(Box.createVerticalStrut(30));
        contentPanel.add(typingScroll);

        panel.add(contentPanel, BorderLayout.CENTER);
        panel.add(buttonsPanel, BorderLayout.SOUTH);

        return panel;
    }

    private JLabel createStatLabel(String text) {
        JLabel label = new JLabel(text) {
            @Override
            protected void paintComponent(Graphics g) {
                g.setColor(getBackground());
                g.fillRect(0, 0, getWidth(), getHeight());
                super.paintComponent(g);
            }
        };
        label.setOpaque(true);
        label.setBackground(new Color(20, 20, 30));
        label.setFont(new Font("SF Pro Display", Font.BOLD, 16));
        label.setForeground(textPrimary);
        return label;
    }

    private JButton createActionButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("SF Pro Display", Font.BOLD, 16));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
        button.setPreferredSize(new Dimension(140, 45));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(color.brighter());
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(color);
            }
        });
        return button;
    }

    private void selectDifficulty(String level) {
        difficulty = level;
        loadParagraph(level);

        Container parent = difficultyPanel.getParent();
        CardLayout layout = (CardLayout) parent.getLayout();
        layout.show(parent, "test");
    }

    private void loadParagraph(String level) {
        List<String> paragraphs = readParagraphsFromFile(level);
        if (!paragraphs.isEmpty()) {
            Random random = new Random();
            currentParagraph = paragraphs.get(random.nextInt(paragraphs.size()));

            typingArea.setText("");

            StyledDocument doc = paragraphDisplay.getStyledDocument();
            try {
                doc.remove(0, doc.getLength());
                doc.insertString(0, currentParagraph, null);
            } catch (Exception ex) {
                ex.printStackTrace();
            }

            Style defaultStyle = doc.addStyle("default", null);
            StyleConstants.setForeground(defaultStyle, textDimmed);
            doc.setCharacterAttributes(0, currentParagraph.length(), defaultStyle, true);
        }
    }

    private List<String> readParagraphsFromFile(String difficulty) {
        List<String> allParagraphs = new ArrayList<>();
        File file = new File("paragraph.txt");

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty())
                    allParagraphs.add(line.trim());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return allParagraphs.stream()
                .filter(p -> {
                    int wordCount = p.split("\\s+").length;
                    switch (difficulty.toLowerCase()) {
                        case "easy":
                            return wordCount <= 40;
                        case "medium":
                            return wordCount > 40 && wordCount <= 80;
                        case "hard":
                            return wordCount > 80;
                        default:
                            return true;
                    }
                })
                .collect(Collectors.toList());
    }

    private void startTest() {
        testStarted = true;
        startTime = System.currentTimeMillis();

        timer = new Timer(100, e -> {
            long elapsed = (System.currentTimeMillis() - startTime) / 1000;
            timerLabel.setText("⏱ Time: " + elapsed + "s");
        });
        timer.start();
    }

    // Karnik's
    private void updateDisplay() {
        paragraphDisplay.repaint();

        if (!testStarted)
            return;

        String typed = typingArea.getText();
        StyledDocument doc = paragraphDisplay.getStyledDocument();

        Style defaultStyle = doc.getStyle("default");
        if (defaultStyle == null) {
            defaultStyle = doc.addStyle("default", null);
            StyleConstants.setForeground(defaultStyle, textDimmed);
        }

        Style correctStyle = doc.getStyle("correct");
        if (correctStyle == null) {
            correctStyle = doc.addStyle("correct", null);
            StyleConstants.setForeground(correctStyle, correctColor);
        }

        Style incorrectStyle = doc.getStyle("incorrect");
        if (incorrectStyle == null) {
            incorrectStyle = doc.addStyle("incorrect", null);
            StyleConstants.setForeground(incorrectStyle, incorrectColor);
            StyleConstants.setUnderline(incorrectStyle, true);
        }

        try {

            doc.setCharacterAttributes(0, currentParagraph.length(), defaultStyle, true);

            for (int i = 0; i < typed.length() && i < currentParagraph.length(); i++) {
                if (typed.charAt(i) == currentParagraph.charAt(i)) {
                    doc.setCharacterAttributes(i, 1, correctStyle, true);
                } else {
                    doc.setCharacterAttributes(i, 1, incorrectStyle, true);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void updateStats() {
        if (!testStarted)
            return;

        String typed = typingArea.getText();
        correctChars = 0;
        totalChars = typed.length();

        for (int i = 0; i < Math.min(typed.length(), currentParagraph.length()); i++) {
            if (typed.charAt(i) == currentParagraph.charAt(i)) {
                correctChars++;
            }
        }

        long elapsedSeconds = (System.currentTimeMillis() - startTime) / 1000;
        if (elapsedSeconds > 0) {
            int wpm = (int) ((correctChars / 5.0) / (elapsedSeconds / 60.0));
            wpmLabel.setText("⚡ WPM: " + wpm);
        }

        // Calculate accuracy
        if (totalChars > 0) {
            int accuracy = (correctChars * 100) / totalChars;
            accuracyLabel.setText("🎯 Accuracy: " + accuracy + "%");
        }
        
    }
    // End

    private void submitTest() {
        if (timer != null) {
            timer.stop();
        }

        // Calculate final stats
        long totalSeconds = (System.currentTimeMillis() - startTime) / 1000;
        int finalWPM = (int) ((correctChars / 5.0) / (totalSeconds / 60.0));
        int finalAccuracy = totalChars > 0 ? (correctChars * 100) / totalChars : 0;

        // Save results
        saveResults(username, difficulty, finalWPM, finalAccuracy);

        // Open ResultUI
        new ResultUI(username, difficulty, finalWPM, finalAccuracy, totalSeconds);
        dispose();
    }

    private void saveResults(String username, String difficulty, int wpm, int accuracy) {
        try (PrintWriter writer = new PrintWriter(new FileWriter("results.txt", true))) {
            String date = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date());
            writer.println(username + "|" + difficulty + "|" + wpm + "|" + accuracy + "|" + date);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void resetTest() {
        testStarted = false;
        if (timer != null) {
            timer.stop();
        }
        typingArea.setText("");
        typingArea.setEnabled(false);
        startBtn.setEnabled(true);
        submitBtn.setEnabled(false);
        timerLabel.setText("⏱ Time: 0s");
        wpmLabel.setText("⚡ WPM: 0");
        accuracyLabel.setText("🎯 Accuracy: 100%");

        StyledDocument doc = paragraphDisplay.getStyledDocument();
        Style defaultStyle = doc.addStyle("default", null);
        StyleConstants.setForeground(defaultStyle, textDimmed);
        doc.setCharacterAttributes(0, currentParagraph.length(), defaultStyle, true);
    }
}