package pricing;

import models.Ticket; // Importing the Ticket model to use its data for calculations.
import java.math.BigDecimal; // BigDecimal is used for high-precision money calculations.

// ABSTRACTION: An Interface is like a "Contract" or "Blueprint".
// It defines WHAT should be done, but not HOW it is done.
// Any class that implements this must provide its own specific logic for calculateFare.
public interface FareStrategy {

    // POLYMORPHISM: This method signature allows the system to treat different
    // pricing rules (Base, Peak, Discount) as a generic "FareStrategy".
    // It takes a 'Ticket' (to see the car/time) and the 'inputFare' (current running total).
    BigDecimal calculateFare(Ticket ticket, BigDecimal inputFare);
}
