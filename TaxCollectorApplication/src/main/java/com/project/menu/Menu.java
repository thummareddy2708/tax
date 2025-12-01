package com.project.menu;

import java.util.Scanner;
import com.project.property.PropertyDAO;
import com.project.property.PropertyDetails;
import com.project.vehicle.VehicleDAO;
import com.project.vehicle.VehicleTax;

public class Menu {
    // Shared DAO instances
    PropertyDAO pdao = new PropertyDAO();
    VehicleDAO vdao = new VehicleDAO();

    // Pass shared DAOs into menus
    PropertyMenu pm = new PropertyMenu(pdao);
    VehicleMenu vm = new VehicleMenu(vdao);

    public Scanner m = new Scanner(System.in);
    
    public void ShowMenu() {
        int select;
        
        do {
            System.out.println("-------MAIN MENU-----");
            System.out.println("1. PROPERTY TAX");
            System.out.println("2. VEHICLE TAX");
            System.out.println("3. TOTAL SUMMARY");
            System.out.println("4. EXIT");
            
            select = m.nextInt();
            switch (select) {
                case 1: 
                    pm.PropertyDetails();
                    break;
                    
                case 2:
                    vm.showVehicleMenu();
                    break;
                    
                case 3:
                    // TOTAL SUMMARY
                    int totalProperties = pdao.getAllProperties().size();
                    double propertyTaxSum = 0;
                    for (PropertyDetails p : pdao.getAllProperties()) {
                        propertyTaxSum += p.calculateTax();
                    }

                    int totalVehicles = vdao.getAllVehicles().size();
                    double vehicleTaxSum = 0;
                    for (VehicleTax v : vdao.getAllVehicles()) {
                        vehicleTaxSum += v.calculateTax();
                    }

                    int grandCount = totalProperties + totalVehicles;
                    double grandTotal = propertyTaxSum + vehicleTaxSum;

                    System.out.println("---------------------------------------------------");
                    System.out.printf("%-20s %-20s %-20s\n", "Category", "Count", "Total Tax");
                    System.out.println("---------------------------------------------------");
                    System.out.printf("%-20s %-20d %-20.2f\n", "Properties", totalProperties, propertyTaxSum);
                    System.out.printf("%-20s %-20d %-20.2f\n", "Vehicles", totalVehicles, vehicleTaxSum);
                    System.out.println("---------------------------------------------------");
                    System.out.printf("%-20s %-20d %-20.2f\n", "Grand Total", grandCount, grandTotal);
                    System.out.println("---------------------------------------------------");
                    break;
                    
                case 4:
                    System.out.println("Exiting program...");
                    break;
                    
                default:
                    System.out.println("INVALID CHOICE");
            }
        } while (select != 4);
    }
}
