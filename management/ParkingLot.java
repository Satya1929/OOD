package management;

import models.Vehicle;
import models.ParkingSpot;
import models.Ticket;
import pricing.FareCalculator;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public class ParkingLot {
    // Manages parking spots and vehicle assignments
    private final ParkingManager parkingManager;
    // Calculates fare for parking sessions
    private final FareCalculator fareCalculator;

    public ParkingLot(ParkingManager parkingManager, FareCalculator fareCalculator) {
        this.parkingManager = parkingManager;
        this.fareCalculator = fareCalculator;
    }

    // Method to handle vehicle entry into the parking lot
    public Ticket enterVehicle(Vehicle vehicle) {
        // Delegate parking logic to ParkingManager
        ParkingSpot spot = parkingManager.parkVehicle(vehicle);

        if (spot != null) {
            // Create ticket with entry time
            Ticket ticket = new Ticket(generateTicketId(), vehicle, spot, LocalDateTime.now());
            return ticket;
        } else {
            return null; // No spot available
        }
    }

    // Method to handle vehicle exit from the parking lot
    public void leaveVehicle(Ticket ticket) {
        // Ensure the ticket is valid and the vehicle hasn't already left
        if (ticket != null && ticket.getExitTime() == null) {
            // Set exit time
            ticket.setExitTime(LocalDateTime.now());

            // Delegate unparking logic to ParkingManager
            parkingManager.unparkVehicle(ticket.getVehicle());

            // Calculate the fare
            BigDecimal fare = fareCalculator.calculateFare(ticket);
            System.out.println("Parking fee for vehicle " + ticket.getVehicle().getLicensePlate() + ": $" + fare);
        } else {
            // Invalid ticket or vehicle already exited.
            System.out.println("Invalid ticket or vehicle already exited.");
        }
    }

    // Helper method to generate unique ticket IDs
    private String generateTicketId() {
        return UUID.randomUUID().toString();
    }
}
