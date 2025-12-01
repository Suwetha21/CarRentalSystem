// Base class demonstrating Encapsulation and Polymorphism (via calculateRentalPrice)
public class Car {
    private static int carCounter = 0; // Static counter for serial numbers
    private String carId;
    private String make;
    private String model;
    private double basePricePerDay;
    private boolean isAvailable;

    public Car(String make, String model, double basePricePerDay) {
        this.carId = "CAR" + (++carCounter); // Simple serial number: CAR1, CAR2, etc.
        this.make = make;
        this.model = model;
        this.basePricePerDay = basePricePerDay;
        this.isAvailable = true;
    }

    // Abstract-like method, overridden by subclasses
    public double calculateRentalPrice(int rentalDays) {
        return basePricePerDay * rentalDays;
    }

    public void displayInfo() {
        String status = isAvailable ? "✅ Available" : "❌ Rented";
        System.out.printf("  • ID: %s | %s %s | $%.2f/day | %s%n", 
            carId, make, model, basePricePerDay, status);
    }
    
    // Getters and Setters (Encapsulation)
    public String getCarId() { return carId; }
    public String getMake() { return make; }
    public String getModel() { return model; }
    public double getBasePricePerDay() { return basePricePerDay; }
    public boolean isAvailable() { return isAvailable; }

    public void setAvailable(boolean available) { this.isAvailable = available; }
}