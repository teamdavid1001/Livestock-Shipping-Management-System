package com.pixelSolution.LoadingService.Entities;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "shipments")
public class Shipment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate bookingDate = LocalDate.now();
    private double tripDistance;
    private double totalCost; // Sum of all items

    // One Shipment contains MANY items (Cows, Ducks, etc.)
    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name = "shipment_id") // Creates a foreign key in the child table
    private List<ShipmentItem> items = new ArrayList<>();

    // Helper to add easily
    public void addItem(ShipmentItem item) {
        this.items.add(item);
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public LocalDate getBookingDate() { return bookingDate; }
    public void setBookingDate(LocalDate bookingDate) { this.bookingDate = bookingDate; }
    public double getTripDistance() { return tripDistance; }
    public void setTripDistance(double tripDistance) { this.tripDistance = tripDistance; }
    public double getTotalCost() { return totalCost; }
    public void setTotalCost(double totalCost) { this.totalCost = totalCost; }
    public List<ShipmentItem> getItems() { return items; }
    public void setItems(List<ShipmentItem> items) { this.items = items; }
}