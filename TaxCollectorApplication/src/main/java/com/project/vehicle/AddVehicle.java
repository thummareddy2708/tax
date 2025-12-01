package com.project.vehicle;

import java.util.Scanner;

public class AddVehicle {
    private Scanner ch = new Scanner(System.in);

    public VehicleTax AddvehicleDetails() {

        System.out.println("ENTER VEHICLE REGISTRATION NUMBER");
        String regno;
        while (true) {
            regno = ch.next();
            if (!regno.equals("0000") && !regno.trim().isEmpty()) {
                break;
            } else {
                System.out.println("Registration number cannot be '0000'. Enter again:");
            }
        }

        System.out.println("ENTER BRAND OF THE VEHICLE");
        String brand = ch.next();

        System.out.println("ENTER MAXIMUM VELOCITY OF THE VEHICLE ");
        int maxvelocity;
        while (true) {
            maxvelocity = ch.nextInt();
            if (maxvelocity >= 120 && maxvelocity <= 300) {
                break;
            } else {
                System.out.println("Max velocity must be between 120 and 300. Enter again:");
            }
        }

        System.out.println("ENTER CAPACITY (NO OF SEATS) IN THE VEHICLE");
        int capacity;
        while (true) {
            capacity = ch.nextInt();
            if (capacity >= 2 && capacity <= 50) {
                break;
            } else {
                System.out.println("Capacity must be between 2 and 50. Enter again:");
            }
        }

        System.out.println("CHOOSE THE TYPE OF VEHICLE:");
        System.out.println("1. PETROL DRIVEN");
        System.out.println("2. DIESEL DRIVEN");
        System.out.println("3. CNG / LPG DRIVEN");
        int typeChoice = ch.nextInt();

        String type;
        switch (typeChoice) {
            case 1: type = "Petrol"; break;
            case 2: type = "Diesel"; break;
            case 3: type = "CNG/LPG"; break;
            default:
                System.out.println("Invalid choice, defaulting to Petrol");
                type = "Petrol";
        }

        System.out.println("ENTER THE PURCHASE COST OF VEHICLE");
        int purchasecost;
        while (true) {
            purchasecost = ch.nextInt();
            if (purchasecost >= 50000 && purchasecost <= 1000000) {
                break;
            } else {
                System.out.println("Purchase cost must be between 50000 and 1000000. Enter again:");
            }
        }

        return new VehicleTax(regno, brand, maxvelocity, capacity, purchasecost, type);
    }
}
