package Vehicle;

import java.util.Scanner;

public abstract class Vehicle implements IVehicle {

    protected String id;
    protected String brand;
    protected String model;
    protected double rentalPriceDays;

    Scanner sc = new Scanner(System.in);

    public Vehicle() {

    }

    public Vehicle(String id, String brand, String model, double rentalPricePerDay) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.rentalPriceDays = rentalPricePerDay;
    }

    public String getid() {
        return id;
    }

    public void setid(String id) {
        this.id = id;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public double getRentalPricePerDays() {
        return rentalPriceDays;
    }

    public void setRentalPricePerDays(double rentalPriceDays) {
        this.rentalPriceDays = this.rentalPriceDays;
    }
    @Override
    public void addVehicle() {
        System.out.print("Enter ID: ");
        id = sc.nextLine();
        System.out.print("Enter brand: ");
        brand = sc.nextLine();
        System.out.print("Enter model: ");
        model = sc.nextLine();
        System.out.print("Enter rental price per day: ");
        rentalPriceDays = Double.parseDouble(sc.nextLine());
    }
    @Override
    public void updateVehicle() {
        System.out.print("Enter new brand: ");
        brand = sc.nextLine();
        System.out.print("Enter new model: ");
        model = sc.nextLine();
        System.out.print("Enter new rental price per day: ");
        rentalPriceDays = Double.parseDouble(sc.nextLine());
    }
}    

