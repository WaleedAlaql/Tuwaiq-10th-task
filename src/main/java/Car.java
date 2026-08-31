public class Car implements Vehicle {

    private String model;
    private int rentalDays;

    public Car(String model, int rentalDays) {
        this.model = model;
        this.rentalDays = rentalDays;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getRentalDays() {
        return rentalDays;
    }

    public void setRentalDays(int rentalDays) {
        this.rentalDays = rentalDays;
    }

    @Override
    public double calculateRentalCost() {
        return rentalDays * 50.0;
    }

    @Override
    public void displayDetails() {
        System.out.println("================================");
        System.out.println(" 🧾 [Rental Details]:");
        System.out.println(" 🚗 Car Model: " + model);
        System.out.println(" ﹪  Daily Rental Rate: $50.0");
        System.out.println(" 💵 Rental Cost: $" + calculateRentalCost());
        System.out.println("================================");
    }
}