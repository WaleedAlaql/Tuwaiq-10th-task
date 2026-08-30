import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class VehicleRentalSystem {
    public static void main(String[] args) {

        System.out.println("\n==================================================");
        System.out.println("             🚗 VEHICLE RENTAL SYSTEM  ");
        System.out.println("==================================================\n");

        Scanner scanner = new Scanner(System.in);

        List<Vehicle> rentedVehicles = new ArrayList<>();
        int choice;

        do {
            System.out.println("1. 🚙 Rent a Car");
            System.out.println("2. 🏍️ Rent a Bike");
            System.out.println("3. 🛻 Rent a Truck");
            System.out.println("4. 📒 View Rented Vehicles");
            System.out.println("5. ⬅ Exit\n");

            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Car Model: ");
                    String carModel = scanner.nextLine();
                    System.out.print("Enter Rental Days: ");
                    int carDays = scanner.nextInt();

                    Vehicle car = new Car(carModel, carDays);
                    rentedVehicles.add(car);

                    System.out.println();
                    car.displayDetails();
                    System.out.println();
                    break;

                case 2:
                    System.out.print("Enter Bike Brand: ");
                    String bikeBrand = scanner.nextLine();
                    System.out.print("Enter Rental Hours: ");
                    int bikeHours = scanner.nextInt();

                    Vehicle bike = new Bike(bikeBrand, bikeHours);
                    rentedVehicles.add(bike);

                    System.out.println();
                    bike.displayDetails();
                    System.out.println();
                    break;

                case 3:
                    System.out.print("Enter Truck Type: ");
                    String truckType = scanner.nextLine();
                    System.out.print("Enter Rental Weeks: ");
                    int truckWeeks = scanner.nextInt();

                    Vehicle truck = new Truck(truckType, truckWeeks);
                    rentedVehicles.add(truck);

                    System.out.println();
                    truck.displayDetails();
                    System.out.println();
                    break;

                case 4:
                    System.out.println("Rented Vehicles:");
                    for (Vehicle v : rentedVehicles) {
                        System.out.println();
                        v.displayDetails();
                        System.out.println();
                    }
                    break;

                case 5:
                    System.out.println("Thank you for using the Vehicle Rental System 🤍");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        } while (choice != 5);
    }
}