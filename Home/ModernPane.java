package Home;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class ModernPane {

    public static String showInput(JFrame parent, String title, String message) {
        Color bgDark = new Color(10, 10, 16);
        Color accentColor = new Color(139, 69, 255);
        Color textPrimary = new Color(255, 255, 255, 230);
        Color textSecondary = new Color(255, 255, 255, 160);
        Font mainFont = new Font("SF Pro Display", Font.PLAIN, 15);
        Font titleFont = new Font("SF Pro Display", Font.BOLD, 18);

        JDialog dialog = new JDialog(parent, title, true);
        dialog.setUndecorated(true);
        dialog.setLayout(new BorderLayout());

        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBackground(bgDark);
        contentPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(accentColor, 1),
            new EmptyBorder(25, 25, 25, 25)
        ));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(titleFont);
        titleLabel.setForeground(accentColor);
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel msgLabel = new JLabel(message);
        msgLabel.setFont(mainFont);
        msgLabel.setForeground(textSecondary);
        msgLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JTextField inputField = new JTextField();
        inputField.setFont(mainFont);
        inputField.setForeground(textPrimary);
        inputField.setBackground(bgDark);
        inputField.setCaretColor(accentColor);
        inputField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 2, 0, new Color(255, 255, 255, 40)),
            new EmptyBorder(5, 0, 10, 0)
        ));
        inputField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        inputField.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        buttonPanel.setBackground(bgDark);
        buttonPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JButton cancelBtn = createButton("Cancel", false, accentColor, textSecondary);
        JButton okBtn = createButton("Confirm", true, accentColor, Color.WHITE);

        final String[] result = {null};

        okBtn.addActionListener(e -> {
            result[0] = inputField.getText();
            dialog.dispose();
        });

        cancelBtn.addActionListener(e -> dialog.dispose());

        inputField.addActionListener(e -> {
            result[0] = inputField.getText();
            dialog.dispose();
        });

        buttonPanel.add(cancelBtn);
        buttonPanel.add(okBtn);

        contentPanel.add(titleLabel);
        contentPanel.add(Box.createVerticalStrut(15));
        contentPanel.add(msgLabel);
        contentPanel.add(Box.createVerticalStrut(20));
        contentPanel.add(inputField);
        contentPanel.add(Box.createVerticalStrut(30));
        contentPanel.add(buttonPanel);

        dialog.add(contentPanel);
        dialog.pack();
        dialog.setSize(400, 250);
        dialog.setLocationRelativeTo(parent);
        dialog.setVisible(true);

        return result[0];
    }

    private static JButton createButton(String text, boolean isPrimary, Color accent, Color textColor) {
        JButton btn = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                if (getModel().isRollover()) {
                    g2.setColor(getBackground().brighter());
                } else {
                    g2.setColor(getBackground());
                }

                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                g2.dispose();

                super.paintComponent(g);
            }
        };

        btn.setFont(new Font("SF Pro Display", Font.BOLD, 14));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        btn.setOpaque(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(100, 35));
        btn.setForeground(textColor);

        if (isPrimary) {
            btn.setBackground(accent);
        } else {
            btn.setBackground(new Color(255, 255, 255, 20));
        }

        return btn;
    }
}
