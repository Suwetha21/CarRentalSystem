public class Sedan extends Car {
    private static final double SEDAN_SURCHARGE = 1.05; // 5% surcharge

    public Sedan(String make, String model, double basePricePerDay) {
        super(make, model, basePricePerDay);
    }

    @Override
    public double calculateRentalPrice(int rentalDays) {
        // Polymorphic calculation with a 5% sedan surcharge
        return super.calculateRentalPrice(rentalDays) * SEDAN_SURCHARGE;
    }

    @Override
    public void displayInfo() {
        System.out.print("🚙 SEDAN");
        super.displayInfo();
    }
}