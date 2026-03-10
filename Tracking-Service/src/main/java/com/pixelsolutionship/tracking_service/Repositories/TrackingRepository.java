package com.pixelsolutionship.tracking_service.Repositories;

import com.pixelsolutionship.tracking_service.Enities.Tracking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TrackingRepository extends JpaRepository<Tracking, Long> {
    // We need to find history for a specific ship
    List<Tracking> findByShipId(Long shipId);
}