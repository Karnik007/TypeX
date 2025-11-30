package Home;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import ui.TypingParagraphUI;
import ui.LeaderboardUI;

public class HomePage extends JFrame 
{

    Color bgDark = new Color(10, 10, 16); // Main page background
    Color bgCard = new Color(255, 255, 255, 12); // Card with glass effect
    Color bgGlass = new Color(255, 255, 255, 8); // Transparent navbar background
    Color accent1 = new Color(139, 69, 255); // Purple
    Color accent2 = new Color(0, 186, 255);  // Blue
    Color accent3 = new Color(255, 107, 107); // Red
    Color textPrimary = new Color(255, 255, 255, 230); // Primary text color
    Color textSecondary = new Color(255, 255, 255, 160); // Secondary text color

        public HomePage() 
        {
        setTitle("TypeX-Home");
        setSize(1200, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(bgDark); // the layer where all components are placed will have this bg color
        add(createModernNavbar(), BorderLayout.NORTH);
        add(createModernContent(), BorderLayout.CENTER);
        setVisible(true);
    }

    JPanel createModernNavbar() 
    {
        JPanel navbar = new JPanel(new BorderLayout());
        navbar.setBackground(bgGlass);
        navbar.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(255, 255, 255, 20)),
            BorderFactory.createEmptyBorder(20, 40, 20, 40)
        ));

        JPanel logoPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        logoPanel.setBackground(new Color(0, 0, 0, 0));
        ImageIcon logoIcon = new ImageIcon("c:\\Users\\hp\\Desktop\\Java_Project\\TypeX\\assets\\logo.png");
        if (logoIcon.getIconWidth() == -1) {
            logoIcon = null;
        } else {
            logoIcon = new ImageIcon(logoIcon.getImage().getScaledInstance(100, 50, Image.SCALE_SMOOTH));
        }
        JLabel logoText;
        if (logoIcon.getIconWidth() > 0 && logoIcon.getIconHeight() > 0) {
            logoText = new JLabel(logoIcon);
        } 
        else 
            
            {
            logoText = new JLabel("TypeX");
            logoText.setFont(new Font("SF Pro Display", Font.BOLD, 32));
        }
        logoText.setForeground(accent1);
        logoPanel.add(logoText);
        logoPanel.add(Box.createHorizontalStrut(15)); 
        JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 0));
        buttonsPanel.setBackground(new Color(0, 0, 0, 0));
        
        JButton leaderboardBtn = createGlassButton("🏆 Leaderboard", accent2, true);
        leaderboardBtn.addActionListener(e -> {
            String username = ModernPane.showInput(this, "Start Challenge", "Enter your username:");
            if(username == null )
            {
                return;
            }
            if (username.trim().isEmpty()) 
            {
                username = "Guest";
            }
            new LeaderboardUI(username);
            dispose();
        });

        JButton startBtn = createGlassButton("⚡ Start Test", accent1,true);
        startBtn.addActionListener(e -> {
        String username = ModernPane.showInput(this, "Start Challenge", "Enter your username:");
         if(username == null )
            {
                return;
            }
            if (username.trim().isEmpty()) 
            {
                username = "Guest";
            }
                new TypingParagraphUI(username);
                dispose();
        });
        buttonsPanel.add(leaderboardBtn);
        buttonsPanel.add(startBtn);
        navbar.add(logoPanel, BorderLayout.WEST);
        navbar.add(buttonsPanel, BorderLayout.EAST);
        return navbar;
    }

    JButton createGlassButton(String text, Color accentColor, boolean isPrimary) {
        JButton button = new JButton(text);
        button.setFont(new Font("SF Pro Display", Font.BOLD, 15));
        
        if (isPrimary) 
        {
            button.setBackground(accentColor);
            button.setForeground(Color.WHITE);
        } 
        else 
        {
            button.setBackground(new Color(accentColor.getRed(), accentColor.getGreen(), accentColor.getBlue(), 30));
            button.setForeground(accentColor.brighter());
        }
        button.setPreferredSize(new Dimension(160, 44));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setContentAreaFilled(false);  
        button.setOpaque(true);             
        button.setBorderPainted(false);             
        button.addMouseListener(new MouseAdapter() 
        {
            @Override
            public void mouseEntered(MouseEvent e) 
            {
                if (isPrimary) 
                {
                    int r = Math.min(255, accentColor.getRed() + 20);
                    int g = Math.min(255, accentColor.getGreen() + 20);
                    int b = Math.min(255, accentColor.getBlue() + 20);
                    button.setBackground(new Color(r, g, b));
                } 
                button.setBorder(BorderFactory.createLineBorder(new Color(255, 255, 255,100 ), 1));
            }

            @Override
            public void mouseExited(MouseEvent e)
            {
                if (isPrimary) 
                {
                    button.setBackground(accentColor);
                } 
                button.setBorder(null);
            }
        });
        return button;
    }

JPanel createModernContent() 
{
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS)); //box layout is used because it arranges components in a single vertical column
        mainPanel.setBackground(bgDark);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(60, 60, 60, 60));

        JLabel heroTitle = new JLabel("Master the Art of Speed Typing", SwingConstants.CENTER);
        heroTitle.setFont(new Font("SF Pro Display", Font.PLAIN, 28));
        heroTitle.setForeground(textPrimary);
        heroTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel heroSubtitle = new JLabel("Join the revolution", SwingConstants.CENTER);
        heroSubtitle.setFont(new Font("SF Pro Display", Font.PLAIN, 16));
        heroSubtitle.setForeground(textSecondary);
        heroSubtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel separator = new JPanel() 
        {
            @Override
            protected void paintComponent(Graphics g) 
            {
                Graphics2D g2d = (Graphics2D) g;
                GradientPaint gradient = new GradientPaint(0, 0, accent1, getWidth(), 0, accent2);
                g2d.setPaint(gradient);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
            }
        };

        separator.setPreferredSize(new Dimension(300, 50));
        separator.setMaximumSize(new Dimension(300, 50));
        separator.setAlignmentX(Component.CENTER_ALIGNMENT);
        separator.setOpaque(false);

        mainPanel.add(heroTitle);
        mainPanel.add(Box.createVerticalStrut(10));
        mainPanel.add(heroSubtitle);
        mainPanel.add(Box.createVerticalStrut(30));
        mainPanel.add(separator);
        mainPanel.add(Box.createVerticalStrut(50));

        mainPanel.add(createGlassCard("🎯 About TypeX", 
            "Experience the ultimate typing challenge in our cyberpunk-themed arena. Track your progress, compete with others, and become a typing legend in this immersive digital world!", accent1, true));
        mainPanel.add(Box.createVerticalStrut(25));

        JPanel cardGrid = new JPanel(new GridLayout(1, 2, 25, 0));
        cardGrid.setBackground(bgDark);
        cardGrid.add(createGlassCard("🚀 Features", 
            "⚡ Real-time WPM Tracking\n🎮 Interactive Challenges\n📊 Analytics Dashboard\n🏆 Global Leaderboards\n🎨 Custom Themes\n📈 Progress History", accent2, false));
        cardGrid.add(createGlassCard("⚡ Quick Start", 
            "1.Click 'Start Test' to begin your challenge\n2.Type as fast and accurately as possible\n3.View real-time statistics and feedback\n4.Complete tests to unlock achievements\n5.Climb leaderboards and earn rewards", accent3, false));
        
        mainPanel.add(cardGrid);
        return mainPanel;
    }

    JPanel createGlassCard(String title, String content, Color accentColor, boolean isHero) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(bgCard);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(255, 255, 255, 15), 1),
            BorderFactory.createEmptyBorder(isHero ? 40 : 30, isHero ? 50 : 30, isHero ? 40 : 30, isHero ? 50 : 30)
        ));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("SF Pro Display", Font.BOLD, isHero ? 24 : 20));
        titleLabel.setForeground(accentColor);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        if (title.contains("Features")) 
        {
            JPanel contentPanel = new JPanel();
            contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
            contentPanel.setBackground(new Color(0, 0, 0, 0));
            contentPanel.setBorder(BorderFactory.createEmptyBorder(15, 0, 0, 0));
            String[] features = content.split("\n");
            for (String feature : features) 
            {
                JLabel featureLabel = new JLabel(feature);
                featureLabel.setFont(new Font("SF Pro Text", Font.PLAIN, 15));
                featureLabel.setForeground(textSecondary);
                featureLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
                featureLabel.setBorder(BorderFactory.createEmptyBorder(3, 0, 3, 0));
                contentPanel.add(featureLabel);
            }
            card.add(titleLabel);
            card.add(contentPanel);
        } else 
            {
            JPanel contentPanel = new JPanel();
            contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
            contentPanel.setBackground(new Color(0, 0, 0, 0));
            contentPanel.setBorder(BorderFactory.createEmptyBorder(15, 0, 0, 0));
            
            if (title.contains("Quick Start")) {
                String[] steps = content.split("\n");
                for (String step : steps) {
                    JLabel stepLabel = new JLabel(step, SwingConstants.LEFT);
                    stepLabel.setFont(new Font("SF Pro Text", Font.PLAIN, 15));
                    stepLabel.setForeground(textSecondary);
                    stepLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
                    stepLabel.setBorder(BorderFactory.createEmptyBorder(3, 0, 3, 0));
                    contentPanel.add(stepLabel);
                }
            } 
            else {
                JTextArea contentArea = new JTextArea(content);
                contentArea.setFont(new Font("SF Pro Text", Font.PLAIN, isHero ? 16 : 15));
                contentArea.setForeground(isHero ? textPrimary : textSecondary);
                contentArea.setBackground(new Color(0, 0, 0, 0));
                contentArea.setLineWrap(true);
                contentArea.setEditable(false);
                contentArea.setBorder(null);
                contentPanel.add(contentArea);
            }

            card.add(titleLabel);
            card.add(contentPanel);
        }
        return card;
    }
    public static void main(String[] args) 
    {
        try 
        {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } 
        catch (Exception e)
        {
            e.printStackTrace();
        }
        SwingUtilities.invokeLater(HomePage::new);
    }
}