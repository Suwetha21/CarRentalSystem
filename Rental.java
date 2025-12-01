public class Rental {
    private Car car;
    private Customer customer;
    private int days;

    public Rental(Car car, Customer customer, int days) {
        this.car = car;
        this.customer = customer;
        this.days = days;
    }

    public Car getCar() { return car; }
    public Customer getCustomer() { return customer; }
    public int getDays() { return days; }

    public void displayRentalDetails() {
        // Deprecated: use displayRentalDetails(finalCost, discountRate) to
        // show costs when discounts/points are applied.
        double cost = car.calculateRentalPrice(days);
        displayRentalDetails(cost, customer.getDiscountRate());
    }

    // New: display details with final cost and discount rate applied
    public void displayRentalDetails(double finalCost, double discountRate) {
        System.out.println("\n" + "=".repeat(50));
        System.out.println(" RENTAL CONFIRMATION");
        System.out.println("=".repeat(50));
        System.out.println(" Customer: " + customer.getName());
        System.out.println("Car: " + car.getMake() + " " + car.getModel());
        System.out.println(" Car ID: " + car.getCarId());
        System.out.println("Days: " + days);
        if (discountRate > 0) {
            System.out.printf("Discount applied: %.0f%%\n", discountRate * 100);
        }
        System.out.printf(" Total Paid: $%.2f%n", finalCost);
        System.out.println("=".repeat(50) + "\n");
    }
}