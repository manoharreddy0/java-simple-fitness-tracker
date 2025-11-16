// FitnessTracker.java
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class FitnessTracker extends JFrame {
    // Main panels
    private JPanel mainPanel;
    private JPanel workoutPanel;
    private JPanel nutritionPanel;
    
    // Workout components
    private JComboBox<String> workoutTypeComboBox;
    private JTextArea workoutDetailsArea;
    private JButton selectWorkoutButton;
    
    // Nutrition components
    private JTextField heightField, weightField, ageField;
    private JComboBox<String> genderComboBox;
    private JComboBox<String> activityLevelComboBox;
    private JComboBox<String> goalComboBox;
    private JButton calculateButton;
    private JTextArea nutritionResultsArea;
    
    // Constructor
    public FitnessTracker() {
        setTitle("Fitness Tracker");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        initializeComponents();
        layoutComponents();
        addEventListeners();
        
        setVisible(true);
    }
    
    private void initializeComponents() {
        mainPanel = new JPanel(new CardLayout());
        
        // Initialize workout panel components
        workoutPanel = new JPanel();
        workoutTypeComboBox = new JComboBox<>(new String[] {
                "Select Workout Type",
                "Strength Training",
                "Cardio",
                "Flexibility",
                "HIIT",
                "Weight Loss"
        });
        workoutDetailsArea = new JTextArea(15, 40);
        workoutDetailsArea.setEditable(false);
        workoutDetailsArea.setLineWrap(true);
        workoutDetailsArea.setWrapStyleWord(true);
        selectWorkoutButton = new JButton("Show Workout Plan");
        
        // Initialize nutrition panel components
        nutritionPanel = new JPanel();
        heightField = new JTextField(10);
        weightField = new JTextField(10);
        ageField = new JTextField(10);
        genderComboBox = new JComboBox<>(new String[] {"Male", "Female"});
        activityLevelComboBox = new JComboBox<>(new String[] {
                "Sedentary (little or no exercise)",
                "Lightly active (light exercise 1-3 days/week)",
                "Moderately active (moderate exercise 3-5 days/week)",
                "Very active (hard exercise 6-7 days/week)",
                "Super active (very hard exercise & physical job)"
        });
        goalComboBox = new JComboBox<>(new String[] {
                "Maintain weight",
                "Lose weight",
                "Gain weight"
        });
        calculateButton = new JButton("Calculate Nutrition Needs");
        nutritionResultsArea = new JTextArea(15, 40);
        nutritionResultsArea.setEditable(false);
        nutritionResultsArea.setLineWrap(true);
        nutritionResultsArea.setWrapStyleWord(true);
    }
    
    private void layoutComponents() {
        // Set up main navigation panel
        JPanel navigationPanel = new JPanel();
        JButton workoutNavButton = new JButton("Workout Plans");
        JButton nutritionNavButton = new JButton("Nutrition Calculator");
        
        navigationPanel.add(workoutNavButton);
        navigationPanel.add(nutritionNavButton);
        
        workoutNavButton.addActionListener(e -> {
            CardLayout cl = (CardLayout) mainPanel.getLayout();
            cl.show(mainPanel, "workout");
        });
        
        nutritionNavButton.addActionListener(e -> {
            CardLayout cl = (CardLayout) mainPanel.getLayout();
            cl.show(mainPanel, "nutrition");
        });
        
        // Layout workout panel
        workoutPanel.setLayout(new BorderLayout(10, 10));
        workoutPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JPanel workoutSelectionPanel = new JPanel();
        workoutSelectionPanel.add(new JLabel("Select Workout Type:"));
        workoutSelectionPanel.add(workoutTypeComboBox);
        workoutSelectionPanel.add(selectWorkoutButton);
        
        JScrollPane workoutScrollPane = new JScrollPane(workoutDetailsArea);
        workoutScrollPane.setBorder(BorderFactory.createTitledBorder("Workout Plan Details"));
        
        workoutPanel.add(workoutSelectionPanel, BorderLayout.NORTH);
        workoutPanel.add(workoutScrollPane, BorderLayout.CENTER);
        
        // Layout nutrition panel
        nutritionPanel.setLayout(new BorderLayout(10, 10));
        nutritionPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JPanel nutritionInputPanel = new JPanel(new GridLayout(7, 2, 10, 10));
        nutritionInputPanel.setBorder(BorderFactory.createTitledBorder("Personal Information"));
        
        nutritionInputPanel.add(new JLabel("Height (cm):"));
        nutritionInputPanel.add(heightField);
        nutritionInputPanel.add(new JLabel("Weight (kg):"));
        nutritionInputPanel.add(weightField);
        nutritionInputPanel.add(new JLabel("Age:"));
        nutritionInputPanel.add(ageField);
        nutritionInputPanel.add(new JLabel("Gender:"));
        nutritionInputPanel.add(genderComboBox);
        nutritionInputPanel.add(new JLabel("Activity Level:"));
        nutritionInputPanel.add(activityLevelComboBox);
        nutritionInputPanel.add(new JLabel("Goal:"));
        nutritionInputPanel.add(goalComboBox);
        nutritionInputPanel.add(new JLabel(""));
        nutritionInputPanel.add(calculateButton);
        
        JScrollPane nutritionScrollPane = new JScrollPane(nutritionResultsArea);
        nutritionScrollPane.setBorder(BorderFactory.createTitledBorder("Nutrition Recommendations"));
        
        nutritionPanel.add(nutritionInputPanel, BorderLayout.NORTH);
        nutritionPanel.add(nutritionScrollPane, BorderLayout.CENTER);
        
        // Add panels to main panel with card layout
        mainPanel.add(workoutPanel, "workout");
        mainPanel.add(nutritionPanel, "nutrition");
        
        // Set up main content panel with navigation and main panel
        JPanel contentPanel = new JPanel(new BorderLayout());
        contentPanel.add(navigationPanel, BorderLayout.NORTH);
        contentPanel.add(mainPanel, BorderLayout.CENTER);
        
        // Add content panel to frame
        add(contentPanel);
        
        // Show workout panel by default
        CardLayout cl = (CardLayout) mainPanel.getLayout();
        cl.show(mainPanel, "workout");
    }
    
    private void addEventListeners() {
        selectWorkoutButton.addActionListener(e -> showWorkoutPlan());
        calculateButton.addActionListener(e -> calculateNutrition());
    }
    
    private void showWorkoutPlan() {
        String selectedWorkout = (String) workoutTypeComboBox.getSelectedItem();
        
        if (selectedWorkout.equals("Select Workout Type")) {
            JOptionPane.showMessageDialog(this, 
                "Please select a workout type.", 
                "Selection Required", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        StringBuilder workoutPlan = new StringBuilder();
        
        switch (selectedWorkout) {
            case "Strength Training":
                workoutPlan.append("STRENGTH TRAINING PLAN\n\n");
                workoutPlan.append("Day 1: Upper Body Focus\n");
                workoutPlan.append("• Bench Press: 3 sets of 8-12 reps\n");
                workoutPlan.append("• Dumbbell Rows: 3 sets of 10 reps per arm\n");
                workoutPlan.append("• Overhead Press: 3 sets of 8-10 reps\n");
                workoutPlan.append("• Pull-ups/Assisted Pull-ups: 3 sets of 8-10 reps\n");
                workoutPlan.append("• Tricep Dips: 3 sets of 10-12 reps\n");
                workoutPlan.append("• Bicep Curls: 3 sets of 12 reps\n\n");
                
                workoutPlan.append("Day 2: Lower Body Focus\n");
                workoutPlan.append("• Squats: 4 sets of 8-12 reps\n");
                workoutPlan.append("• Deadlifts: 3 sets of 8-10 reps\n");
                workoutPlan.append("• Lunges: 3 sets of 10 reps per leg\n");
                workoutPlan.append("• Leg Press: 3 sets of 12 reps\n");
                workoutPlan.append("• Calf Raises: 4 sets of 15 reps\n\n");
                
                workoutPlan.append("Day 3: Rest or Light Activity\n\n");
                
                workoutPlan.append("Day 4: Full Body Workout\n");
                workoutPlan.append("• Push-ups: 3 sets of 10-15 reps\n");
                workoutPlan.append("• Barbell Rows: 3 sets of 10 reps\n");
                workoutPlan.append("• Shoulder Press: 3 sets of 10 reps\n");
                workoutPlan.append("• Goblet Squats: 3 sets of 12 reps\n");
                workoutPlan.append("• Romanian Deadlifts: 3 sets of 10 reps\n");
                workoutPlan.append("• Plank: 3 sets, hold for 30-60 seconds\n\n");
                
                workoutPlan.append("Day 5: Core and Functional Training\n");
                workoutPlan.append("• Hanging Leg Raises: 3 sets of 10-12 reps\n");
                workoutPlan.append("• Russian Twists: 3 sets of 20 reps\n");
                workoutPlan.append("• Mountain Climbers: 3 sets of 20 reps\n");
                workoutPlan.append("• Kettlebell Swings: 3 sets of 15 reps\n");
                workoutPlan.append("• Medicine Ball Slams: 3 sets of 12 reps\n");
                break;
                
            case "Cardio":
                workoutPlan.append("CARDIO TRAINING PLAN\n\n");
                workoutPlan.append("Day 1: Steady-State Cardio\n");
                workoutPlan.append("• 5 min warm-up walk or light jog\n");
                workoutPlan.append("• 30-45 min jogging, cycling, or swimming at moderate intensity (65-75% max heart rate)\n");
                workoutPlan.append("• 5 min cool down\n\n");
                
                workoutPlan.append("Day 2: Interval Training\n");
                workoutPlan.append("• 5 min warm-up\n");
                workoutPlan.append("• 20 min interval training: 1 min high intensity (85-90% max effort), 2 min recovery\n");
                workoutPlan.append("• 5 min cool down\n\n");
                
                workoutPlan.append("Day 3: Active Recovery\n");
                workoutPlan.append("• 30-45 min walking, light cycling, or swimming\n");
                workoutPlan.append("• Light stretching\n\n");
                
                workoutPlan.append("Day 4: Hill or Stair Training\n");
                workoutPlan.append("• 5 min warm-up\n");
                workoutPlan.append("• 20-30 min hill repeats or stair climbing\n");
                workoutPlan.append("• 5 min cool down\n\n");
                
                workoutPlan.append("Day 5: Mixed Cardio Circuit\n");
                workoutPlan.append("• 5 min warm-up\n");
                workoutPlan.append("• 5 min jumping jacks\n");
                workoutPlan.append("• 5 min jump rope\n");
                workoutPlan.append("• 5 min high knees\n");
                workoutPlan.append("• 5 min burpees (pace yourself)\n");
                workoutPlan.append("• 5 min mountain climbers\n");
                workoutPlan.append("• 5 min cool down with stretching\n\n");
                
                workoutPlan.append("Day 6: Long Duration Steady State\n");
                workoutPlan.append("• 60+ min of hiking, cycling, jogging, or swimming at moderate pace\n\n");
                
                workoutPlan.append("Day 7: Rest day");
                break;
                
            case "Flexibility":
                workoutPlan.append("FLEXIBILITY TRAINING PLAN\n\n");
                workoutPlan.append("Day 1: Full Body Stretching Routine\n");
                workoutPlan.append("• Neck Rolls: 10 rotations each direction\n");
                workoutPlan.append("• Shoulder Circles: 10 rotations each direction\n");
                workoutPlan.append("• Cat-Cow Stretch: 10 repetitions\n");
                workoutPlan.append("• Seated Forward Bend: Hold for 30 seconds, 3 sets\n");
                workoutPlan.append("• Butterfly Stretch: Hold for 30 seconds, 3 sets\n");
                workoutPlan.append("• Pigeon Pose: Hold for 45 seconds each side, 2 sets\n");
                workoutPlan.append("• Cobra Stretch: Hold for 30 seconds, 3 sets\n");
                workoutPlan.append("• Child's Pose: Hold for 60 seconds\n\n");
                
                workoutPlan.append("Day 2: Yoga Flow\n");
                workoutPlan.append("• 30-45 minute beginner or intermediate yoga session\n");
                workoutPlan.append("• Focus on sun salutations and warrior poses\n\n");
                
                workoutPlan.append("Day 3: Lower Body Flexibility\n");
                workoutPlan.append("• Standing Quadriceps Stretch: 30 seconds per leg, 3 sets\n");
                workoutPlan.append("• Hamstring Stretch: 30 seconds per leg, 3 sets\n");
                workoutPlan.append("• Calf Stretch: 30 seconds per leg, 3 sets\n");
                workoutPlan.append("• Adductor (Inner Thigh) Stretch: 30 seconds, 3 sets\n");
                workoutPlan.append("• Hip Flexor Stretch: 30 seconds per side, 3 sets\n");
                workoutPlan.append("• Glute Stretch: 30 seconds per side, 3 sets\n\n");
                
                workoutPlan.append("Day 4: Upper Body Flexibility\n");
                workoutPlan.append("• Chest Stretch: 30 seconds, 3 sets\n");
                workoutPlan.append("• Shoulder Stretch: 30 seconds per arm, 3 sets\n");
                workoutPlan.append("• Triceps Stretch: 30 seconds per arm, 3 sets\n");
                workoutPlan.append("• Wrist and Finger Stretches: 30 seconds, 3 sets\n");
                workoutPlan.append("• Upper Back Stretch: 30 seconds, 3 sets\n");
                workoutPlan.append("• Neck Stretches: 20 seconds per direction\n\n");
                
                workoutPlan.append("Day 5: Dynamic Flexibility\n");
                workoutPlan.append("• Arm Circles: 20 rotations each direction\n");
                workoutPlan.append("• Hip Circles: 15 rotations each direction\n");
                workoutPlan.append("• Walking Lunges: 10 per leg\n");
                workoutPlan.append("• Leg Swings: 15 per leg (forward-back and side-to-side)\n");
                workoutPlan.append("• Torso Twists: 15 per side\n");
                workoutPlan.append("• Dynamic Hamstring Stretch: 10 per leg\n\n");
                
                workoutPlan.append("Day 6: Gentle Flow or Yin Yoga\n");
                workoutPlan.append("• 30-45 minutes of slower-paced yoga\n");
                workoutPlan.append("• Focus on holding poses for longer periods\n\n");
                
                workoutPlan.append("Day 7: Active Recovery or Rest");
                break;
                
            case "HIIT":
                workoutPlan.append("HIGH-INTENSITY INTERVAL TRAINING (HIIT) PLAN\n\n");
                workoutPlan.append("Day 1: Full Body HIIT\n");
                workoutPlan.append("• Warm-up: 5 minutes of light cardio\n");
                workoutPlan.append("• Circuit (4 rounds, 40 seconds work/20 seconds rest):\n");
                workoutPlan.append("  - Burpees\n");
                workoutPlan.append("  - Mountain Climbers\n");
                workoutPlan.append("  - Jump Squats\n");
                workoutPlan.append("  - Push-ups\n");
                workoutPlan.append("  - High Knees\n");
                workoutPlan.append("• Cool down: 5 minutes stretching\n\n");
                
                workoutPlan.append("Day 2: Lower Body HIIT\n");
                workoutPlan.append("• Warm-up: 5 minutes of light cardio\n");
                workoutPlan.append("• Circuit (4 rounds, 40 seconds work/20 seconds rest):\n");
                workoutPlan.append("  - Jump Lunges\n");
                workoutPlan.append("  - Squat Jumps\n");
                workoutPlan.append("  - Glute Bridges\n");
                workoutPlan.append("  - Wall Sit\n");
                workoutPlan.append("  - Calf Raises\n");
                workoutPlan.append("• Cool down: 5 minutes stretching\n\n");
                
                workoutPlan.append("Day 3: Rest or Light Activity\n\n");
                
                workoutPlan.append("Day 4: Upper Body and Core HIIT\n");
                workoutPlan.append("• Warm-up: 5 minutes of light cardio\n");
                workoutPlan.append("• Circuit (4 rounds, 40 seconds work/20 seconds rest):\n");
                workoutPlan.append("  - Push-ups\n");
                workoutPlan.append("  - Tricep Dips\n");
                workoutPlan.append("  - Mountain Climbers\n");
                workoutPlan.append("  - Russian Twists\n");
                workoutPlan.append("  - Plank\n");
                workoutPlan.append("• Cool down: 5 minutes stretching\n\n");
                
                workoutPlan.append("Day 5: Tabata HIIT (20 seconds work/10 seconds rest, 8 rounds per exercise)\n");
                workoutPlan.append("• Warm-up: 5 minutes of light cardio\n");
                workoutPlan.append("• Jumping Jacks (8 rounds)\n");
                workoutPlan.append("• Rest 1 minute\n");
                workoutPlan.append("• Bodyweight Squats (8 rounds)\n");
                workoutPlan.append("• Rest 1 minute\n");
                workoutPlan.append("• Mountain Climbers (8 rounds)\n");
                workoutPlan.append("• Rest 1 minute\n");
                workoutPlan.append("• High Knees (8 rounds)\n");
                workoutPlan.append("• Cool down: 5 minutes stretching\n\n");
                
                workoutPlan.append("Day 6: Cardio HIIT\n");
                workoutPlan.append("• Warm-up: 5 minutes of light cardio\n");
                workoutPlan.append("• Sprint intervals: 30 seconds sprint, 90 seconds walk recovery (10 rounds)\n");
                workoutPlan.append("• Cool down: 5 minutes stretching\n\n");
                
                workoutPlan.append("Day 7: Rest Day");
                break;
                
            case "Weight Loss":
                workoutPlan.append("WEIGHT LOSS WORKOUT PLAN\n\n");
                workoutPlan.append("Day 1: Cardio + HIIT\n");
                workoutPlan.append("• Warm-up: 5 minutes light cardio\n");
                workoutPlan.append("• 20 minutes steady-state cardio (65-75% max heart rate)\n");
                workoutPlan.append("• HIIT Circuit (3 rounds, 40 seconds work/20 seconds rest):\n");
                workoutPlan.append("  - Jumping Jacks\n");
                workoutPlan.append("  - Mountain Climbers\n");
                workoutPlan.append("  - Burpees\n");
                workoutPlan.append("  - High Knees\n");
                workoutPlan.append("• Cool down: 5 minutes stretching\n\n");
                
                workoutPlan.append("Day 2: Full Body Strength Training\n");
                workoutPlan.append("• Warm-up: 5 minutes light cardio\n");
                workoutPlan.append("• Circuit (3 rounds, 12-15 reps each):\n");
                workoutPlan.append("  - Squats\n");
                workoutPlan.append("  - Push-ups (modified if needed)\n");
                workoutPlan.append("  - Dumbbell Rows\n");
                workoutPlan.append("  - Lunges\n");
                workoutPlan.append("  - Shoulder Press\n");
                workoutPlan.append("• Core Circuit (3 rounds):\n");
                workoutPlan.append("  - Plank: 30 seconds\n");
                workoutPlan.append("  - Bicycle Crunches: 20 reps\n");
                workoutPlan.append("  - Russian Twists: 20 reps\n");
                workoutPlan.append("• Cool down: 5 minutes stretching\n\n");
                
                workoutPlan.append("Day 3: Active Recovery\n");
                workoutPlan.append("• 30-45 minutes of walking, swimming, or light cycling\n");
                workoutPlan.append("• Full body stretching routine\n\n");
                
                workoutPlan.append("Day 4: Cardio Intervals\n");
                workoutPlan.append("• Warm-up: 5 minutes light cardio\n");
                workoutPlan.append("• Interval Training (20 minutes):\n");
                workoutPlan.append("  - 1 minute high intensity (85-90% effort)\n");
                workoutPlan.append("  - 2 minutes moderate intensity (60-70% effort)\n");
                workoutPlan.append("• Cool down: 5 minutes walking and stretching\n\n");
                
                workoutPlan.append("Day 5: Circuit Training\n");
                workoutPlan.append("• Warm-up: 5 minutes light cardio\n");
                workoutPlan.append("• Full Body Circuit (4 rounds, minimal rest between exercises, 1 min rest between rounds):\n");
                workoutPlan.append("  - Jump Squats: 15 reps\n");
                workoutPlan.append("  - Push-ups: 10-15 reps\n");
                workoutPlan.append("  - Walking Lunges: 20 steps total\n");
                workoutPlan.append("  - Dumbbell Rows: 12 reps per arm\n");
                workoutPlan.append("  - Plank to Push-up: 10 reps\n");
                workoutPlan.append("  - Mountain Climbers: 30 seconds\n");
                workoutPlan.append("• Cool down: 5 minutes stretching\n\n");
                
                workoutPlan.append("Day 6: Long Duration Cardio\n");
                workoutPlan.append("• 45-60 minutes of moderate-intensity cardio (hiking, jogging, cycling, swimming)\n");
                workoutPlan.append("• Keep heart rate at 65-75% of maximum\n\n");
                
                workoutPlan.append("Day 7: Rest Day or Light Yoga");
                break;
        }
        
        workoutDetailsArea.setText(workoutPlan.toString());
        workoutDetailsArea.setCaretPosition(0);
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
            
            // Format results
            StringBuilder results = new StringBuilder();
            results.append("NUTRITION RECOMMENDATIONS\n\n");
            results.append(String.format("Your BMR (Basal Metabolic Rate): %.0f calories/day\n", bmr));
            results.append(String.format("Your TDEE (Total Daily Energy Expenditure): %.0f calories/day\n\n", tdee));
            
            results.append(String.format("GOAL: %s\n", goalDescription));
            results.append(String.format("Daily Calorie Target: %.0f calories\n\n", targetCalories));
            
            results.append("RECOMMENDED MACRONUTRIENT BREAKDOWN:\n");
            results.append(String.format("Protein: %.0f grams (%.0f calories, %.0f%%)\n", 
                    proteinGrams, proteinGrams * 4, (proteinGrams * 4 / targetCalories) * 100));
            results.append(String.format("Fat: %.0f grams (%.0f calories, %.0f%%)\n", 
                    fatGrams, fatGrams * 9, (fatGrams * 9 / targetCalories) * 100));
            results.append(String.format("Carbohydrates: %.0f grams (%.0f calories, %.0f%%)\n\n", 
                    carbGrams, carbGrams * 4, (carbGrams * 4 / targetCalories) * 100));
            
            results.append("GENERAL NUTRITION TIPS:\n");
            results.append("• Drink at least 8 glasses (2 liters) of water daily\n");
            results.append("• Eat plenty of fruits and vegetables\n");
            results.append("• Choose whole grains over refined carbohydrates\n");
            results.append("• Include lean protein sources in each meal\n");
            results.append("• Limit processed foods and added sugars\n");
            results.append("• Consider timing your meals around workouts for optimal results\n");
            
            nutritionResultsArea.setText(results.toString());
            nutritionResultsArea.setCaretPosition(0);
            
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, 
                "Please enter valid numeric values for height, weight, and age.", 
                "Input Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public static void main(String[] args) {
        try {
            // Set system look and feel
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        SwingUtilities.invokeLater(() -> new FitnessTracker());
    }
}