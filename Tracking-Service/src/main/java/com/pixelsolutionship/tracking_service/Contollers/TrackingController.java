package com.pixelsolutionship.tracking_service.Contollers;

import com.pixelsolutionship.tracking_service.Enities.Tracking;
import com.pixelsolutionship.tracking_service.Repositories.TrackingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/tracking")
public class TrackingController {

    @Autowired
    private TrackingRepository repository;

    // 1. Simulating a GPS Signal (IoT Device sends this)
    @PostMapping
    public Tracking updateLocation(@RequestBody Tracking tracking) {
        tracking.setTimestamp(LocalDateTime.now());
        return repository.save(tracking);
    }

    // 2. Get Location History for a Ship (For the Map)
    @GetMapping("/{shipId}")
    public List<Tracking> getHistory(@PathVariable Long shipId) {
        return repository.findByShipId(shipId);
    }
}