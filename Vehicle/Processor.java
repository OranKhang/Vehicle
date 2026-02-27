package Vehicle;

import java.util.Scanner;

public class Processor {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        VehicleList list = new VehicleList();

        while (true) {
            System.out.println("1. Add new Car");
            System.out.println("2. Add new Truck");
            System.out.println("3. Update vehicle by ID");
            System.out.println("4. Delete vehicle by ID");
            System.out.println("5. Find vehicle by ID");
            System.out.println("6. Display all vehicles");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    Car car = new Car();
                    car.addVehicle();
                    list.addVehicle(car);
                    break;

                case 2:
                    Truck truck = new Truck();
                    truck.addVehicle();
                    list.addVehicle(truck);
                    break;

                case 3:
                    System.out.print("Enter ID to update: ");
                    String idUpdate = sc.nextLine();
                    Vehicle v = list.findVehicleById(idUpdate);
                    if (v != null) {
                        v.updateVehicle();
                        System.out.println("Updated successfully!");
                    } else {
                        System.out.println("Vehicle not found!");
                    }
                    break;

                case 4:
                    System.out.print("Enter ID to delete: ");
                    String idDelete = sc.nextLine();
                    if (list.deleteVehicleById(idDelete)) {
                        System.out.println("Deleted successfully!");
                    } else {
                        System.out.println("Vehicle not found!");
                    }
                    break;

                case 5:
                    System.out.print("Enter ID to find: ");
                    String idFind = sc.nextLine();
                    Vehicle found = list.findVehicleById(idFind);
                    if (found != null) {
                        found.displayDetails();
                    } else {
                        System.out.println("Vehicle not found!");
                    }
                    break;

                case 6:
                    list.displayAllVehicles();
                    break;

                case 0:
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
