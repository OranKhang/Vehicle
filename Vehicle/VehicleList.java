package Vehicle;

import java.util.ArrayList;

public class VehicleList {

    private ArrayList<Vehicle> vehicleList = new ArrayList<>();

    public void addVehicle(Vehicle v) {
        vehicleList.add(v);
    }

    public boolean updateVehicleById(String id, Vehicle updatedVehicle) {
        for (int i = 0; i < vehicleList.size(); i++) {
            if (vehicleList.get(i).getid().equalsIgnoreCase(id)) {
                vehicleList.set(i, updatedVehicle);
                return true;
            }
        }
        return false;
    }

    public boolean deleteVehicleById(String id) {
        for (Vehicle v : vehicleList) {
            if (v.getid().equalsIgnoreCase(id)) {
                vehicleList.remove(v);
                return true;
            }
        }
        return false;
    }

    public Vehicle findVehicleById(String id) {
        for (Vehicle v : vehicleList) {
            if (v.getid().equalsIgnoreCase(id)) {
                return v;
            }
        }
        return null;
    }

    public void displayAllVehicles() {
        if (vehicleList.isEmpty()) {
            System.out.println("List is empty!");
            return;
        }
        for (Vehicle v : vehicleList) {
            v.displayDetails();
        }
    }
}
