package models;

// ABSTRACTION: This class "implements" ParkingSpot, meaning it promises to provide all the behaviors defined in that interface.
public class CompactSpot implements ParkingSpot {

    // ENCAPSULATION: We use 'private' so that the spot number and vehicle cannot be changed directly by other classes.
    private int spotNumber;
    private Vehicle vehicle; // This variable holds the "State" of the spot (which vehicle is here).

    // CONSTRUCTOR: Must be 'public' so the ParkingManager can create new spots when the parking lot opens.
    public CompactSpot(int spotNumber) {
        // 'this.spotNumber' refers to the private variable above; 'spotNumber' refers to the value passed in.
        this.spotNumber = spotNumber;
        this.vehicle = null; // Initially, the spot is empty (represented by 'null').
    }

    // POLYMORPHISM: The @Override tag tells Java we are fulfilling the specific "Contract" of the ParkingSpot interface.
    @Override
    public int getSpotNumber() {
        return spotNumber;
    }

    // BEHAVIOR: Instead of letting others check the 'vehicle' variable, we provide this method to answer "Are you free?".
    @Override
    public boolean isAvailable() {
        return vehicle == null; // If no vehicle (null), then it's available (true).
    }

    // ENCAPSULATION (Logic): We check availability INSIDE the object before allowing someone to occupy it.
    @Override
    public void occupy(Vehicle vehicle) {
        if (isAvailable()) {
            this.vehicle = vehicle; // Successfully parked.
        } else {
            // Spot is already occupied. This protects the object's integrity.
        }
    }

    // STATE CHANGE: This method changes the internal state of the spot back to empty.
    @Override
    public void vacate() {
        this.vehicle = null; // Clearing the "State" makes the spot available again.
    }

    // SPECIFICITY: Every class that implements ParkingSpot can define its own size.
    @Override
    public VehicleSize getSize() {
        return VehicleSize.SMALL; // This "CompactSpot" specifies that its size is always SMALL.
    }
}
