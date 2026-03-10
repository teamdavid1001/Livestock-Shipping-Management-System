package com.pixelSolution.LoadingService.Entities;

import com.pixelSolution.LoadingService.Enums.LivestockType;
import jakarta.persistence.*;

@Entity
@Table(name = "shipment_items")
public class ShipmentItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private LivestockType type; // The Animal (e.g. COW)

    private int quantity;       // How many (e.g. 50)
    private double itemCost;    // Cost for this specific batch

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public LivestockType getType() { return type; }
    public void setType(LivestockType type) { this.type = type; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public double getItemCost() { return itemCost; }
    public void setItemCost(double itemCost) { this.itemCost = itemCost; }
}