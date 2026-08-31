public class Bike implements Vehicle {

    private String brand;
    private int rentalHours;

    public Bike(String brand, int rentalHours) {
        this.brand = brand;
        this.rentalHours = rentalHours;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public int getRentalHours() {
        return rentalHours;
    }

    public void setRentalHours(int rentalHours) {
        this.rentalHours = rentalHours;
    }

    @Override
    public double calculateRentalCost() {
        return rentalHours * 10.0;
    }

    @Override
    public void displayDetails() {
        System.out.println("================================");
        System.out.println(" 🧾 [Rental Details]:");
        System.out.println(" 🏍️ Bike Brand: " + brand);
        System.out.println(" ％  Hourly Rental Rate: $10.0");
        System.out.println(" 💵 Rental Cost: $" + calculateRentalCost());
        System.out.println("================================");
    }
}