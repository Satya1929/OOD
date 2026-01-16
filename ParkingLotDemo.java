import models.*;
import pricing.*;
import management.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ParkingLotDemo {
    public static void main(String[] args) {
        // Initialize parking spots
        Map<VehicleSize, List<ParkingSpot>> availableSpots = new HashMap<>();

        // Create compact spots for small vehicles
        List<ParkingSpot> compactSpots = new ArrayList<>();
        compactSpots.add(new CompactSpot(1));
        compactSpots.add(new CompactSpot(2));
        availableSpots.put(VehicleSize.SMALL, compactSpots);

        // Create regular spots for medium vehicles
        List<ParkingSpot> regularSpots = new ArrayList<>();
        regularSpots.add(new RegularSpot(3));
        regularSpots.add(new RegularSpot(4));
        availableSpots.put(VehicleSize.MEDIUM, regularSpots);

        // Create oversized spots for large vehicles
        List<ParkingSpot> oversizedSpots = new ArrayList<>();
        oversizedSpots.add(new OversizedSpot(5));
        oversizedSpots.add(new OversizedSpot(6));
        availableSpots.put(VehicleSize.LARGE, oversizedSpots);

        // Create parking manager
        ParkingManager parkingManager = new ParkingManager(availableSpots);

        // Create fare strategies
        List<FareStrategy> strategies = new ArrayList<>();
        strategies.add(new BaseFareStrategy());
        strategies.add(new PeakHoursFareStrategy());

        // Create fare calculator
        FareCalculator fareCalculator = new FareCalculator(strategies);

        // Create parking lot
        ParkingLot parkingLot = new ParkingLot(parkingManager, fareCalculator);

        // Demo: Park vehicles
        System.out.println("=== Parking Lot Demo ===\n");

        Vehicle motorcycle = new Motorcycle("MOTO-123");
        Vehicle car = new Car("CAR-456");
        Vehicle truck = new Truck("TRUCK-789");

        System.out.println("1. Motorcycle entering...");
        Ticket motorcycleTicket = parkingLot.enterVehicle(motorcycle);
        if (motorcycleTicket != null) {
            System.out.println("   Motorcycle parked at spot: " + motorcycleTicket.getParkingSpot().getSpotNumber());
            System.out.println("   Ticket ID: " + motorcycleTicket.getTicketId());
        }

        System.out.println("\n2. Car entering...");
        Ticket carTicket = parkingLot.enterVehicle(car);
        if (carTicket != null) {
            System.out.println("   Car parked at spot: " + carTicket.getParkingSpot().getSpotNumber());
            System.out.println("   Ticket ID: " + carTicket.getTicketId());
        }

        System.out.println("\n3. Truck entering...");
        Ticket truckTicket = parkingLot.enterVehicle(truck);
        if (truckTicket != null) {
            System.out.println("   Truck parked at spot: " + truckTicket.getParkingSpot().getSpotNumber());
            System.out.println("   Ticket ID: " + truckTicket.getTicketId());
        }

        // Simulate some time passing
        try {
            System.out.println("\n4. Waiting for 2 seconds...");
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Demo: Vehicles leaving
        System.out.println("\n5. Motorcycle leaving...");
        parkingLot.leaveVehicle(motorcycleTicket);

        System.out.println("\n6. Car leaving...");
        parkingLot.leaveVehicle(carTicket);

        System.out.println("\n7. Truck leaving...");
        parkingLot.leaveVehicle(truckTicket);

        System.out.println("\n=== Demo Complete ===");
    }
}
