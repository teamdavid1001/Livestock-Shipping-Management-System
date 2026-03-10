package com.pixelSolution.LoadingService.DTO;

import com.pixelSolution.LoadingService.Entities.ShipmentItem;
import java.util.List;

public class ShipmentFormWrapper {
    private double tripDistance;
    private List<ShipmentItem> items;

    public double getTripDistance() { return tripDistance; }
    public void setTripDistance(double tripDistance) { this.tripDistance = tripDistance; }
    public List<ShipmentItem> getItems() { return items; }
    public void setItems(List<ShipmentItem> items) { this.items = items; }
}