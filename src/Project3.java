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
}
