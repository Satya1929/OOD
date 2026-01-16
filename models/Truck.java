package models;

public class Truck implements Vehicle {
    //Private = since nobody other than truck itself can change the license plate
    private String licensePlate; 

    // Should be public (so anywhere can create a Truck )
    // If private on a constructor = only this class can create a Truck.
    // If protected on a constructor = only this class and sub-folders (subclasses) or classes in the same folder (packaging) could create a Truck.
    public Truck(String licensePlate) { //using constructor
        this.licensePlate = licensePlate; //"Take the temporary license plate number I just received and save it into my permanent record."
    }

    @Override //Am fullfilling the Vehicle interface's promise
    public String getLicensePlate() { //using getter method + Methods (Getters) should be public (so you can read the data).
        return this.licensePlate; //"Return the license plate number that is stored in my permanent record."
    }

    @Override //Am fullfilling the Vehicle interface's promise
    public VehicleSize getSize() { //using getter method + Methods (Getters) should be public (so you can read the data).
        return VehicleSize.LARGE; //"Return the size of the vehicle, which is always LARGE for trucks."
    }
}