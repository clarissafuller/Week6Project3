/**
 * Author: Clarissa Fuller
 * Project: Project 3 - Road Trip Cost Estimator
 * Date: April 20, 2026
 * Description: Immutable class that calculates the total cost of a road trip.
 */
public class TripCost {

    // Constants for unit conversion
    private static final double KILOMETERS_PER_MILE = 1.609347;
    private static final double LITERS_PER_GALLON = 3.78541178;

    // All fields are final — this makes the class immutable
    private final double distanceMiles;       // always stored in miles
    private final double gasCostPerGallon;    // always stored in dollars/gallon
    private final double gasMileageMPG;       // always stored in miles/gallon
    private final int numberOfDays;
    private final double hotelCost;
    private final double foodCost;
    private final double attractions;

    /**
     * Constructor — accepts all values already converted to Imperial units.
     */
    public TripCost(double distanceMiles, double gasCostPerGallon, double gasMileageMPG,
                    int numberOfDays, double hotelCost, double foodCost, double attractions) {
        this.distanceMiles = distanceMiles;
        this.gasCostPerGallon = gasCostPerGallon;
        this.gasMileageMPG = gasMileageMPG;
        this.numberOfDays = numberOfDays;
        this.hotelCost = hotelCost;
        this.foodCost = foodCost;
        this.attractions = attractions;
    }

    /**
     * Computes and returns the total trip cost.
     */
    public double computeTotalCost() {
        double gasolineCost = (distanceMiles / gasMileageMPG) * gasCostPerGallon;
        double totalCost = gasolineCost + (hotelCost + foodCost) * numberOfDays + attractions;
        return totalCost;
    }
}