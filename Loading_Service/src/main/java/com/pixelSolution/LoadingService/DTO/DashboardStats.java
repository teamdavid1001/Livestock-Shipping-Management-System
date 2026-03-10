package com.pixelSolution.LoadingService.DTO;

public class DashboardStats {
    private long totalLoads;
    private double totalCost;
    private long totalAnimals;

    // Constructor, Getters, Setters
    public DashboardStats(long totalLoads, double totalCost, long totalAnimals) {
        this.totalLoads = totalLoads;
        this.totalCost = totalCost;
        this.totalAnimals = totalAnimals;
    }

    // ... generate getters for all 3 fields
}