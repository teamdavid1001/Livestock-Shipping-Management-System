package com.livestock.shipping_service.Repostories;


import com.livestock.shipping_service.Entities.Ship;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ShipRepository extends JpaRepository<Ship, Long> {
    // That's it!
    // JpaRepository gives us save(), findAll(), findById(), delete() for FREE.
    // No SQL needed.
}