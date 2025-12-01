import java.util.Scanner;

public class Main {
    private static RentalSystem system = new RentalSystem();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Initialize Data (Pre-fill the system)
        system.addCar(new Sedan("Tesla", "Model 3", 50.0));
        system.addCar(new SUV("Jeep", "Grand", 80.0));
        system.addCar(new Sedan("BMW", "3 Series", 45.0));
        system.addCustomer(new Customer("John Doe"));
        system.addCustomer(new Customer("Jane Smith"));
        
        runMenu();
    }

    private static void runMenu() {
        while (true) {
            System.out.println("\n" + "=".repeat(35));
            System.out.println("     WELCOME TO CAR RENTAL   ");
            System.out.println("=".repeat(35));
            System.out.println("1 See Available Cars");
            System.out.println("2 View All Customers");
            System.out.println("3  Rent a Car");
            System.out.println("4  Return a Car");
            System.out.println("5  Member Profile");
            System.out.println("6  Exit");
            System.out.println("\n" + "-".repeat(35));
            System.out.print("Enter your choice (1-6): ");

            if (scanner.hasNextInt()) {
                int choice = scanner.nextInt();
                scanner.nextLine(); // Consume newline

                switch (choice) {
                    case 1: system.listAvailableCars(); break;
                    case 2: system.listCustomers(); break;
                    case 3: rentCarMenu(); break;
                    case 4: returnCarMenu(); break;
                    case 5: memberProfileMenu(); break;
                    case 6:
                        System.out.println("\n" + "=".repeat(35));
                        System.out.println("Thank you for using our service! 👋");
                        System.out.println("=".repeat(35));
                        scanner.close();
                        return;
                    default:
                        System.out.println("❌ Invalid choice! Please enter 1-6.");
                }
            } else {
                System.out.println("❌ Please enter a valid number!");
                scanner.nextLine(); // Clear bad input
            }
        }
    }

    private static void rentCarMenu() {
        System.out.println("\n" + "=".repeat(35));
        System.out.println(" RENT A CAR");
        System.out.println("=".repeat(35));
        system.listAvailableCars();
        if (system.getCars().stream().noneMatch(Car::isAvailable)) {
             System.out.println("❌ Sorry! No cars available right now.");
             return;
        }
        
        System.out.print("\nEnter your name: ");
        String name = scanner.nextLine().trim();
        
        Customer customer = system.getCustomers().stream()
            .filter(c -> c.getName().equalsIgnoreCase(name))
            .findFirst()
            .orElseGet(() -> {
                System.out.println("✅ New customer record created!");
                Customer newCustomer = new Customer(name);
                system.addCustomer(newCustomer);
                return newCustomer;
            });
        
        System.out.print("\nEnter the Car ID you want to rent: ");
        String carId = scanner.nextLine().trim();
        
        System.out.print("How many days do you want to rent? ");
        if (scanner.hasNextInt()) {
             int days = scanner.nextInt();
             scanner.nextLine(); // Consume newline
             system.rentCar(customer, carId, days);
        } else {
             System.out.println("❌ Invalid input! Please enter a number.");
             scanner.nextLine(); // Clear bad input
        }
    }

    private static void returnCarMenu() {
        System.out.println("\n" + "=".repeat(35));
        System.out.println("🔙 RETURN A CAR");
        System.out.println("=".repeat(35));
        System.out.print("\nEnter the Car ID to return: ");
        String carId = scanner.nextLine().trim();
        system.returnCar(carId);
    }

    private static void memberProfileMenu() {
        System.out.println("\n" + "=".repeat(35));
        System.out.println("👤 MEMBER PROFILE");
        System.out.println("=".repeat(35));
        System.out.print("\nEnter your name to lookup profile: ");
        String name = scanner.nextLine().trim();

        Customer customer = system.getCustomers().stream()
            .filter(c -> c.getName().equalsIgnoreCase(name))
            .findFirst()
            .orElse(null);

        if (customer == null) {
            System.out.println("❌ No member found with that name.");
            return;
        }

        System.out.println("\nProfile Summary:");
        System.out.println("Name: " + customer.getName());
        System.out.println("ID: " + customer.getCustomerId());
        System.out.println("Tier: " + customer.getTier());
        System.out.println("Points: " + customer.getPoints());
        double nextThreshold = 0;
        switch (customer.getTier()) {
            case "Standard": nextThreshold = 50; break;
            case "Bronze": nextThreshold = 200; break;
            case "Silver": nextThreshold = 500; break;
            default: nextThreshold = -1; break;
        }
        if (nextThreshold > 0) {
            System.out.println("Points to next tier: " + (int)(nextThreshold - customer.getPoints()));
        } else {
            System.out.println("You're at the highest tier. Thank you!");
        }
        System.out.println("\nBenefits: ");
        System.out.println("- Discounts on rentals based on your tier (Bronze/Silver/Gold). ");
        System.out.println("- Earn 1 point per dollar spent.");
        System.out.println("\n" + "=".repeat(35));
    }
}