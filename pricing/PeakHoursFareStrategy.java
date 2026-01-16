package pricing;

import models.Ticket;
import java.math.BigDecimal;
import java.time.LocalDateTime;

// STRATEGY PATTERN: This class specializes in one specific rule—applying a surcharge during busy hours.
public class PeakHoursFareStrategy implements FareStrategy {

    // We use 'static final' for constants. This 1.5 multiplier (50% extra) never changes.
    private static final BigDecimal PEAK_HOURS_MULTIPLIER = new BigDecimal("1.5");

    public PeakHoursFareStrategy() {
        // Empty constructor: No special setup needed to create this strategy.
    }

    // POLYMORPHISM: We are overriding the generic 'calculateFare' with our specific logic.
    @Override
    public BigDecimal calculateFare(Ticket ticket, BigDecimal inputFare) {
        BigDecimal fare = inputFare; // Start with whatever total has been calculated so far.

        // LOGIC: We check the car's entry time. If it matches our "Peak Hours" list, we multiply the price.
        if (isPeakHours(ticket.getEntryTime())) {
            // BigDecimal uses .multiply() instead of '*' for safety.
            fare = fare.multiply(PEAK_HOURS_MULTIPLIER);
            // Result: If input was $10, it effectively becomes $15.
        }

        return fare; // Return the (potentially increased) price back to the Calculator.
    }

    // HELPER METHOD: This is 'private' because the outside world doesn't need to check hours;
    // they only care about the final price result.
    private boolean isPeakHours(LocalDateTime time) {
        int hour = time.getHour(); // Extract just the hour (0 to 23).

        // Define Peak Hours:
        // 1. Morning Rush: 7 AM to 10 AM
        // 2. Evening Rush: 4 PM to 7 PM (16:00 to 19:00)
        return (hour >= 7 && hour <= 10) || (hour >= 16 && hour <= 19);
    }
}
