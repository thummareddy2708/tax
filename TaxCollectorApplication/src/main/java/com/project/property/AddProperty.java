package com.project.property;

import java.util.Scanner;

public class AddProperty {

    public Scanner ap = new Scanner(System.in);

    public PropertyDetails AddPropertyDetails() {

        System.out.println("ENTER THE PROPERTY DETAILS");

        // ---------------------------
        // Validate Property ID
        // ---------------------------
        int id;
        while (true) {
            System.out.print("Enter Property ID: ");
            id = ap.nextInt();

            if (id > 0) {
                break;
            } else {
                System.out.println("Property ID must be a NON-ZERO and POSITIVE number.");
            }
        }

        // ---------------------------
        // Validate Base Value
        // ---------------------------
        int baseValue;
        while (true) {
            System.out.print("Enter Base Value of Land: ");
            baseValue = ap.nextInt();

            if (baseValue > 0) {
                break;
            } else {
                System.out.println("Base Value must be a NON-ZERO and POSITIVE number.");
            }
        }

        // ---------------------------
        // Validate Buildup Area
        // ---------------------------
        int area;
        while (true) {
            System.out.print("Enter Buildup Area of Land: ");
            area = ap.nextInt();

            if (area > 0) {
                break;
            } else {
                System.out.println("Buildup Area must be a NON-ZERO and POSITIVE number.");
            }
        }

        // ---------------------------
        // Validate Age
        // ---------------------------
        int age;
        while (true) {
            System.out.print("Enter Age of Land in Years: ");
            age = ap.nextInt();

            if (age > 0) {
                break;
            } else {
                System.out.println("Age must be a NON-ZERO and POSITIVE number.");
            }
        }

        System.out.print("Is Land Located in City? (Y/N): ");
        String cityInput = ap.next();
        boolean inCity = cityInput.equalsIgnoreCase("Y");

        return new PropertyDetails(id, baseValue, area, age, inCity);
    }
}
