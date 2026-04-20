/**
 * * Author: Clarissa Fuller
 * * Project: Project 3 - Road Trip Cost Estimator
 * * Date: April 20, 2026
 * * Description: GUI class for the Road Trip Cost Estimator. Collects user input,
 * *              handles unit conversions, and displays the total trip cost.
 *
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Project3 extends JFrame {

    // Constants for unit conversion
    private static final double KILOMETERS_PER_MILE = 1.609347;
    private static final double LITERS_PER_GALLON = 3.78541178;

    // Input fields
    private JTextField distanceField, gasCostField, gasMileageField;
    private JTextField daysField, hotelField, foodField, attractionsField;

    // Output field
    private JTextField totalCostField;

    // Combo boxes for unit selection
    private JComboBox<String> distanceUnits, gasCostUnits, gasMileageUnits;

    /**
     * Constructor — builds the GUI layout.
     */
    public Project3() {
        setTitle("Trip Cost Estimator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 10, 5, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // --- Row 0: Distance ---
        gbc.gridx = 0; gbc.gridy = 0;
        add(new JLabel("Distance:"), gbc);

        distanceField = new JTextField(10);
        distanceField.setHorizontalAlignment(JTextField.RIGHT);
        gbc.gridx = 1;
        add(distanceField, gbc);

        distanceUnits = new JComboBox<>(new String[]{"miles", "kilometers"});
        gbc.gridx = 2;
        add(distanceUnits, gbc);

        // --- Row 1: Gasoline Cost ---
        gbc.gridx = 0; gbc.gridy = 1;
        add(new JLabel("Gasoline Cost:"), gbc);

        gasCostField = new JTextField(10);
        gasCostField.setHorizontalAlignment(JTextField.RIGHT);
        gbc.gridx = 1;
        add(gasCostField, gbc);

        gasCostUnits = new JComboBox<>(new String[]{"dollars/gal", "dollars/liter"});
        gbc.gridx = 2;
        add(gasCostUnits, gbc);

        // --- Row 2: Gas Mileage ---
        gbc.gridx = 0; gbc.gridy = 2;
        add(new JLabel("Gas Mileage:"), gbc);

        gasMileageField = new JTextField(10);
        gasMileageField.setHorizontalAlignment(JTextField.RIGHT);
        gbc.gridx = 1;
        add(gasMileageField, gbc);

        gasMileageUnits = new JComboBox<>(new String[]{"miles/gallon", "kms/liter"});
        gbc.gridx = 2;
        add(gasMileageUnits, gbc);

        // --- Row 3: Number of Days ---
        gbc.gridx = 0; gbc.gridy = 3;
        add(new JLabel("Number Of Days:"), gbc);

        daysField = new JTextField(10);
        daysField.setHorizontalAlignment(JTextField.RIGHT);
        gbc.gridx = 1;
        add(daysField, gbc);

        // --- Row 4: Hotel Cost ---
        gbc.gridx = 0; gbc.gridy = 4;
        add(new JLabel("Hotel Cost:"), gbc);

        hotelField = new JTextField(10);
        hotelField.setHorizontalAlignment(JTextField.RIGHT);
        gbc.gridx = 1;
        add(hotelField, gbc);

        // --- Row 5: Food Cost ---
        gbc.gridx = 0; gbc.gridy = 5;
        add(new JLabel("Food Cost:"), gbc);

        foodField = new JTextField(10);
        foodField.setHorizontalAlignment(JTextField.RIGHT);
        gbc.gridx = 1;
        add(foodField, gbc);

        // --- Row 6: Attractions ---
        gbc.gridx = 0; gbc.gridy = 6;
        add(new JLabel("Attractions:"), gbc);

        attractionsField = new JTextField(10);
        attractionsField.setHorizontalAlignment(JTextField.RIGHT);
        gbc.gridx = 1;
        add(attractionsField, gbc);

        // --- Row 7: Calculate and Reset Buttons ---
        JButton calculateButton = new JButton("Calculate");
        gbc.gridx = 1; gbc.gridy = 7;
        add(calculateButton, gbc);

        JButton resetButton = new JButton("Reset");  // ADD THIS
        gbc.gridx = 2; gbc.gridy = 7;               // ADD THIS
        add(resetButton, gbc);                        // ADD THIS

        // --- Row 8: Total Trip Cost (output, not editable) ---
        gbc.gridx = 0; gbc.gridy = 8;
        add(new JLabel("Total Trip Cost:"), gbc);

        totalCostField = new JTextField(10);
        totalCostField.setHorizontalAlignment(JTextField.RIGHT);
        totalCostField.setEditable(false);  // output only
        gbc.gridx = 1;
        add(totalCostField, gbc);

        // --- Calculate Button Action ---
        calculateButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                calculate();
            }
        });
        // --- Reset Button Action ---
        resetButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                reset();
            }
        });

        pack();
        setLocationRelativeTo(null); // center on screen
        setVisible(true);
    }

    /**
     * Reads input fields, converts units to Imperial, creates a TripCost object,
     * and displays the result.
     */
    private void calculate() {
        try {
            // Read raw input values
            double distance = Double.parseDouble(distanceField.getText());
            double gasCost = Double.parseDouble(gasCostField.getText());
            double gasMileage = Double.parseDouble(gasMileageField.getText());
            int days = Integer.parseInt(daysField.getText());
            double hotel = Double.parseDouble(hotelField.getText());
            double food = Double.parseDouble(foodField.getText());
            double attractions = Double.parseDouble(attractionsField.getText());

            // Convert distance to miles if needed
            if (distanceUnits.getSelectedItem().equals("kilometers")) {
                distance = distance / KILOMETERS_PER_MILE;
            }

            // Convert gas cost to dollars/gallon if needed
            if (gasCostUnits.getSelectedItem().equals("dollars/liter")) {
                gasCost = gasCost * LITERS_PER_GALLON;
            }

            // Convert gas mileage to miles/gallon if needed
            if (gasMileageUnits.getSelectedItem().equals("kms/liter")) {
                gasMileage = gasMileage * (LITERS_PER_GALLON / KILOMETERS_PER_MILE);
            }

            // Create TripCost object and compute result
            TripCost trip = new TripCost(distance, gasCost, gasMileage,
                    days, hotel, food, attractions);
            double total = trip.computeTotalCost();

            // Display formatted result
            totalCostField.setText(String.format("$%.2f", total));

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Please enter valid numbers in all fields.",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
    /**
     * Clears all input and output fields and resets combo boxes to defaults.
     */
    private void reset() {
        distanceField.setText("");
        gasCostField.setText("");
        gasMileageField.setText("");
        daysField.setText("");
        hotelField.setText("");
        foodField.setText("");
        attractionsField.setText("");
        totalCostField.setText("");

        // Reset combo boxes to first option
        distanceUnits.setSelectedIndex(0);
        gasCostUnits.setSelectedIndex(0);
        gasMileageUnits.setSelectedIndex(0);
    }
    /**
     * Main method — launches the application.
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Project3());
    }
}