package management;

import models.Vehicle;
import models.VehicleSize;
import models.ParkingSpot;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// This class is the "Brain" of the parking lot.
// It keeps track of which spots are empty and which cars are in which spots.

public class ParkingManager {
    // A Map is like a dictionary.
    // Here, we look up a "Size" (like SMALL) and get a "List" of all spots that fit that size.
    private final Map<VehicleSize, List<ParkingSpot>> availableSpots;

    // This map helps us find a car's spot quickly when the driver wants to leave.
    // We give it a "Vehicle" and it tells us the "ParkingSpot".
    private final Map<Vehicle, ParkingSpot> vehicleToSpotMap;

    // Constructor: This runs once when we first create the ParkingManager.
    // It sets up our empty lists and maps.
    public ParkingManager(Map<VehicleSize, List<ParkingSpot>> availableSpots) {
        this.availableSpots = availableSpots;
        this.vehicleToSpotMap = new HashMap<>();
    }

    // Step 1: Logic to find a spot.
    // Rule: A small car can park in a medium spot, but a big truck CANNOT park in a small spot.
    public ParkingSpot findSpotForVehicle(Vehicle vehicle) {
        VehicleSize vehicleSize = vehicle.getSize();

        // Loop through all possible sizes (SMALL, MEDIUM, LARGE)
        for (VehicleSize size : VehicleSize.values()) {

            // Check: "Is this spot size big enough for our car?" 
            // .ordinal() just gives us a number (0 for Small, 1 for Medium, 2 for Large)
            if (size.ordinal() >= vehicleSize.ordinal()) {

                // Get the list of spots for this size
                List<ParkingSpot> spots = availableSpots.get(size);

                // Look at every spot in that list one by one
                for (ParkingSpot spot : spots) {
                    if (spot.isAvailable()) {
                        return spot; // We found one! Stop looking and return it.
                    }
                }
            }
        }
        return null; // If we finish all loops and find nothing, return "null" (nothing found)
    }

    // Step 2: The actual act of parking.
    // This puts the car into the spot and updates our records.
    public ParkingSpot parkVehicle(Vehicle vehicle) {
        // First, use the "find" logic we wrote above
        ParkingSpot spot = findSpotForVehicle(vehicle);

        if (spot != null) {
            // 1. Tell the spot it is now occupied by this vehicle
            spot.occupy(vehicle);

            // 2. Remember this car-to-spot connection
            vehicleToSpotMap.put(vehicle, spot);

            // 3. Remove this spot from the "available" list so nobody else takes it
            availableSpots.get(spot.getSize()).remove(spot);

            return spot;
        }
        return null; // Could not park (lot full)
    }

    // Step 3: Leaving.
    // This cleans up our records so the spot becomes free again.
    public void unparkVehicle(Vehicle vehicle) {
        // Find where this car was parked and remove it from our "active" map
        ParkingSpot spot = vehicleToSpotMap.remove(vehicle);

        if (spot != null) {
            // 1. Tell the spot it is now empty
            spot.vacate();

            // 2. Add the spot back to the "available" list for the next person
            availableSpots.get(spot.getSize()).add(spot);
        }
    }
}
