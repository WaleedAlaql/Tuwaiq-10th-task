public class Truck implements Vehicle {

    private String truckType;
    private int rentalWeeks;

    public Truck(String truckType, int rentalWeeks) {
        this.truckType = truckType;
        this.rentalWeeks = rentalWeeks;
    }

    @Override
    public double calculateRentalCost() {
        return rentalWeeks * 500.0;
    }

    @Override
    public void displayDetails() {
        System.out.println("================================");
        System.out.println(" 🧾 [Rental Details]:");
        System.out.println(" 🛻 Truck Type: " + truckType);
        System.out.println(" ％  Weekly Rental Rate: $500.0");
        System.out.println(" 💵 Rental Cost: $" + calculateRentalCost());
        System.out.println("================================");
    }
}