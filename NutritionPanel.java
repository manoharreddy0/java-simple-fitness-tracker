import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.text.DecimalFormat;

/**
 * NutritionPanel class to handle the nutrition section of the Fitness Tracker
 * Calculates nutrition needs based on user input
 */
public class NutritionPanel extends JPanel {
    // Nutrition components
    private JTextField heightField, weightField, ageField;
    private JComboBox<String> genderComboBox;
    private JComboBox<String> activityLevelComboBox;
    private JComboBox<String> goalComboBox;
    private JButton calculateButton;
    private JTextArea nutritionResultsArea;
    
    // Constructor
    public NutritionPanel() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));
        setBackground(MainApp.DARK_BG);
        setPreferredSize(new Dimension(800, 400));
        
        initializeComponents();
        layoutComponents();
        addEventListeners();
    }
    
    private void initializeComponents() {
        // Initialize nutrition panel components
        heightField = createStyledTextField();
        weightField = createStyledTextField();
        ageField = createStyledTextField();
        
        genderComboBox = new JComboBox<>(new String[] {"Male", "Female"});
        styleComboBox(genderComboBox);
        
        activityLevelComboBox = new JComboBox<>(new String[] {
                "Sedentary (little or no exercise)",
                "Lightly active (light exercise 1-3 days/week)",
                "Moderately active (moderate exercise 3-5 days/week)",
                "Very active (hard exercise 6-7 days/week)",
                "Super active (very hard exercise & physical job)"
        });
        styleComboBox(activityLevelComboBox);
        
        goalComboBox = new JComboBox<>(new String[] {
                "Maintain weight",
                "Lose weight",
                "Gain weight"
        });
        styleComboBox(goalComboBox);
        
        calculateButton = new JButton("Calculate Nutrition Needs");
        calculateButton.setFont(new Font("Arial", Font.BOLD, 14));
        calculateButton.setBackground(Color.BLACK);  // Black background
        calculateButton.setForeground(Color.WHITE);  // White text for contrast
        calculateButton.setFocusPainted(false);
        calculateButton.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(100, 100, 100), 2),  // Gray border
            BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        
        // Add hover effect
        calculateButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                calculateButton.setBackground(new Color(40, 40, 40));  // Dark gray on hover
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                calculateButton.setBackground(Color.BLACK);  // Back to black
            }
        });
        
        nutritionResultsArea = new JTextArea(20, 40);
        nutritionResultsArea.setEditable(false);
        nutritionResultsArea.setLineWrap(true);
        nutritionResultsArea.setWrapStyleWord(true);
        nutritionResultsArea.setBackground(MainApp.DARKER_BG);
        nutritionResultsArea.setForeground(MainApp.TEXT_COLOR);
        nutritionResultsArea.setFont(new Font("Arial", Font.PLAIN, 14));
        nutritionResultsArea.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
    }
    
    private JTextField createStyledTextField() {
        JTextField field = new JTextField(10);
        field.setBackground(MainApp.DARKER_BG);
        field.setForeground(MainApp.TEXT_COLOR);
        field.setFont(new Font("Arial", Font.PLAIN, 14));
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(60, 60, 60)),
            BorderFactory.createEmptyBorder(5, 7, 5, 7)
        ));
        field.setCaretColor(MainApp.TEXT_COLOR);
        return field;
    }
    
    private void styleComboBox(JComboBox<String> comboBox) {
        comboBox.setBackground(MainApp.DARKER_BG);
        comboBox.setForeground(MainApp.TEXT_COLOR);
        comboBox.setFont(new Font("Arial", Font.PLAIN, 14));
        comboBox.setBorder(BorderFactory.createLineBorder(new Color(60, 60, 60)));
        
        // Style the dropdown
        comboBox.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, 
                                                         boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                setBackground(isSelected ? MainApp.ACCENT_COLOR : MainApp.DARKER_BG);
                setForeground(isSelected ? Color.WHITE : MainApp.TEXT_COLOR);
                return this;
            }
        });
    }
    
    private void layoutComponents() {
        // Layout nutrition panel
        JPanel nutritionInputPanel = new JPanel(new GridLayout(7, 2, 10, 10));
        nutritionInputPanel.setBackground(MainApp.DARK_BG);
        nutritionInputPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(MainApp.ACCENT_COLOR, 1),
            "Personal Information",
            TitledBorder.CENTER,
            TitledBorder.TOP,
            new Font("Arial", Font.BOLD, 14),
            MainApp.ACCENT_COLOR
        ));
        
        // Create styled labels
        JLabel heightLabel = createStyledLabel("Height (cm):");
        JLabel weightLabel = createStyledLabel("Weight (kg):");
        JLabel ageLabel = createStyledLabel("Age:");
        JLabel genderLabel = createStyledLabel("Gender:");
        JLabel activityLabel = createStyledLabel("Activity Level:");
        JLabel goalLabel = createStyledLabel("Goal:");
        
        nutritionInputPanel.add(heightLabel);
        nutritionInputPanel.add(heightField);
        nutritionInputPanel.add(weightLabel);
        nutritionInputPanel.add(weightField);
        nutritionInputPanel.add(ageLabel);
        nutritionInputPanel.add(ageField);
        nutritionInputPanel.add(genderLabel);
        nutritionInputPanel.add(genderComboBox);
        nutritionInputPanel.add(activityLabel);
        nutritionInputPanel.add(activityLevelComboBox);
        nutritionInputPanel.add(goalLabel);
        nutritionInputPanel.add(goalComboBox);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.setBackground(MainApp.DARK_BG);
        buttonPanel.add(calculateButton);
        
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(MainApp.DARK_BG);
        topPanel.add(nutritionInputPanel, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        JScrollPane nutritionScrollPane = new JScrollPane(nutritionResultsArea);
        nutritionScrollPane.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(MainApp.ACCENT_COLOR, 1),
            "Nutrition Recommendations",
            TitledBorder.CENTER,
            TitledBorder.TOP,
            new Font("Arial", Font.BOLD, 14),
            MainApp.ACCENT_COLOR
        ));
        
        JScrollBar verticalScrollBar = nutritionScrollPane.getVerticalScrollBar();
        verticalScrollBar.setBackground(MainApp.DARKER_BG);
        verticalScrollBar.setForeground(MainApp.ACCENT_COLOR);
        
        add(topPanel, BorderLayout.NORTH);
        add(nutritionScrollPane, BorderLayout.CENTER);
    }
    
    private JLabel createStyledLabel(String text) {
        JLabel label = new JLabel(text);
        label.setForeground(MainApp.TEXT_COLOR);
        label.setFont(new Font("Arial", Font.BOLD, 14));
        label.setHorizontalAlignment(SwingConstants.RIGHT);
        return label;
    }
    
    private void addEventListeners() {
        calculateButton.addActionListener(e -> calculateNutrition());
        
        // Add enter key listener to fields
        ActionListener enterAction = e -> calculateNutrition();
        
        heightField.addActionListener(enterAction);
        weightField.addActionListener(enterAction);
        ageField.addActionListener(enterAction);
    }
    
    private void calculateNutrition() {
        try {
            // Get user inputs
            double height = Double.parseDouble(heightField.getText());
            double weight = Double.parseDouble(weightField.getText());
            int age = Integer.parseInt(ageField.getText());
            String gender = (String) genderComboBox.getSelectedItem();
            String activityLevel = (String) activityLevelComboBox.getSelectedItem();
            String goal = (String) goalComboBox.getSelectedItem();
            
            // Input validation
            if (height <= 0 || weight <= 0 || age <= 0) {
                JOptionPane.showMessageDialog(this, 
                    "Please enter positive values for height, weight, and age.", 
                    "Input Error", 
                    JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (age > 120) {
                JOptionPane.showMessageDialog(this, 
                    "Please enter a valid age (1-120).", 
                    "Input Error", 
                    JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Calculate BMR (Basal Metabolic Rate) using Mifflin-St Jeor Equation
            double bmr;
            if (gender.equals("Male")) {
                bmr = (10 * weight) + (6.25 * height) - (5 * age) + 5;
            } else {
                bmr = (10 * weight) + (6.25 * height) - (5 * age) - 161;
            }
            
            // Apply activity multiplier
            double tdee; // Total Daily Energy Expenditure
            switch (activityLevel) {
                case "Sedentary (little or no exercise)":
                    tdee = bmr * 1.2;
                    break;
                case "Lightly active (light exercise 1-3 days/week)":
                    tdee = bmr * 1.375;
                    break;
                case "Moderately active (moderate exercise 3-5 days/week)":
                    tdee = bmr * 1.55;
                    break;
                case "Very active (hard exercise 6-7 days/week)":
                    tdee = bmr * 1.725;
                    break;
                case "Super active (very hard exercise & physical job)":
                    tdee = bmr * 1.9;
                    break;
                default:
                    tdee = bmr * 1.2;
            }
            
            // Adjust calories based on goal
            double targetCalories;
            String goalDescription;
            switch (goal) {
                case "Lose weight":
                    targetCalories = tdee - 500; // 500 calorie deficit for ~1lb loss per week
                    goalDescription = "Weight Loss";
                    break;
                case "Gain weight":
                    targetCalories = tdee + 500; // 500 calorie surplus for ~1lb gain per week
                    goalDescription = "Weight Gain";
                    break;
                default:
                    targetCalories = tdee;
                    goalDescription = "Weight Maintenance";
            }
            
            // Calculate macronutrients
            double proteinGrams = weight * 1.8; // 1.8g per kg of body weight
            double fatGrams = (targetCalories * 0.25) / 9; // 25% of calories from fat
            double carbGrams = (targetCalories - ((proteinGrams * 4) + (fatGrams * 9))) / 4; // Remaining calories from carbs
            
            // Format for display
            DecimalFormat df = new DecimalFormat("#,###");
            DecimalFormat df1 = new DecimalFormat("#,###.0");
            
            // Format results
            StringBuilder results = new StringBuilder();
            results.append("NUTRITION RECOMMENDATIONS\n\n");
            results.append(String.format("Your BMR (Basal Metabolic Rate): %s calories/day\n", df.format(bmr)));
            results.append(String.format("Your TDEE (Total Daily Energy Expenditure): %s calories/day\n\n", df.format(tdee)));
            
            results.append(String.format("GOAL: %s\n", goalDescription));
            results.append(String.format("Daily Calorie Target: %s calories\n\n", df.format(targetCalories)));
            
            results.append("RECOMMENDED MACRONUTRIENT BREAKDOWN:\n");
            results.append(String.format("Protein: %s grams (%s calories, %s%%)\n", 
                    df.format(proteinGrams), df.format(proteinGrams * 4), df1.format((proteinGrams * 4 / targetCalories) * 100)));
            results.append(String.format("Fat: %s grams (%s calories, %s%%)\n", 
                    df.format(fatGrams), df.format(fatGrams * 9), df1.format((fatGrams * 9 / targetCalories) * 100)));
            results.append(String.format("Carbohydrates: %s grams (%s calories, %s%%)\n\n", 
                    df.format(carbGrams), df.format(carbGrams * 4), df1.format((carbGrams * 4 / targetCalories) * 100)));
            
            results.append("GENERAL NUTRITION TIPS:\n");
            results.append("• Drink at least 8 glasses (2 liters) of water daily\n");
            results.append("• Eat plenty of fruits and vegetables\n");
            results.append("• Choose whole grains over refined carbohydrates\n");
            results.append("• Include lean protein sources in each meal\n");
            results.append("• Limit processed foods and added sugars\n");
            results.append("• Consider timing your meals around workouts for optimal results\n\n");
            
            // Add specific recommendations based on goal
            results.append("SPECIFIC RECOMMENDATIONS FOR YOUR GOAL:\n");
            switch (goal) {
                case "Lose weight":
                    results.append("• Focus on high-volume, low-calorie foods to stay full\n");
                    results.append("• Prioritize protein to preserve muscle mass during weight loss\n");
                    results.append("• Consider intermittent fasting if it suits your lifestyle\n");
                    results.append("• Track your food intake to ensure you maintain a calorie deficit\n");
                    results.append("• Combine strength training with cardio for optimal fat loss\n");
                    break;
                case "Gain weight":
                    results.append("• Eat more frequently - aim for 5-6 meals per day\n");
                    results.append("• Include calorie-dense foods like nuts, avocados, and olive oil\n");
                    results.append("• Consume a protein/carb shake after workouts\n");
                    results.append("• Prioritize strength training to build muscle mass\n");
                    results.append("• Get adequate sleep to optimize muscle recovery and growth\n");
                    break;
                default: // Maintain weight
                    results.append("• Focus on nutrient-dense whole foods\n");
                    results.append("• Practice mindful eating and portion control\n");
                    results.append("• Balance your macronutrients based on your activity level\n");
                    results.append("• Adjust calorie intake on training vs. rest days\n");
                    results.append("• Regularly reassess your needs as fitness levels change\n");
            }
            
            nutritionResultsArea.setText(results.toString());
            nutritionResultsArea.setCaretPosition(0);
            
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, 
                "Please enter valid numeric values for height, weight, and age.", 
                "Input Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
}
