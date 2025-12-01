package com.project.property;

import java.util.ArrayList;
import java.util.List;

public class PropertyDAO {
    private List<PropertyDetails> properties;

    // Explicit constructor initializes the list
    public PropertyDAO() {
        properties = new ArrayList<>();
    }

    // Insert a new property
    public void insertProperty(PropertyDetails p) {
        properties.add(p);
    }

    // Get property by ID
    public PropertyDetails getPropertyById(int id) {
        for (PropertyDetails p : properties) {
            if (p.getPropertyid() == id) {
                return p;
            }
        }
        return null;
    }

    // Get all properties
    public List<PropertyDetails> getAllProperties() {
        return properties;
    }

    // Calculate total property tax for all properties
    public double getTotalPropertyTax() {
        double total = 0;
        for (PropertyDetails p : properties) {
            total += p.calculateTax();
        }
        return total;
    }
}
