package com.livestock.shipping_service.controller;


import com.livestock.shipping_service.Entities.Ship;
import com.livestock.shipping_service.service.ShipService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/ships")
// @CrossOrigin allows Angular (running on port 4200) to access this Java API
@CrossOrigin(origins = "*") // Allow EVERYONE (Simpler for testing)
public class ShipController {

    @Autowired
    private ShipService service;

    // POST http://localhost:8081/api/ships
    @PostMapping
    public Ship createShip(@RequestBody Ship ship) {
        return service.saveShip(ship);
    }

    // GET http://localhost:8081/api/ships
    @GetMapping
    public List<Ship> getShips() {
        return service.getAllShips();
    }
    // Inside ShipController.java in SHIPPING-SERVICE


    @GetMapping("/{id}")
    public ResponseEntity<Ship> getShipById(@PathVariable Long id) {
        return service.getShipById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}