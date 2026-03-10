package com.pixelsolutionship.tracking_service.Enities;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "tracking_records")
public class Tracking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long shipId;

    private double latitude;   // e.g., 18.944

    private double longitude;  // e.g., 72.823

    private String status;     // "SAILING", "DOCKED", "DELAYED"

    private LocalDateTime timestamp; // When signal was received

    // -------------------- Constructors --------------------

    // No-args constructor (required by JPA)
    public Tracking() {
    }

    // All-args constructor
    public Tracking(Long id, Long shipId, double latitude, double longitude,
                    String status, LocalDateTime timestamp) {
        this.id = id;
        this.shipId = shipId;
        this.latitude = latitude;
        this.longitude = longitude;
        this.status = status;
        this.timestamp = timestamp;
    }

    // -------------------- Getters --------------------

    public Long getId() {
        return id;
    }

    public Long getShipId() {
        return shipId;
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public String getStatus() {
        return status;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    // -------------------- Setters --------------------

    public void setId(Long id) {
        this.id = id;
    }

    public void setShipId(Long shipId) {
        this.shipId = shipId;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    // -------------------- toString --------------------

    @Override
    public String toString() {
        return "Tracking{" +
                "id=" + id +
                ", shipId=" + shipId +
                ", latitude=" + latitude +
                ", longitude=" + longitude +
                ", status='" + status + '\'' +
                ", timestamp=" + timestamp +
                '}';
    }
}
