public class SUV extends Car {
    private static final double SUV_PREMIUM = 1.15; // 15% premium

    public SUV(String make, String model, double basePricePerDay) {
        super(make, model, basePricePerDay);
    }

    @Override
    public double calculateRentalPrice(int rentalDays) {
        // Polymorphic calculation with a 15% SUV premium
        return super.calculateRentalPrice(rentalDays) * SUV_PREMIUM;
    }
    
    @Override
    public void displayInfo() {
        System.out.print("🚐 SUV  ");
        super.displayInfo();
    }
}