package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.*;
import java.util.*;
import java.util.List;
import Home.HomePage;

public class LeaderboardUI extends JFrame {

    Color bgDark = new Color(10, 10, 16);
    Color bgCard = new Color(25, 25, 35); // solid instead of transparent
    Color bgGlass = new Color(40, 40, 55, 180); // semi-glass, but cleared properly
    Color accent1 = new Color(139, 69, 255);
    Color accent2 = new Color(0, 186, 255);
    Color goldColor = new Color(255, 215, 0);
    Color silverColor = new Color(192, 192, 192);
    Color bronzeColor = new Color(205, 127, 50);
    Color textPrimary = new Color(255, 255, 255, 230);
    Color textSecondary = new Color(200, 200, 200, 180);

    String currentUser;
    JTable leaderboardTable;
    DefaultTableModel tableModel;
    JButton allTimeBtn, myHistoryBtn;
    boolean showingMyHistory = false;

    JLabel totalPlayersLabel;
    JLabel topSpeedLabel;
    JLabel avgSpeedLabel;

    public LeaderboardUI(String username) {
        this.currentUser = username;

        setTitle("TypeX - Leaderboard");
        setSize(1100, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(bgDark);
        setLayout(new BorderLayout());

        add(createHeader(), BorderLayout.NORTH);
        add(createLeaderboardPanel(), BorderLayout.CENTER);
        add(createButtonsPanel(), BorderLayout.SOUTH);

        loadLeaderboardData(false);
        setVisible(true);
    }

    private JPanel createHeader() {
        JPanel header = new ClearPanel(new BorderLayout(), bgGlass);
        header.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(255, 255, 255, 20)),
                BorderFactory.createEmptyBorder(20, 40, 20, 40)));

        JLabel title = new JLabel("🏆 TypeX Leaderboard");
        title.setFont(new Font("SF Pro Display", Font.BOLD, 28));
        title.setForeground(goldColor);

        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 0));
        filterPanel.setOpaque(false);

        allTimeBtn = createFilterButton("🌍 All Time", true);
        myHistoryBtn = createFilterButton("👤 My History", false);

        allTimeBtn.addActionListener(e -> {
            showingMyHistory = false;
            updateButtonStates();
            loadLeaderboardData(false);
        });

        myHistoryBtn.addActionListener(e -> {
            showingMyHistory = true;
            updateButtonStates();
            loadLeaderboardData(true);
        });

        filterPanel.add(allTimeBtn);
        filterPanel.add(myHistoryBtn);

        header.add(title, BorderLayout.WEST);
        header.add(filterPanel, BorderLayout.EAST);

        return header;
    }

    private JButton createFilterButton(String text, boolean selected) {
        JButton button = new JButton(text);
        // Use a font that better supports emojis on Windows
        Font baseFont = new Font("Segoe UI", Font.BOLD, 14);
        // Try to use emoji font if available, otherwise fall back
        try {
            Font emojiFont = new Font("Segoe UI Emoji", Font.BOLD, 14);
            if (emojiFont.getFamily().equals("Segoe UI Emoji")) {
                button.setFont(emojiFont);
            } else {
                button.setFont(baseFont);
            }
        } catch (Exception e) {
            button.setFont(baseFont);
        }
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setBorder(null);
        button.setContentAreaFilled(true);
        button.setOpaque(true);
        button.setPreferredSize(new Dimension(140, 38));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // High-contrast styles so text is always clearly visible
        if (selected) {
            // Solid, slightly darker pill for the active filter
            button.setBackground(accent1.darker());
        } else {
            // Lighter translucent pill for inactive filter
            button.setBackground(new Color(accent1.getRed(), accent1.getGreen(), accent1.getBlue(), 80));
        }
        // Always keep text bright for readability
        button.setForeground(Color.WHITE);

        return button;
    }

    // updates button colors to show which filter is currently active
    private void updateButtonStates() {
        if (showingMyHistory) {
            // make my history button darker (active), all time lighter (inactive)
            myHistoryBtn.setBackground(accent1.darker());
            allTimeBtn.setBackground(new Color(accent1.getRed(), accent1.getGreen(), accent1.getBlue(), 80));
        } else {
            // make all time button darker (active), my history lighter (inactive)
            allTimeBtn.setBackground(accent1.darker());
            myHistoryBtn.setBackground(new Color(accent1.getRed(), accent1.getGreen(), accent1.getBlue(), 80));
        }
        // Text for both buttons should stay bright
        allTimeBtn.setForeground(Color.WHITE);
        myHistoryBtn.setForeground(Color.WHITE);

        // Ensure no borders are painted on either button
        allTimeBtn.setBorderPainted(false);
        allTimeBtn.setBorder(null);
        allTimeBtn.setFocusPainted(false);
        myHistoryBtn.setBorderPainted(false);
        myHistoryBtn.setBorder(null);
        myHistoryBtn.setFocusPainted(false);

        // Force repaint to remove any lingering borders
        allTimeBtn.repaint();
        myHistoryBtn.repaint();
    }

    private JPanel createLeaderboardPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(bgDark);
        panel.setBorder(BorderFactory.createEmptyBorder(30, 40, 20, 40));

        String[] columns = { "Rank", "Player", "WPM", "Accuracy", "Difficulty", "Date" };
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        leaderboardTable = new JTable(tableModel);
        leaderboardTable.setBackground(bgCard);
        leaderboardTable.setForeground(textPrimary);
        leaderboardTable.setFont(new Font("SF Pro Text", Font.PLAIN, 14));
        leaderboardTable.setRowHeight(45);
        leaderboardTable.setShowGrid(false);
        leaderboardTable.setIntercellSpacing(new Dimension(0, 5));
        leaderboardTable.setSelectionBackground(new Color(accent1.getRed(), accent1.getGreen(), accent1.getBlue(), 50));
        leaderboardTable.setSelectionForeground(textPrimary);

        JTableHeader header = leaderboardTable.getTableHeader();
        // Make header clearly readable: light background, dark text
        header.setOpaque(true);
        header.setBackground(new Color(245, 245, 250));
        header.setForeground(Color.BLACK);
        header.setFont(new Font("SF Pro Display", Font.BOLD, 16));
        header.setPreferredSize(new Dimension(header.getWidth(), 50));
        ((DefaultTableCellRenderer) header.getDefaultRenderer()).setHorizontalAlignment(JLabel.CENTER);

        DefaultTableCellRenderer leaderboardRenderer = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(
                    JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

                setOpaque(true);
                setHorizontalAlignment(CENTER);
                setFont(new Font("SF Pro Text", Font.PLAIN, 14));

                if (!isSelected) {
                    setBackground(bgCard);
                }

                setForeground(isSelected ? Color.WHITE : textPrimary);

                // special styling for rank column (first column)
                if (column == 0) {
                    setFont(new Font("SF Pro Display", Font.BOLD, 16));
                    String rankText = (value != null) ? value.toString() : "";
                    Color rankColor = isSelected ? Color.WHITE : textSecondary;

                    // add medal emojis for top 3 ranks (only in all-time view)
                    if (!showingMyHistory) {
                        switch (row) {
                            case 0:
                                rankText = "🥇 " + value;
                                rankColor = isSelected ? Color.WHITE : goldColor;
                                break;
                            case 1:
                                rankText = "🥈 " + value;
                                rankColor = isSelected ? Color.WHITE : silverColor;
                                break;
                            case 2:
                                rankText = "🥉 " + value;
                                rankColor = isSelected ? Color.WHITE : bronzeColor;
                                break;
                        }
                    }
                    setText(rankText);
                    setForeground(rankColor);
                }
                return this;
            }
        };

        for (int i = 0; i < leaderboardTable.getColumnCount(); i++) {
            leaderboardTable.getColumnModel().getColumn(i).setCellRenderer(leaderboardRenderer);
        }

        leaderboardTable.getColumnModel().getColumn(0).setPreferredWidth(80);
        leaderboardTable.getColumnModel().getColumn(1).setPreferredWidth(200);
        leaderboardTable.getColumnModel().getColumn(2).setPreferredWidth(100);
        leaderboardTable.getColumnModel().getColumn(3).setPreferredWidth(100);
        leaderboardTable.getColumnModel().getColumn(4).setPreferredWidth(120);
        leaderboardTable.getColumnModel().getColumn(5).setPreferredWidth(150);

        JScrollPane scrollPane = new JScrollPane(leaderboardTable);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(255, 255, 255, 15), 1));
        scrollPane.getViewport().setBackground(bgCard);

        JPanel statsPanel = createStatsPanel();

        panel.add(statsPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createStatsPanel() {
        JPanel panel = new ClearPanel(new FlowLayout(FlowLayout.CENTER, 40, 15), bgGlass);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(255, 255, 255, 15), 1),
                BorderFactory.createEmptyBorder(15, 30, 15, 30)));

        // Keep references so updateStats() can update text directly
        totalPlayersLabel = createStatLabel("👥 Total Players: 0");
        topSpeedLabel = createStatLabel("⚡ Top Speed: 0 WPM");
        avgSpeedLabel = createStatLabel("📊 Average: 0 WPM");

        panel.add(totalPlayersLabel);
        panel.add(topSpeedLabel);
        panel.add(avgSpeedLabel);

        return panel;
    }

    private JLabel createStatLabel(String text) {
        return new ClearLabel(text);
    }

    private JPanel createButtonsPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 20));
        panel.setBackground(bgDark);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 30, 30, 30));

        JButton dashboardBtn = createActionButton("🏠 Dashboard", accent2);
        dashboardBtn.addActionListener(e -> {
            new HomePage();
            dispose();
        });

        JButton newTestBtn = createActionButton("⚡ New Test", accent1);
        newTestBtn.addActionListener(e -> {
            new TypingParagraphUI(currentUser);
            dispose();
        });

        JButton refreshBtn = createActionButton("🔄 Refresh", new Color(100, 100, 100));
        refreshBtn.addActionListener(e -> loadLeaderboardData(showingMyHistory));

        panel.add(dashboardBtn);
        panel.add(newTestBtn);
        panel.add(refreshBtn);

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
        button.setPreferredSize(new Dimension(150, 45));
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

    private void loadLeaderboardData(boolean myHistoryOnly) {
        tableModel.setRowCount(0); // clear the table first
        List<ResultEntry> entries = new ArrayList<>();

        File file = new File("results.txt");
        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                // each line is formatted like: username|difficulty|wpm|accuracy|date
                String[] parts = line.split("\\|");
                if (parts.length == 5) {
                    String username = parts[0];
                    String difficulty = parts[1];
                    int wpm = Integer.parseInt(parts[2]);
                    int accuracy = Integer.parseInt(parts[3]);
                    String date = parts[4];

                    // if myHistoryOnly is true, only add entries for current user
                    if (!myHistoryOnly || username.equals(currentUser)) {
                        entries.add(new ResultEntry(username, difficulty, wpm, accuracy, date));
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        // sort by WPM highest to lowest
        entries.sort((a, b) -> Integer.compare(b.wpm, a.wpm));

        int rank = 1;
        for (ResultEntry entry : entries) {
            Object[] row = {
                    rank++,
                    entry.username,
                    entry.wpm + " WPM",
                    entry.accuracy + "%",
                    entry.difficulty,
                    entry.date
            };
            tableModel.addRow(row);
        }

        updateStats(entries);
        leaderboardTable.repaint(); // ensure full redraw
    }

    private void updateStats(List<ResultEntry> entries) {
        if (entries.isEmpty())
            return;

        Set<String> uniquePlayers = new HashSet<>();
        int totalWPM = 0;
        int maxWPM = 0;

        for (ResultEntry entry : entries) {
            uniquePlayers.add(entry.username);
            totalWPM += entry.wpm;
            maxWPM = Math.max(maxWPM, entry.wpm);
        }

        int avgWPM = totalWPM / entries.size();

        // Directly update known labels instead of walking the component tree
        if (totalPlayersLabel != null) {
            totalPlayersLabel.setText("👥 Total Players: " + uniquePlayers.size());
        }
        if (topSpeedLabel != null) {
            topSpeedLabel.setText("⚡ Top Speed: " + maxWPM + " WPM");
        }
        if (avgSpeedLabel != null) {
            avgSpeedLabel.setText("📊 Average: " + avgWPM + " WPM");
        }
    }

    private static class ResultEntry {
        String username;
        String difficulty;
        int wpm;
        int accuracy;
        String date;

        ResultEntry(String username, String difficulty, int wpm, int accuracy, String date) {
            this.username = username;
            this.difficulty = difficulty;
            this.wpm = wpm;
            this.accuracy = accuracy;
            this.date = date;
        }
    }

    /**
     * Small helper panel that always clears and repaints using its background
     * color.
     * Used for all the "glass" style sections to avoid repeating paintComponent
     * code.
     */
    private static class ClearPanel extends JPanel {
        ClearPanel(LayoutManager layout, Color background) {
            super(layout);
            setOpaque(false);
            setBackground(background);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setComposite(AlphaComposite.Src);
            g2.setColor(getBackground());
            g2.fillRect(0, 0, getWidth(), getHeight());
            g2.dispose();
            super.paintComponent(g);
        }
    }

    /**
     * Label that clears and repaints itself whenever the text changes,
     * mirroring the previous anonymous JLabel behavior.
     */
    private static class ClearLabel extends JLabel {
        ClearLabel(String text) {
            super(text);
        }

        @Override
        public void setText(String t) {
            super.setText(t);
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setComposite(AlphaComposite.Src);
            g2.setColor(getBackground());
            g2.fillRect(0, 0, getWidth(), getHeight());
            g2.dispose();
            super.paintComponent(g);
        }
    }
}