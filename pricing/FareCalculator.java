package pricing;

import models.Ticket;
import java.math.BigDecimal;
import java.util.List;

// DELEGATION: This class doesn't define pricing rules itself. 
// Instead, it "Delegates" (gives the work) to a list of separate Strategy objects.
public class FareCalculator {

    // We store a list of different pricing rules (strategies).
    // The order in the list matters! Base fare usually comes first, then
    // surcharges.
    private final List<FareStrategy> fareStrategies;

    // CONSTRUCTOR: This is where we "Inject" the list of rules we want to use.
    public FareCalculator(List<FareStrategy> fareStrategies) {
        this.fareStrategies = fareStrategies;
    }

    // This method coordinates the "Snowball Effect" of fare calculation.
    public BigDecimal calculateFare(Ticket ticket) {
        // 1. Start with zero money.
        BigDecimal fare = BigDecimal.ZERO;

        // 2. CHAINING: We loop through every rule in our list.
        for (FareStrategy strategy : fareStrategies) {

            // 3. Each strategy takes the "current total" (fare) and adds/multiplies its own part.
            // Example: (0 + $2.00 base) * 1.5 peak = $3.00 total.
            fare = strategy.calculateFare(ticket, fare); //as in FareStrategy interface
        }

        // 4. Return the final accumulated cost.
        return fare;
    }
}
