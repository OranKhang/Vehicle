package Vehicle;

public class Truck extends Vehicle {

    private double loadCapacity;
    private double distance;

    public Truck() {
    }

    public Truck(String id, String brand, String model, double rentalPricePerDay,
            double loadCapacity, double distance) {
        super(id, brand, model, rentalPricePerDay);
        this.loadCapacity = loadCapacity;
        this.distance = distance;
    }

    public double getLoadCapacity() {
        return loadCapacity;
    }

    public void setLoadCapacity(double loadCapacity) {
        this.loadCapacity = loadCapacity;
    }

    public double getDistance() {
        return distance;
    }

    public void setDistance(double distance) {
        this.distance = distance;
    }

    @Override
    public void addVehicle() {
        super.addVehicle();
        System.out.print("Enter load capacity (tons): ");
        loadCapacity = Double.parseDouble(sc.nextLine());
        System.out.print("Enter distance (km): ");
        distance = Double.parseDouble(sc.nextLine());
    }

    @Override
    public void updateVehicle() {
        super.updateVehicle();
        System.out.print("Enter new load capacity: ");
        loadCapacity = Double.parseDouble(sc.nextLine());
        System.out.print("Enter new distance: ");
        distance = Double.parseDouble(sc.nextLine());
    }

    @Override
    public void displayDetails() {
        System.out.println("Truck | ID: " + id + ", Brand: " + brand
                + ", Model: " + model
                + ", Price/day: " + rentalPriceDays
                + ", Load: " + loadCapacity
                + " tons, Distance: " + distance + " km");
    }
}
