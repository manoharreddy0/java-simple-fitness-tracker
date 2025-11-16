import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

/**
 * WorkoutPanel class to handle the workout section of the Fitness Tracker
 * Contains different workout plans and details
 */
public class WorkoutPanel extends JPanel {
    // Workout components
    private JComboBox<String> workoutTypeComboBox;
    private JTextArea workoutDetailsArea;
    private JButton selectWorkoutButton;
    
    // Workout plans data
    private Map<String, String> workoutPlans;
    
    // Constructor
    public WorkoutPanel() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));
        setBackground(MainApp.DARK_BG);
        setPreferredSize(new Dimension(800, 400));
        
        initializeComponents();
        layoutComponents();
        initializeWorkoutPlans();
        addEventListeners();
    }
    
    private void initializeComponents() {
        // Initialize workout panel components
        workoutTypeComboBox = new JComboBox<>(new String[] {
                "Select Workout Type",
                "Strength Training",
                "Cardio",
                "Flexibility",
                "HIIT",
                "Weight Loss"
        });
        workoutTypeComboBox.setBackground(MainApp.DARKER_BG);
        workoutTypeComboBox.setForeground(MainApp.TEXT_COLOR);
        workoutTypeComboBox.setFont(new Font("Arial", Font.PLAIN, 14));
        
        workoutDetailsArea = new JTextArea(20, 40);
        workoutDetailsArea.setEditable(false);
        workoutDetailsArea.setLineWrap(true);
        workoutDetailsArea.setWrapStyleWord(true);
        workoutDetailsArea.setBackground(MainApp.DARKER_BG);
        workoutDetailsArea.setForeground(MainApp.TEXT_COLOR);
        workoutDetailsArea.setFont(new Font("Arial", Font.PLAIN, 14));
        workoutDetailsArea.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        selectWorkoutButton = new JButton("Show Workout Plan");
        selectWorkoutButton.setFont(new Font("Arial", Font.BOLD, 14));
        selectWorkoutButton.setBackground(Color.BLACK);  // Black background
        selectWorkoutButton.setForeground(Color.WHITE);  // White text for contrast
        selectWorkoutButton.setFocusPainted(false);
        selectWorkoutButton.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(100, 100, 100), 2),  // Gray border
            BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        
        // Add hover effect
        selectWorkoutButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                selectWorkoutButton.setBackground(new Color(40, 40, 40));  // Dark gray on hover
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                selectWorkoutButton.setBackground(Color.BLACK);  // Back to black
            }
        });
        
        // Initialize workout plans map
        workoutPlans = new HashMap<>();
    }
    
    private void layoutComponents() {
        // Layout workout panel
        JPanel workoutSelectionPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        workoutSelectionPanel.setBackground(MainApp.DARK_BG);
        workoutSelectionPanel.setBorder(BorderFactory.createEmptyBorder(5, 0, 10, 0));
        
        JLabel selectLabel = new JLabel("Select Workout Type:");
        selectLabel.setForeground(MainApp.TEXT_COLOR);
        selectLabel.setFont(new Font("Arial", Font.BOLD, 14));
        
        workoutSelectionPanel.add(selectLabel);
        workoutSelectionPanel.add(workoutTypeComboBox);
        workoutSelectionPanel.add(selectWorkoutButton);
        
        JScrollPane workoutScrollPane = new JScrollPane(workoutDetailsArea);
        workoutScrollPane.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(MainApp.ACCENT_COLOR, 1),
            "Workout Plan Details",
            TitledBorder.CENTER,
            TitledBorder.TOP,
            new Font("Arial", Font.BOLD, 14),
            MainApp.ACCENT_COLOR
        ));
        
        JScrollBar verticalScrollBar = workoutScrollPane.getVerticalScrollBar();
        verticalScrollBar.setBackground(MainApp.DARKER_BG);
        verticalScrollBar.setForeground(MainApp.ACCENT_COLOR);
        
        add(workoutSelectionPanel, BorderLayout.NORTH);
        add(workoutScrollPane, BorderLayout.CENTER);
    }
    
    private void addEventListeners() {
        selectWorkoutButton.addActionListener(e -> showWorkoutPlan());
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
        
        String workoutPlan = workoutPlans.get(selectedWorkout);
        workoutDetailsArea.setText(workoutPlan);
        workoutDetailsArea.setCaretPosition(0);
    }
    
    private void initializeWorkoutPlans() {
        // Strength Training Plan
        StringBuilder strengthPlan = new StringBuilder();
        strengthPlan.append("STRENGTH TRAINING PLAN\n\n");
        strengthPlan.append("Day 1: Upper Body Focus\n");
        strengthPlan.append("• Bench Press: 3 sets of 8-12 reps\n");
        strengthPlan.append("• Dumbbell Rows: 3 sets of 10 reps per arm\n");
        strengthPlan.append("• Overhead Press: 3 sets of 8-10 reps\n");
        strengthPlan.append("• Pull-ups/Assisted Pull-ups: 3 sets of 8-10 reps\n");
        strengthPlan.append("• Tricep Dips: 3 sets of 10-12 reps\n");
        strengthPlan.append("• Bicep Curls: 3 sets of 12 reps\n\n");
        
        strengthPlan.append("Day 2: Lower Body Focus\n");
        strengthPlan.append("• Squats: 4 sets of 8-12 reps\n");
        strengthPlan.append("• Deadlifts: 3 sets of 8-10 reps\n");
        strengthPlan.append("• Lunges: 3 sets of 10 reps per leg\n");
        strengthPlan.append("• Leg Press: 3 sets of 12 reps\n");
        strengthPlan.append("• Calf Raises: 4 sets of 15 reps\n\n");
        
        strengthPlan.append("Day 3: Rest or Light Activity\n\n");
        
        strengthPlan.append("Day 4: Full Body Workout\n");
        strengthPlan.append("• Push-ups: 3 sets of 10-15 reps\n");
        strengthPlan.append("• Barbell Rows: 3 sets of 10 reps\n");
        strengthPlan.append("• Shoulder Press: 3 sets of 10 reps\n");
        strengthPlan.append("• Goblet Squats: 3 sets of 12 reps\n");
        strengthPlan.append("• Romanian Deadlifts: 3 sets of 10 reps\n");
        strengthPlan.append("• Plank: 3 sets, hold for 30-60 seconds\n\n");
        
        strengthPlan.append("Day 5: Core and Functional Training\n");
        strengthPlan.append("• Hanging Leg Raises: 3 sets of 10-12 reps\n");
        strengthPlan.append("• Russian Twists: 3 sets of 20 reps\n");
        strengthPlan.append("• Mountain Climbers: 3 sets of 20 reps\n");
        strengthPlan.append("• Kettlebell Swings: 3 sets of 15 reps\n");
        strengthPlan.append("• Medicine Ball Slams: 3 sets of 12 reps\n");
        
        workoutPlans.put("Strength Training", strengthPlan.toString());
        
        // Cardio Training Plan
        StringBuilder cardioPlan = new StringBuilder();
        cardioPlan.append("CARDIO TRAINING PLAN\n\n");
        cardioPlan.append("Day 1: Steady-State Cardio\n");
        cardioPlan.append("• 5 min warm-up walk or light jog\n");
        cardioPlan.append("• 30-45 min jogging, cycling, or swimming at moderate intensity (65-75% max heart rate)\n");
        cardioPlan.append("• 5 min cool down\n\n");
        
        cardioPlan.append("Day 2: Interval Training\n");
        cardioPlan.append("• 5 min warm-up\n");
        cardioPlan.append("• 20 min interval training: 1 min high intensity (85-90% max effort), 2 min recovery\n");
        cardioPlan.append("• 5 min cool down\n\n");
        
        cardioPlan.append("Day 3: Active Recovery\n");
        cardioPlan.append("• 30-45 min walking, light cycling, or swimming\n");
        cardioPlan.append("• Light stretching\n\n");
        
        cardioPlan.append("Day 4: Hill or Stair Training\n");
        cardioPlan.append("• 5 min warm-up\n");
        cardioPlan.append("• 20-30 min hill repeats or stair climbing\n");
        cardioPlan.append("• 5 min cool down\n\n");
        
        cardioPlan.append("Day 5: Mixed Cardio Circuit\n");
        cardioPlan.append("• 5 min warm-up\n");
        cardioPlan.append("• 5 min jumping jacks\n");
        cardioPlan.append("• 5 min jump rope\n");
        cardioPlan.append("• 5 min high knees\n");
        cardioPlan.append("• 5 min burpees (pace yourself)\n");
        cardioPlan.append("• 5 min mountain climbers\n");
        cardioPlan.append("• 5 min cool down with stretching\n\n");
        
        cardioPlan.append("Day 6: Long Duration Steady State\n");
        cardioPlan.append("• 60+ min of hiking, cycling, jogging, or swimming at moderate pace\n\n");
        
        cardioPlan.append("Day 7: Rest day");
        
        workoutPlans.put("Cardio", cardioPlan.toString());
        
        // Flexibility Training Plan
        StringBuilder flexibilityPlan = new StringBuilder();
        flexibilityPlan.append("FLEXIBILITY TRAINING PLAN\n\n");
        flexibilityPlan.append("Day 1: Full Body Stretching Routine\n");
        flexibilityPlan.append("• Neck Rolls: 10 rotations each direction\n");
        flexibilityPlan.append("• Shoulder Circles: 10 rotations each direction\n");
        flexibilityPlan.append("• Cat-Cow Stretch: 10 repetitions\n");
        flexibilityPlan.append("• Seated Forward Bend: Hold for 30 seconds, 3 sets\n");
        flexibilityPlan.append("• Butterfly Stretch: Hold for 30 seconds, 3 sets\n");
        flexibilityPlan.append("• Pigeon Pose: Hold for 45 seconds each side, 2 sets\n");
        flexibilityPlan.append("• Cobra Stretch: Hold for 30 seconds, 3 sets\n");
        flexibilityPlan.append("• Child's Pose: Hold for 60 seconds\n\n");
        
        flexibilityPlan.append("Day 2: Yoga Flow\n");
        flexibilityPlan.append("• 30-45 minute beginner or intermediate yoga session\n");
        flexibilityPlan.append("• Focus on sun salutations and warrior poses\n\n");
        
        flexibilityPlan.append("Day 3: Lower Body Flexibility\n");
        flexibilityPlan.append("• Standing Quadriceps Stretch: 30 seconds per leg, 3 sets\n");
        flexibilityPlan.append("• Hamstring Stretch: 30 seconds per leg, 3 sets\n");
        flexibilityPlan.append("• Calf Stretch: 30 seconds per leg, 3 sets\n");
        flexibilityPlan.append("• Adductor (Inner Thigh) Stretch: 30 seconds, 3 sets\n");
        flexibilityPlan.append("• Hip Flexor Stretch: 30 seconds per side, 3 sets\n");
        flexibilityPlan.append("• Glute Stretch: 30 seconds per side, 3 sets\n\n");
        
        flexibilityPlan.append("Day 4: Upper Body Flexibility\n");
        flexibilityPlan.append("• Chest Stretch: 30 seconds, 3 sets\n");
        flexibilityPlan.append("• Shoulder Stretch: 30 seconds per arm, 3 sets\n");
        flexibilityPlan.append("• Triceps Stretch: 30 seconds per arm, 3 sets\n");
        flexibilityPlan.append("• Wrist and Finger Stretches: 30 seconds, 3 sets\n");
        flexibilityPlan.append("• Upper Back Stretch: 30 seconds, 3 sets\n");
        flexibilityPlan.append("• Neck Stretches: 20 seconds per direction\n\n");
        
        flexibilityPlan.append("Day 5: Dynamic Flexibility\n");
        flexibilityPlan.append("• Arm Circles: 20 rotations each direction\n");
        flexibilityPlan.append("• Hip Circles: 15 rotations each direction\n");
        flexibilityPlan.append("• Walking Lunges: 10 per leg\n");
        flexibilityPlan.append("• Leg Swings: 15 per leg (forward-back and side-to-side)\n");
        flexibilityPlan.append("• Torso Twists: 15 per side\n");
        flexibilityPlan.append("• Dynamic Hamstring Stretch: 10 per leg\n\n");
        
        flexibilityPlan.append("Day 6: Gentle Flow or Yin Yoga\n");
        flexibilityPlan.append("• 30-45 minutes of slower-paced yoga\n");
        flexibilityPlan.append("• Focus on holding poses for longer periods\n\n");
        
        flexibilityPlan.append("Day 7: Active Recovery or Rest");
        
        workoutPlans.put("Flexibility", flexibilityPlan.toString());
        
        // HIIT Training Plan
        StringBuilder hiitPlan = new StringBuilder();
        hiitPlan.append("HIGH-INTENSITY INTERVAL TRAINING (HIIT) PLAN\n\n");
        hiitPlan.append("Day 1: Full Body HIIT\n");
        hiitPlan.append("• Warm-up: 5 minutes of light cardio\n");
        hiitPlan.append("• Circuit (4 rounds, 40 seconds work/20 seconds rest):\n");
        hiitPlan.append("  - Burpees\n");
        hiitPlan.append("  - Mountain Climbers\n");
        hiitPlan.append("  - Jump Squats\n");
        hiitPlan.append("  - Push-ups\n");
        hiitPlan.append("  - High Knees\n");
        hiitPlan.append("• Cool down: 5 minutes stretching\n\n");
        
        hiitPlan.append("Day 2: Lower Body HIIT\n");
        hiitPlan.append("• Warm-up: 5 minutes of light cardio\n");
        hiitPlan.append("• Circuit (4 rounds, 40 seconds work/20 seconds rest):\n");
        hiitPlan.append("  - Jump Lunges\n");
        hiitPlan.append("  - Squat Jumps\n");
        hiitPlan.append("  - Glute Bridges\n");
        hiitPlan.append("  - Wall Sit\n");
        hiitPlan.append("  - Calf Raises\n");
        hiitPlan.append("• Cool down: 5 minutes stretching\n\n");
        
        hiitPlan.append("Day 3: Rest or Light Activity\n\n");
        
        hiitPlan.append("Day 4: Upper Body and Core HIIT\n");
        hiitPlan.append("• Warm-up: 5 minutes of light cardio\n");
        hiitPlan.append("• Circuit (4 rounds, 40 seconds work/20 seconds rest):\n");
        hiitPlan.append("  - Push-ups\n");
        hiitPlan.append("  - Tricep Dips\n");
        hiitPlan.append("  - Mountain Climbers\n");
        hiitPlan.append("  - Russian Twists\n");
        hiitPlan.append("  - Plank\n");
        hiitPlan.append("• Cool down: 5 minutes stretching\n\n");
        
        hiitPlan.append("Day 5: Tabata HIIT (20 seconds work/10 seconds rest, 8 rounds per exercise)\n");
        hiitPlan.append("• Warm-up: 5 minutes of light cardio\n");
        hiitPlan.append("• Jumping Jacks (8 rounds)\n");
        hiitPlan.append("• Rest 1 minute\n");
        hiitPlan.append("• Bodyweight Squats (8 rounds)\n");
        hiitPlan.append("• Rest 1 minute\n");
        hiitPlan.append("• Mountain Climbers (8 rounds)\n");
        hiitPlan.append("• Rest 1 minute\n");
        hiitPlan.append("• High Knees (8 rounds)\n");
        hiitPlan.append("• Cool down: 5 minutes stretching\n\n");
        
        hiitPlan.append("Day 6: Cardio HIIT\n");
        hiitPlan.append("• Warm-up: 5 minutes of light cardio\n");
        hiitPlan.append("• Sprint intervals: 30 seconds sprint, 90 seconds walk recovery (10 rounds)\n");
        hiitPlan.append("• Cool down: 5 minutes stretching\n\n");
        
        hiitPlan.append("Day 7: Rest Day");
        
        workoutPlans.put("HIIT", hiitPlan.toString());
        
        // Weight Loss Plan
        StringBuilder weightLossPlan = new StringBuilder();
        weightLossPlan.append("WEIGHT LOSS WORKOUT PLAN\n\n");
        weightLossPlan.append("Day 1: Cardio + HIIT\n");
        weightLossPlan.append("• Warm-up: 5 minutes light cardio\n");
        weightLossPlan.append("• 20 minutes steady-state cardio (65-75% max heart rate)\n");
        weightLossPlan.append("• HIIT Circuit (3 rounds, 40 seconds work/20 seconds rest):\n");
        weightLossPlan.append("  - Jumping Jacks\n");
        weightLossPlan.append("  - Mountain Climbers\n");
        weightLossPlan.append("  - Burpees\n");
        weightLossPlan.append("  - High Knees\n");
        weightLossPlan.append("• Cool down: 5 minutes stretching\n\n");
        
        weightLossPlan.append("Day 2: Full Body Strength Training\n");
        weightLossPlan.append("• Warm-up: 5 minutes light cardio\n");
        weightLossPlan.append("• Circuit (3 rounds, 12-15 reps each):\n");
        weightLossPlan.append("  - Squats\n");
        weightLossPlan.append("  - Push-ups (modified if needed)\n");
        weightLossPlan.append("  - Dumbbell Rows\n");
        weightLossPlan.append("  - Lunges\n");
        weightLossPlan.append("  - Shoulder Press\n");
        weightLossPlan.append("• Core Circuit (3 rounds):\n");
        weightLossPlan.append("  - Plank: 30 seconds\n");
        weightLossPlan.append("  - Bicycle Crunches: 20 reps\n");
        weightLossPlan.append("  - Russian Twists: 20 reps\n");
        weightLossPlan.append("• Cool down: 5 minutes stretching\n\n");
        
        weightLossPlan.append("Day 3: Active Recovery\n");
        weightLossPlan.append("• 30-45 minutes of walking, swimming, or light cycling\n");
        weightLossPlan.append("• Full body stretching routine\n\n");
        
        weightLossPlan.append("Day 4: Cardio Intervals\n");
        weightLossPlan.append("• Warm-up: 5 minutes light cardio\n");
        weightLossPlan.append("• Interval Training (20 minutes):\n");
        weightLossPlan.append("  - 1 minute high intensity (85-90% effort)\n");
        weightLossPlan.append("  - 2 minutes moderate intensity (60-70% effort)\n");
        weightLossPlan.append("• Cool down: 5 minutes walking and stretching\n\n");
        
        weightLossPlan.append("Day 5: Circuit Training\n");
        weightLossPlan.append("• Warm-up: 5 minutes light cardio\n");
        weightLossPlan.append("• Full Body Circuit (4 rounds, minimal rest between exercises, 1 min rest between rounds):\n");
        weightLossPlan.append("  - Jump Squats: 15 reps\n");
        weightLossPlan.append("  - Push-ups: 10-15 reps\n");
        weightLossPlan.append("  - Walking Lunges: 20 steps total\n");
        weightLossPlan.append("  - Dumbbell Rows: 12 reps per arm\n");
        weightLossPlan.append("  - Plank to Push-up: 10 reps\n");
        weightLossPlan.append("  - Mountain Climbers: 30 seconds\n");
        weightLossPlan.append("• Cool down: 5 minutes stretching\n\n");
        
        weightLossPlan.append("Day 6: Long Duration Cardio\n");
        weightLossPlan.append("• 45-60 minutes of moderate-intensity cardio (hiking, jogging, cycling, swimming)\n");
        weightLossPlan.append("• Keep heart rate at 65-75% of maximum\n\n");
        
        weightLossPlan.append("Day 7: Rest Day or Light Yoga");
        
        workoutPlans.put("Weight Loss", weightLossPlan.toString());
    }
}
