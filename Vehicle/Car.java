
package Vehicle;

public class Car extends Vehicle{
    private int numberOfSeats;
    private String fuelType;

    public Car() {
    }

    public Car(String id, String brand, String model, double rentalPricePerDay,
               int numberOfSeats, String fuelType) {
        super(id, brand, model, rentalPricePerDay);
        this.numberOfSeats = numberOfSeats;
        this.fuelType = fuelType;
    }

    public int getNumberOfSeats() {
        return numberOfSeats;
    }

    public void setNumberOfSeats(int numberOfSeats) {
        this.numberOfSeats = numberOfSeats;
    }

    public String getFuelType() {
        return fuelType;
    }

    public void setFuelType(String fuelType) {
        this.fuelType = fuelType;
    }

    @Override
    public void addVehicle() {
        super.addVehicle();
        System.out.print("Enter number of seats: ");
        numberOfSeats = Integer.parseInt(sc.nextLine());
        System.out.print("Enter fuel type (petrol/diesel/electric): ");
        fuelType = sc.nextLine();
    }

    @Override
    public void updateVehicle() {
        super.updateVehicle();
        System.out.print("Enter new number of seats: ");
        numberOfSeats = Integer.parseInt(sc.nextLine());
        System.out.print("Enter new fuel type: ");
        fuelType = sc.nextLine();
    }

    @Override
    public void displayDetails() {
        System.out.println("Car | ID: " + id + ", Brand: " + brand +
                ", Model: " + model +
                ", Price/day: " + rentalPriceDays +
                ", Seats: " + numberOfSeats +
                ", Fuel: " + fuelType);
    }
}
