package com.pixelshipSolution.finance_service.Services;


import com.pixelshipSolution.finance_service.Entities.Invoice;
import com.pixelshipSolution.finance_service.Repositories.InvoiceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;


@Service
public class CostService {

    @Autowired
    private InvoiceRepository repository;

    private final Map<String, Double> PRICE_LIST = new HashMap<>();

    public CostService() {
        PRICE_LIST.put("COW", 150.0);
        PRICE_LIST.put("SHEEP", 80.0);
        PRICE_LIST.put("PIG", 100.0);
    }

    public Double calculateAndSave(String type, int quantity, double distance) {
        
        // 1. BUSINESS LOGIC (The Math)
        Double pricePerHead = PRICE_LIST.getOrDefault(type.toUpperCase(), 0.0);
        double livestockCost = pricePerHead * quantity;
        double transportCost = distance * 5.0; // $5 per km
        double totalCost = livestockCost + transportCost;

        // 2. PERSISTENCE LOGIC (The Database)
        Invoice invoice = new Invoice();
        invoice.setLivestockType(type);
        invoice.setQuantity(quantity);
        invoice.setDistance(distance);
        invoice.setTotalAmount(totalCost);
        invoice.setInvoiceDate(LocalDateTime.now());

        repository.save(invoice);
        
        System.out.println("Service Layer: Calculated & Saved $" + totalCost);
        
        return totalCost;
    }
}