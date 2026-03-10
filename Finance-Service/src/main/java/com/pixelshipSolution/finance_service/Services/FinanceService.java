package com.pixelshipSolution.finance_service.Services;

import org.springframework.stereotype.Service;

@Service
public class FinanceService {

    // Transport Rates (Per km)
    private static final double RATE_PER_KM = 0.50;

    public Double calculateTotalCost(String animalType, int quantity, double distance) {
        
        // 1. Get Base Price per Animal
        double basePrice = getBasePrice(animalType);

        // 2. Calculate: (Base Price * Qty) + (Distance * 0.5 * Qty/10)
        // (Assuming larger quantities cost more to move over distance)
        double totalAnimalCost = basePrice * quantity;
        double transportCost = (distance * RATE_PER_KM) * (quantity / 5.0); // Rough logistics math
        
        // Ensure minimum transport cost
        if (transportCost < 50) transportCost = 50;

        return totalAnimalCost + transportCost;
    }

    private double getBasePrice(String type) {
        if (type == null) return 20.0;

        return switch (type.toUpperCase()) {
            // POULTRY (Cheap)
            case "DUCK", "TURKEY", "GOOSE" -> 5.0;
            
            // DOMESTIC (Medium)
            case "SHEEP", "GOAT", "PIG" -> 15.0;
            case "COW", "BUFFALO" -> 40.0;
            case "HORSE" -> 100.0; // Horses are expensive to ship!

            // LARGE / REGIONAL (Expensive & Heavy)
            case "DONKEY", "MULE" -> 60.0;
            case "YAK" -> 120.0;   // Needs cold storage
            case "CAMEL" -> 150.0; // Needs special height clearance

            default -> 20.0;
        };
    }
}