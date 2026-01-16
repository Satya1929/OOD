package models;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Objects;

public class Ticket {
    // final = cannot be changed (invairant)
    private final String ticketId; // Unique ticket identifier
    private final Vehicle vehicle; // The vehicle associated with the ticket
    private final ParkingSpot parkingSpot; // The parking spot where the vehicle is parked
    private final LocalDateTime entryTime; // The time the vehicle entered the parking lot
    private LocalDateTime exitTime; // The time the vehicle exited the parking lot

    public Ticket(String ticketId, Vehicle vehicle, ParkingSpot parkingSpot, LocalDateTime entryTime) {
        this.ticketId = ticketId;
        this.vehicle = vehicle;
        this.parkingSpot = parkingSpot;
        this.entryTime = entryTime;
        // Initially, exitTime is null because the vehicle is still parked
        this.exitTime = null;
    }

    public BigDecimal calculateParkingDuration() {
        return new BigDecimal(
                Duration.between(
                        entryTime,
                        Objects.requireNonNullElseGet(exitTime, LocalDateTime::now)
                ).toMinutes());
    }

    // Getters used because read only (encapsulation)
    public String getTicketId() { return ticketId;}
    public Vehicle getVehicle() { return vehicle;}
    public ParkingSpot getParkingSpot() { return parkingSpot;}
    public LocalDateTime getEntryTime() { return entryTime;}
    public LocalDateTime getExitTime() { return exitTime;}

    // Setter for exitTime (encapsulation)
    public void setExitTime(LocalDateTime exitTime) { this.exitTime = exitTime;}
}
