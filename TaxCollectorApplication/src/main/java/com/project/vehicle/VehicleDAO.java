package com.project.vehicle;

import java.util.ArrayList;
import java.util.List;

public class VehicleDAO {
    List<VehicleTax> vehicles;

    //  Explicit constructor initializes the list
    public VehicleDAO() {
        vehicles = new ArrayList<>();
    }

    // Insert a new vehicle
    public void insertVehicle(VehicleTax v) {
        vehicles.add(v);
    }

    // Get vehicle by registration number
    public VehicleTax getVehicleByRegno(String regno) {
        for (VehicleTax v : vehicles) {
            if (v.getRegno().equalsIgnoreCase(regno)) {
                return v;
            }
        }
        return null;
    }

    // Get all vehicles
    public List<VehicleTax> getAllVehicles() {
        return vehicles;
    }

    // Calculate total vehicle tax for all vehicles
    public double getTotalVehicleTax() {
        double total = 0;
        for (VehicleTax v : vehicles) {
            total += v.calculateTax();
        }
        return total;
    }
}
