import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

// Manages all CRUD operations and business logic
public class RentalSystem {
    private List<Car> cars;
    private List<Customer> customers;
    private List<Rental> rentals;

    public RentalSystem() {
        this.cars = new ArrayList<>();
        this.customers = new ArrayList<>();
        this.rentals = new ArrayList<>();
    }

    // --- CRUD: Create (Add) ---
    public void addCar(Car car) {
        this.cars.add(car);
    }

    public void addCustomer(Customer customer) {
        this.customers.add(customer);
    }
    
    // --- CRUD: Read (List) ---
    public void listAvailableCars() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println(" AVAILABLE CARS:");
        System.out.println("=".repeat(60));
        boolean found = false;
        for (Car car : cars) {
            if (car.isAvailable()) {
                car.displayInfo();
                found = true;
            }
        }
        if (!found) {
             System.out.println(" No cars available right now.");
        }
        System.out.println("=".repeat(60));
    }

    public void listCustomers() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("👥 REGISTERED CUSTOMERS:");
        System.out.println("=".repeat(60));
        if (customers.isEmpty()) {
            System.out.println(" No customers registered yet.");
        } else {
            for (int i = 0; i < customers.size(); i++) {
                System.out.println((i + 1) + ". " + customers.get(i).getName());
            }
        }
        System.out.println("=".repeat(60));
    }

    public List<Car> getCars() {
        return cars;
    }

    public List<Customer> getCustomers() {
        return customers;
    }
    
    // --- CRUD: Update (Rental) ---
    public void rentCar(Customer customer, String carId, int days) {
        Optional<Car> carOpt = cars.stream()
            .filter(c -> c.getCarId().equals(carId) && c.isAvailable())
            .findFirst();

        if (carOpt.isPresent()) {
            Car car = carOpt.get();
            car.setAvailable(false);

            // Calculate base cost and apply member discount
            double baseCost = car.calculateRentalPrice(days);
            double discountRate = customer.getDiscountRate();
            double finalCost = baseCost * (1 - discountRate);

            // Create rental record
            Rental rental = new Rental(car, customer, days);
            rentals.add(rental);

            // Display rental details with discount and final cost
            rental.displayRentalDetails(finalCost, discountRate);

            // Award loyalty points based on amount paid (1 point per $1)
            int pointsAwarded = (int) Math.round(finalCost);
            customer.addPoints(pointsAwarded);
            System.out.println("✅ Rental confirmed! You've earned " + pointsAwarded + " points.");
            System.out.println("   Your current tier: " + customer.getTier() + " (" + customer.getPoints() + " pts)");
        } else {
            System.out.println("❌ Car not found or not available. Please check the ID.");
        }
    }
    
    // --- CRUD: Delete/Update (Return) ---
    public void returnCar(String carId) {
        Optional<Car> carOpt = cars.stream()
            .filter(c -> c.getCarId().equals(carId) && !c.isAvailable())
            .findFirst();
            
        if (carOpt.isPresent()) {
            Car car = carOpt.get();
            car.setAvailable(true);
            rentals.removeIf(rental -> rental.getCar().getCarId().equals(carId));
            System.out.println("\n✅ Car returned successfully!");
            System.out.println("   Vehicle: " + car.getMake() + " " + car.getModel());
            System.out.println("   Thank you for using our service! 👋\n");
        } else {
            System.out.println("❌ Car ID not found or not rented. Please check the ID.");
        }
    }
}