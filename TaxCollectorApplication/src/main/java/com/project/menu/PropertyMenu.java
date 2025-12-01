package com.project.menu;

import java.util.Scanner;
import com.project.property.AddProperty;
import com.project.property.PropertyDAO;
import com.project.property.PropertyDetails;

public class PropertyMenu {

    AddProperty ap = new AddProperty();
    PropertyDAO pdao;   // use the DAO passed from Menu
    Scanner sc = new Scanner(System.in);

    // Constructor that accepts DAO
    public PropertyMenu(PropertyDAO pdao) {
        this.pdao = pdao;
    }

    public void PropertyDetails() {
        int choose;

        do {
            System.out.println("-------PROPERTY MENU-----");
            System.out.println("1. ADD PROPERTY DETAILS");
            System.out.println("2. CALCULATE PROPERTY TAX");
            System.out.println("3. DISPLAY ALL PROPERTIES");
            System.out.println("4. BACK TO MAIN MENU");

            choose = sc.nextInt();
            switch (choose) {
                case 1:
                    PropertyDetails newProperty = ap.AddPropertyDetails();
                    pdao.insertProperty(newProperty);
                    System.out.println("Property Added Successfully!");
                    break;

                case 2:
                    System.out.println("Enter property id to calculate the tax:");
                    int pid = sc.nextInt();
                    PropertyDetails property = pdao.getPropertyById(pid);
                    if (property != null) {
                        System.out.println("PROPERTY TAX for Property ID " + pid + " = " + property.calculateTax());
                    } else {
                        System.out.println("PROPERTY NOT FOUND");
                    }
                    break;

                case 3:
                    if (pdao.getAllProperties().isEmpty()) {
                        System.out.println("No properties available.");
                    } else {
                        System.out.println("-----------------------------------------------------------------------------------");
                        System.out.printf("%-10s %-10s %-10s %-10s %-10s %-15s\n",
                                "ID", "BaseValue", "Area", "Age", "MainCity", "Tax");
                        System.out.println("-----------------------------------------------------------------------------------");
                        double totalTax = 0;
                        for (PropertyDetails p : pdao.getAllProperties()) {
                            double tax = p.calculateTax();
                            totalTax += tax;
                            System.out.printf("%-10d %-10d %-10d %-10d %-10b %-15.2f\n",
                                    p.getPropertyid(), p.getBasevalue(), p.getArea(),
                                    p.getAge(), p.isMaincity(), tax);
                        }
                        System.out.println("-----------------------------------------------------------------------------------");
                        System.out.printf("Total Property Tax: %.2f\n", totalTax);
                        System.out.println("-----------------------------------------------------------------------------------");
                    }
                    break;

                case 4:
                    System.out.println("Returning to main menu...");
                    break;

                default:
                    System.out.println("INVALID CHOICE");
                    break;
            }
        } while (choose != 4);
    }
}
