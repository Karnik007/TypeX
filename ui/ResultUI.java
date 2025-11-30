package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import Home.HomePage;
public class ResultUI extends JFrame {

     Color bgDark = new Color(10, 10, 16);
     Color bgCard = new Color(255, 255, 255, 12);
     Color bgGlass = new Color(255, 255, 255, 8);
     Color accent1 = new Color(139, 69, 255);
     Color accent2 = new Color(0, 186, 255);
     Color accent3 = new Color(255, 107, 107);
     Color successColor = new Color(0, 255, 150);
     Color textPrimary = new Color(255, 255, 255, 230);
     Color textSecondary = new Color(255, 255, 255, 160);
     String username;
     String difficulty;
     int wpm;
     int accuracy;
     long timeTaken;
    
    public ResultUI(String username, String difficulty, int wpm, int accuracy, long timeTaken) {
        this.username = username;
        this.difficulty = difficulty;
        this.wpm = wpm;
        this.accuracy = accuracy;
        this.timeTaken = timeTaken;
        
        setTitle("TypeX - Test Results");
        setSize(900, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(bgDark);
        setLayout(new BorderLayout());
        
        add(createHeader(), BorderLayout.NORTH);
        add(new JScrollPane(
        createResultsPanel(),
        JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
        JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
), BorderLayout.CENTER);

        add(createButtonsPanel(), BorderLayout.SOUTH);  
        setVisible(true);
    }
    
    private JPanel createHeader() {
        JPanel header = new JPanel();
        header.setBackground(bgGlass);
        header.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(255, 255, 255, 20)),
            BorderFactory.createEmptyBorder(20, 40, 20, 40)
        ));
        
        JLabel title = new JLabel("🏆 Test Complete!");
        title.setFont(new Font("SF Pro Display", Font.BOLD, 28));
        title.setForeground(successColor);
        
        header.add(title);
        return header;
    }
    
    private JPanel createResultsPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(bgDark);
        panel.setBorder(BorderFactory.createEmptyBorder(50, 50, 30, 50));
        
        // Performance card
        JPanel performanceCard = createGlassCard();
        performanceCard.setLayout(new GridLayout(2, 2, 30, 25));
        performanceCard.setMaximumSize(new Dimension(700, 200));
        performanceCard.setAlignmentX(Component.CENTER_ALIGNMENT);

        
        performanceCard.add(createStatPanel("⚡ Speed", wpm + " WPM", accent1));
        performanceCard.add(createStatPanel("🎯 Accuracy", accuracy + "%", accent2));
        performanceCard.add(createStatPanel("⏱ Time", timeTaken + " seconds", accent3));
        performanceCard.add(createStatPanel("📊 Difficulty", difficulty.toUpperCase(), successColor));
        
        // Motivational message
        String message = getMotivationalMessage();
        String emoji = getMotivationalEmoji();
        
        JPanel messagePanel = new JPanel();
        messagePanel.setBackground(new Color(successColor.getRed(), successColor.getGreen(), successColor.getBlue(), 15));
        messagePanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(successColor.getRed(), successColor.getGreen(), successColor.getBlue(), 40), 2),
            BorderFactory.createEmptyBorder(30, 40, 30, 40)
        ));
        messagePanel.setMaximumSize(new Dimension(700, 150));
        messagePanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        
        JLabel emojiLabel = new JLabel(emoji);
        emojiLabel.setFont(new Font("SF Pro Display", Font.PLAIN, 48));
        
        JLabel messageLabel = new JLabel(message);
        messageLabel.setFont(new Font("SF Pro Display", Font.BOLD, 20));
        messageLabel.setForeground(textPrimary);
        
        messagePanel.add(emojiLabel);
        messagePanel.add(Box.createHorizontalStrut(20));
        messagePanel.add(messageLabel);
JPanel analysisCard = createGlassCard();
analysisCard.setLayout(new BoxLayout(analysisCard, BoxLayout.Y_AXIS));

analysisCard.setMaximumSize(new Dimension(700, Integer.MAX_VALUE));  // ✅ FIX
analysisCard.setAlignmentX(Component.CENTER_ALIGNMENT);


// --- stats grid ---
JPanel statsGrid = new JPanel(new GridLayout(2, 2, 20, 15));
statsGrid.setOpaque(false);
statsGrid.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
statsGrid.add(createMiniStat("⚡ Speed", wpm + " WPM", accent1));
statsGrid.add(createMiniStat("🎯 Accuracy", accuracy + "%", accent2));
statsGrid.add(createMiniStat("⏱ Time", timeTaken + " seconds", accent3));
statsGrid.add(createMiniStat("📊 Difficulty", difficulty.toUpperCase(), successColor));

// --- detailed text ---
analysisCard.add(statsGrid);

JLabel analysisText = new JLabel(
    "<html><div style='text-align:center; font-size:15px; "
    + "line-height:1.6; color:rgba(255,255,255,0.7); "
    + "font-family:SF Pro Display;'>"
    + getAnalysis().replace("\n", "<br>")
    + "</div></html>"
);

analysisText.setAlignmentX(Component.CENTER_ALIGNMENT);   // ✅ FIX
analysisText.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));

analysisCard.add(analysisText);

analysisText.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));

analysisCard.add(analysisText);


        panel.add(performanceCard);
        panel.add(Box.createVerticalStrut(30));
        panel.add(messagePanel);
        panel.add(Box.createVerticalStrut(30));
        panel.add(analysisCard);
        System.out.println("analysisCard size = " + analysisCard.getSize());  
        return panel;
    }
    
    private JPanel createGlassCard() {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(bgCard);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(255, 255, 255, 15), 1),
            BorderFactory.createEmptyBorder(30, 40, 30, 40)
        ));
        return card;
    }
    
    private JPanel createMiniStat(String label, String value, Color color) {
    JPanel panel = new JPanel();
    panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
    panel.setOpaque(false);

    JLabel l = new JLabel(label);
    l.setFont(new Font("SF Pro Display", Font.PLAIN, 13));
    l.setForeground(textSecondary);

    JLabel v = new JLabel(value);
    v.setFont(new Font("SF Pro Display", Font.BOLD, 16));
    v.setForeground(color);

    panel.add(l);
    panel.add(v);
    return panel;
}

    private JPanel createStatPanel(String label, String value, Color color) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(color.getRed(), color.getGreen(), color.getBlue(), 10));
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(color.getRed(), color.getGreen(), color.getBlue(), 30), 1),
            BorderFactory.createEmptyBorder(20, 25, 20, 25)
        ));
        
        JLabel labelText = new JLabel(label);
        labelText.setFont(new Font("SF Pro Display", Font.PLAIN, 14));
        labelText.setForeground(textSecondary);
        labelText.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel valueText = new JLabel(value);
        valueText.setFont(new Font("SF Pro Display", Font.BOLD, 24));
        valueText.setForeground(color);
        valueText.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        panel.add(labelText);
        panel.add(Box.createVerticalStrut(8));
        panel.add(valueText);
        
        return panel;
    }
    
    private JPanel createButtonsPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 20));
        panel.setBackground(bgDark);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 30, 30, 30));
        
        JButton retryBtn = createActionButton("🔄 Retry Test", accent1);
        retryBtn.addActionListener(e -> {
            new TypingParagraphUI(username);
            dispose();
        });
        
        JButton dashboardBtn = createActionButton("🏠 Dashboard", accent2);
        dashboardBtn.addActionListener(e -> {
            new HomePage();
            dispose();
        });
        
        JButton leaderboardBtn = createActionButton("🏆 Leaderboard", successColor);
        leaderboardBtn.addActionListener(e -> {
            new LeaderboardUI(username);
            dispose();
        });
        
        JButton exitBtn = createActionButton("❌ Exit", accent3);
        exitBtn.addActionListener(e -> System.exit(0));
        
        panel.add(retryBtn);
        panel.add(dashboardBtn);
        panel.add(leaderboardBtn);
        panel.add(exitBtn);
        
        return panel;
    }
    
    private JButton createActionButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("SF Pro Display", Font.BOLD, 15));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
        button.setPreferredSize(new Dimension(160, 45));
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
    
    private String getMotivationalMessage() {
        if (wpm >= 80) {
            return "Lightning Fast! You're a typing master!";
        } else if (wpm >= 60) {
            return "Awesome Speed! Keep up the great work!";
        } else if (wpm >= 40) {
            return "Good Progress! Keep practicing!";
        } else if (wpm >= 25) {
            return "Keep Climbing! You're improving!";
        } else {
            return "Practice Makes Perfect! Don't give up!";
        }
    }
    
    private String getMotivationalEmoji() {
        if (wpm >= 80) return "🔥";
        else if (wpm >= 60) return "🚀";
        else if (wpm >= 40) return "⭐";
        else if (wpm >= 25) return "💪";
        else return "🌱";
    }
    
    private String getAnalysis() {
        StringBuilder analysis = new StringBuilder();
        
        // Speed analysis
        if (wpm >= 80) {
            analysis.append("Your typing speed is exceptional! You're in the top tier of typists. ");
        } else if (wpm >= 60) {
            analysis.append("Great typing speed! You're well above average. ");
        } else if (wpm >= 40) {
            analysis.append("Your speed is good and shows solid typing skills. ");
        } else {
            analysis.append("Your typing speed has room for improvement. Regular practice will help. ");
        }
        
        // Accuracy analysis
        if (accuracy >= 95) {
            analysis.append("Your accuracy is outstanding! ");
        } else if (accuracy >= 85) {
            analysis.append("Good accuracy, but there's room for improvement. ");
        } else {
            analysis.append("Focus on accuracy before speed. ");
        }
        
        // Recommendations
        if (wpm < 40) {
            analysis.append("Try practicing with easier texts first to build muscle memory.");
        } else if (accuracy < 90) {
            analysis.append("Slow down slightly to improve accuracy, then gradually increase speed.");
        } else {
            analysis.append("Challenge yourself with harder difficulty levels to continue improving!");
        }
        
        return analysis.toString();
    }
}