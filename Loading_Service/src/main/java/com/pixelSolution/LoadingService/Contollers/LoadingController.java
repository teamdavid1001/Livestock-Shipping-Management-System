package com.pixelSolution.LoadingService.Contollers;

import com.pixelSolution.LoadingService.Entities.Shipment;
import com.pixelSolution.LoadingService.Services.LoadingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/loading")
public class LoadingController {

    @Autowired
    private LoadingService service;

    @PostMapping
    public ResponseEntity<?> createLoad(@RequestBody Shipment shipment) {
        try {
            // Updated to use the new Service method
            service.saveShipment(shipment);
            return ResponseEntity.ok("Shipment Created Successfully with ID: " + shipment.getId());
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}