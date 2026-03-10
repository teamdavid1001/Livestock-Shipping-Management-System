package com.livestock.shipping_service.service;

import com.livestock.shipping_service.Entities.Ship;
import com.livestock.shipping_service.Repostories.ShipRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ShipService {

    @Autowired
    private ShipRepository repository;

    // 1. Register a Ship
    public Ship saveShip(Ship ship) {
        return repository.save(ship);
    }

    // 2. Get All Ships
    public List<Ship> getAllShips() {
        return repository.findAll();
    }
    // Inside ShipService class
    public java.util.Optional<Ship> getShipById(Long id) {
        return repository.findById(id);
    }
}