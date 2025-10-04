package proceso;

import modelo.Vehicle;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class VehicleOperations {
    private final List<Vehicle> vehicles = new ArrayList<>();

    // Añade si la placa no existe (placa única)
    public boolean addVehicle(Vehicle v) {
        if (searchVehicle(v.getPlate()) != null) {
            System.out.println("A vehicle with plate " + v.getPlate() + " already exists.");
            return false;
        }
        vehicles.add(v);
        System.out.println("Vehicle added: " + v);
        return true;
    }

    public void printVehicles() {
        if (vehicles.isEmpty()) {
            System.out.println("No vehicles registered.");
            return;
        }
        for (Vehicle v : vehicles) System.out.println(v);
    }

    public Vehicle searchVehicle(String plate) {
        for (Vehicle v : vehicles) {
            if (v.getPlate().equalsIgnoreCase(plate)) return v;
        }
        return null;
    }

    public boolean removeVehicle(String plate) {
        Vehicle v = searchVehicle(plate);
        if (v != null) {
            vehicles.remove(v);
            System.out.println("Vehicle removed: " + v);
            return true;
        }
        return false;
    }

    // Orden ascendente por año
    public void sortVehiclesByYearAsc() {
        vehicles.sort(Comparator.comparingInt(Vehicle::getYear));
        System.out.println("Vehicles sorted by year (ascending).");
    }

    // Orden descendente por año
    public void sortVehiclesByYearDesc() {
        vehicles.sort(Comparator.comparingInt(Vehicle::getYear).reversed());
        System.out.println("Vehicles sorted by year (descending).");
    }

    public boolean updateYear(String plate, int newYear) {
        Vehicle v = searchVehicle(plate);
        if (v != null) {
            v.setYear(newYear);
            return true;
        }
        return false;
    }

    public List<Vehicle> getAllVehicles() {
        return new ArrayList<>(vehicles);
    }
}
