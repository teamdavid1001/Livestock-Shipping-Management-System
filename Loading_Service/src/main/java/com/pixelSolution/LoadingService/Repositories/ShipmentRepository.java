package com.pixelSolution.LoadingService.Repositories;

import com.pixelSolution.LoadingService.Entities.Shipment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ShipmentRepository extends JpaRepository<Shipment, Long> {
}