
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        List<Vehicle> rentedVehicles = new ArrayList<>();

        int choice;

        do {
            System.out.println("\nVehicle Rental System");
            System.out.println("1. Rent a Car");
            System.out.println("2. Rent a Bike");
            System.out.println("3. Rent a Truck");
            System.out.println("4. View Rented Vehicles");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    Car car = new Car();

                    System.out.print("Enter Car Model: ");
                    car.setModel(input.nextLine());

                    System.out.print("Enter Rental Days: ");
                    car.setDays(input.nextInt());
                    input.nextLine();

                    rentedVehicles.add(car);

                    System.out.println("Rental Details:");
                    car.displayDetails();
                    break;

                case 2:
                    Bike bike = new Bike();

                    System.out.print("Enter Bike Brand: ");
                    bike.setBrand(input.nextLine());

                    System.out.print("Enter Rental Hours: ");
                    bike.setHour(input.nextInt());
                    input.nextLine();

                    rentedVehicles.add(bike);

                    System.out.println("Rental Details:");
                    bike.displayDetails();
                    break;

                case 3:
                    Truck truck = new Truck();

                    System.out.print("Enter Truck Type: ");
                    truck.setType(input.nextLine());

                    System.out.print("Enter Rental Weeks: ");
                    truck.setWeek(input.nextInt());
                    input.nextLine();

                    rentedVehicles.add(truck);

                    System.out.println("Rental Details:");
                    truck.displayDetails();
                    break;

                case 4:
                    System.out.println("Rented Vehicles:");

                    for (Vehicle vehicle : rentedVehicles) {
                        vehicle.displayDetails();
                        System.out.println("------------------");
                    }
                    break;

                case 5:
                    System.out.println("Thank you for using the Vehicle Rental System!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        input.close();
    }
}