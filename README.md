# 🚗 Parking Lot - OOD Practice Project

A mini practice project focused on implementing **Object-Oriented Design (OOD)** principles in Java. This project simulates a functional parking lot system that handles vehicle entry, spot allocation based on size, and flexible fare calculation.

## 🎯 Learning Objectives
This project was built to master core OOPS (Object-Oriented Programming) concepts:

*   **Encapsulation**: Protecting data using `private` variables and `public` getters/setters (see `Truck.java` or `Ticket.java`).
*   **Abstraction**: Using `interfaces` to define contracts without worrying about implementation details (see `Vehicle.java` or `FareStrategy.java`).
*   **Polymorphism**: Allowing different objects to respond to the same method call in their own way (e.g., `Car` vs `Truck` sizing, or `Base` vs `Peak` pricing).
*   **Design Patterns**:
    *   **Facade Pattern**: The `ParkingLot` class acts as a simple interface for a complex system.
    *   **Strategy Pattern**: The `FareCalculator` uses interchangeable pricing rules.

## 📂 Project Structure
The project is organized into professional Java packages:

*   **`models`**: Physical entities (`Vehicle`, `ParkingSpot`, `Ticket`).
*   **`management`**: Core business logic (`ParkingLot`, `ParkingManager`).
*   **`pricing`**: Flexible fare calculation rules (`FareCalculator`, `FareStrategy`).

## 🚀 How to Run
Ensure you have Java installed, then run the following commands in your terminal:

1. **Compile the project:**
   ```bash
   javac ParkingLotDemo.java
   ```

2. **Run the demonstration:**
   ```bash
   java ParkingLotDemo
   ```

## 🛠 Features
- **Size-based Allocation**: Automatically finds the best fit (Small, Medium, or Large spots).
- **Dynamic Pricing**: Calculates fees based on duration and vehicle type.
- **Surcharges**: Implements peak-hour multiplier logic (7-10 AM and 4-7 PM).
- **Unique Tracking**: Every vehicle session is assigned a unique UUID Ticket.

---
*Created as a study guide for learning Advanced Object-Oriented Design.*
