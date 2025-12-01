public class Customer {
    private static int customerCounter = 0; // Static counter for serial numbers
    private String customerId;
    private String name;
    private int points; // Loyalty points for registered members

    public Customer(String name) {
        this.customerId = "CUS" + (++customerCounter); // Simple serial number: CUS1, CUS2, etc.
        this.name = name;
        this.points = 0;
    }

    public String getCustomerId() { return customerId; }
    public String getName() { return name; }
    public int getPoints() { return points; }
    public void addPoints(int p) { if (p > 0) this.points += p; }

    // Membership tier based on points
    public String getTier() {
        if (points >= 500) return "Gold";
        if (points >= 200) return "Silver";
        if (points >= 50) return "Bronze";
        return "Standard";
    }

    // Discount rate by tier
    public double getDiscountRate() {
        switch (getTier()) {
            case "Gold": return 0.15; // 15% discount
            case "Silver": return 0.10; // 10% discount
            case "Bronze": return 0.05; // 5% discount
            default: return 0.0;
        }
    }

    @Override
    public String toString() {
        return "ID: " + customerId + ", Name: " + name + ", Tier: " + getTier() + " (" + points + " pts)";
    }
}