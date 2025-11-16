import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * Main application class for the Fitness Tracker
 * Serves as the entry point and coordinates between different sections
 */
public class MainApp extends JFrame {
    // Main panels
    private JPanel mainPanel;
    private WorkoutPanel workoutPanel;
    private NutritionPanel nutritionPanel;
    
    // Theme colors
    public static final Color DARK_BG = new Color(33, 33, 33);
    public static final Color DARKER_BG = new Color(18, 18, 18);
    public static final Color ACCENT_COLOR = new Color(76, 175, 80);
    public static final Color TEXT_COLOR = new Color(240, 240, 240);
    public static final Color SECONDARY_TEXT = new Color(200, 200, 200);
    
    // Constructor
    public MainApp() {
        setTitle("Fitness Tracker");
        setSize(900, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        initializeComponents();
        layoutComponents();
        applyDarkTheme();
        
        setVisible(true);
    }
    
    private void initializeComponents() {
        mainPanel = new JPanel(new CardLayout());
        
        // Initialize section panels
        workoutPanel = new WorkoutPanel();
        nutritionPanel = new NutritionPanel();
    }
    
    private void layoutComponents() {
        // Create a main container panel with a vertical BoxLayout
        JPanel mainContainer = new JPanel();
        mainContainer.setLayout(new BoxLayout(mainContainer, BoxLayout.Y_AXIS));
        mainContainer.setBackground(DARK_BG);
        
        // Add header panel
        JPanel headerPanel = createHeaderPanel();
        headerPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, headerPanel.getPreferredSize().height));
        mainContainer.add(headerPanel);
        
        // Create navigation panel with buttons
        JPanel navigationPanel = new JPanel();
        navigationPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 30, 20));
        navigationPanel.setBackground(DARKER_BG);
        navigationPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        navigationPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 100));
        
        JButton workoutNavButton = createStyledButton("Workout Plans");
        JButton nutritionNavButton = createStyledButton("Nutrition Calculator");
        
        navigationPanel.add(workoutNavButton);
        navigationPanel.add(nutritionNavButton);
        
        mainContainer.add(navigationPanel);
        
        // Add a small gap
        mainContainer.add(Box.createRigidArea(new Dimension(0, 10)));
        
        // Add main content panel
        mainContainer.add(mainPanel);
        
        // Set up action listeners for navigation buttons
        workoutNavButton.addActionListener(e -> {
            CardLayout cl = (CardLayout) mainPanel.getLayout();
            cl.show(mainPanel, "workout");
        });
        
        nutritionNavButton.addActionListener(e -> {
            CardLayout cl = (CardLayout) mainPanel.getLayout();
            cl.show(mainPanel, "nutrition");
        });
        
        // Add panels to main panel with card layout
        mainPanel.add(workoutPanel, "workout");
        mainPanel.add(nutritionPanel, "nutrition");
        
        // Add main container to frame
        add(mainContainer);
        
        // Show workout panel by default
        CardLayout cl = (CardLayout) mainPanel.getLayout();
        cl.show(mainPanel, "workout");
    }
    
    private JPanel createHeaderPanel() {
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(DARKER_BG);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 10, 20));
        
        JLabel titleLabel = new JLabel("FITNESS TRACKER");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        titleLabel.setForeground(ACCENT_COLOR);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        
        JLabel subtitleLabel = new JLabel("Track your workouts and nutrition for better results");
        subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitleLabel.setForeground(SECONDARY_TEXT);
        subtitleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        
        JPanel labelPanel = new JPanel(new BorderLayout());
        labelPanel.setBackground(DARKER_BG);
        labelPanel.add(titleLabel, BorderLayout.CENTER);
        labelPanel.add(subtitleLabel, BorderLayout.SOUTH);
        
        headerPanel.add(labelPanel, BorderLayout.CENTER);
        
        return headerPanel;
    }
    
    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setPreferredSize(new Dimension(220, 50));
        button.setMaximumSize(new Dimension(220, 50));
        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.setBackground(Color.BLACK);  // Black background
        button.setForeground(Color.BLACK);  // Changed from WHITE to BLACK
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(100, 100, 100), 2),  // Gray border
            BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        
        // Add hover effect
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(new Color(40, 40, 40));  // Dark gray on hover
                button.setForeground(Color.BLACK);  // Changed from WHITE to BLACK
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(Color.BLACK);  // Back to black
                button.setForeground(Color.BLACK);  // Changed from WHITE to BLACK
            }
        });
        
        return button;
    }
    
    private void applyDarkTheme() {
        // Set global UI properties for dark theme
        UIManager.put("Panel.background", DARK_BG);
        UIManager.put("OptionPane.background", DARK_BG);
        UIManager.put("OptionPane.messageForeground", TEXT_COLOR);
        UIManager.put("Label.foreground", TEXT_COLOR);
        UIManager.put("ComboBox.background", DARKER_BG);
        UIManager.put("ComboBox.foreground", TEXT_COLOR);
        UIManager.put("TextField.background", DARKER_BG);
        UIManager.put("TextField.foreground", TEXT_COLOR);
        UIManager.put("TextArea.background", DARKER_BG);
        UIManager.put("TextArea.foreground", TEXT_COLOR);
        UIManager.put("ScrollPane.background", DARKER_BG);
        UIManager.put("TitledBorder.titleColor", ACCENT_COLOR);
    }
    
    public static void main(String[] args) {
        try {
            // Set system look and feel
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        SwingUtilities.invokeLater(() -> new MainApp());
    }
}
