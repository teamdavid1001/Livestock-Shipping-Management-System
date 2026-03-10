package com.pixelSolution.LoadingService.Services;

import com.pixelSolution.LoadingService.Client.FinanceClient;
import com.pixelSolution.LoadingService.Client.ShippingClient;
import com.pixelSolution.LoadingService.DTO.DashboardStats;
import com.pixelSolution.LoadingService.Entities.Shipment;
import com.pixelSolution.LoadingService.Entities.ShipmentItem;
import com.pixelSolution.LoadingService.Enums.LivestockType;
import com.pixelSolution.LoadingService.Repositories.ShipmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class LoadingService {

    @Autowired
    private ShipmentRepository shipmentRepository; // We only use this now

    @Autowired
    private ShippingClient shippingClient;

    @Autowired
    private FinanceClient financeClient;

    /**
     * NEW: Saves a shipment containing multiple animals (Cows + Ducks + etc.)
     */
    public void saveShipment(Shipment shipment) {
        double totalTripCost = 0;

        // 1. Loop through the list of items (The Cart)
        for (ShipmentItem item : shipment.getItems()) {
            if (item.getQuantity() > 0) {
                // Calculate cost for ONE type (e.g., 10 Cows)
                Double itemCost = calculateQuote(
                        item.getType(),
                        item.getQuantity(),
                        shipment.getTripDistance()
                );

                // Save the cost into the item and add to total
                item.setItemCost(itemCost);
                totalTripCost += itemCost;
            }
        }

        // 2. Finalize the Parent Shipment
        shipment.setTotalCost(totalTripCost);
        shipment.setBookingDate(LocalDate.now());

        // 3. Save to DB (Cascade saves the items too)
        shipmentRepository.save(shipment);
    }

    /**
     * Helper Method: Calculates cost for one group of animals
     */
    public Double calculateQuote(LivestockType type, int quantity, double distance) {
        double validDistance = distance > 0 ? distance : 100.0;
        // Convert Enum to String for the Finance Service
        return financeClient.getCost(type.name(), quantity, validDistance);
    }

    /**
     * UPDATED: Returns list of Shipments (instead of LoadingEntities)
     */
    public List<Shipment> getHistory() {
        return shipmentRepository.findAll();
    }

    /**
     * UPDATED: Calculates stats from the new Shipment table
     */
    public DashboardStats getDashboardStats() {
        List<Shipment> all = shipmentRepository.findAll();

        long totalLoads = all.size();

        // Sum of total costs of all shipments
        double totalCost = all.stream().mapToDouble(Shipment::getTotalCost).sum();

        // Count total animals inside all items
        long totalAnimals = all.stream()
                .flatMap(shipment -> shipment.getItems().stream()) // Flatten the lists
                .mapToLong(ShipmentItem::getQuantity)
                .sum();

        return new DashboardStats(totalLoads, totalCost, totalAnimals);
    }
}