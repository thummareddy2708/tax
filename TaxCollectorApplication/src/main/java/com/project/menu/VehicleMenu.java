package com.project.menu;

import java.util.Scanner;
import com.project.vehicle.AddVehicle;
import com.project.vehicle.VehicleDAO;
import com.project.vehicle.VehicleTax;

public class VehicleMenu {
    
    AddVehicle av = new AddVehicle();
    VehicleDAO vdao;   // use the DAO passed from Menu
    Scanner sc = new Scanner(System.in);
    
    // Constructor that accepts DAO
    public VehicleMenu(VehicleDAO vdao) {
        this.vdao = vdao;
    }
    
    public void showVehicleMenu() {
        int choice;
        do {
            System.out.println("-------VEHICLE MENU-----");
            System.out.println("1. ADD VEHICLE DETAILS");
            System.out.println("2. CALCULATE VEHICLE TAX");
            System.out.println("3. DISPLAY ALL VEHICLES");
            System.out.println("4. GO BACK TO MENU");
            
            choice = sc.nextInt();
            switch(choice) {
                case 1:
                    // Add vehicle 
                    VehicleTax newVehicle = av.AddvehicleDetails();
                    vdao.insertVehicle(newVehicle);
                    System.out.println("Vehicle added successfully!");
                    break;
                    
                case 2:
                    // Calculate tax for a specific vehicle
                    System.out.print("Enter Vehicle Registration Number: ");
                    String regno = sc.next();  
                    VehicleTax vehicle = vdao.getVehicleByRegno(regno);

                    if (vehicle != null) {
                        double tax = vehicle.calculateTax(); 
                        if (tax != -1) {
                            System.out.println("Tax for vehicle " + regno + " = " + tax);
                        }
                    } else {
                        System.out.println("Vehicle not found!");
                    }
                    break;
                    
                case 3:
                    // Display all vehicles in table format
                    if (vdao.getAllVehicles().isEmpty()) {
                        System.out.println("No vehicles available.");
                    } else {
                        System.out.println("-----------------------------------------------------------------------------------");
                        System.out.printf("%-15s %-15s %-15s %-15s %-15s %-15s %-15s\n",
                                "RegNo", "Brand", "Velocity", "Capacity", "Cost", "Type", "Tax");
                        System.out.println("-----------------------------------------------------------------------------------");
                        double totalTax = 0;
                        for (VehicleTax v : vdao.getAllVehicles()) {
                            double tax = v.calculateTax();
                            totalTax += tax;
                            System.out.printf("%-15s %-15s %-15d %-15d %-15d %-15s %-15.2f\n",
                                    v.getRegno(), v.getBrand(), v.getMaxvelocity(),
                                    v.getCapacity(), v.getPurchasecost(),
                                    v.getType(), tax);
                        }
                        System.out.println("-----------------------------------------------------------------------------------");
                        System.out.printf("Total Vehicle Tax: %.2f\n", totalTax);
                        System.out.println("-----------------------------------------------------------------------------------");
                    }
                    break;
                    
                case 4:
                    System.out.println("Returning to main menu...");
                    break;
                    
                default:
                    System.out.println("INVALID CHOICE");
            }
        } while(choice != 4);
    }
}
