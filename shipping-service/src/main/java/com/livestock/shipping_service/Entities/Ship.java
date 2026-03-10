package com.livestock.shipping_service.Entities;

import jakarta.persistence.
        *;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity // Tells Hibernate: "Make a table out of this class"
@Table(name = "ships") // The table name in MySQL will be 'ships'
@Data // Lombok: Generates Getters, Setters, toString
@NoArgsConstructor // Generates empty constructor (Required by JPA)
@AllArgsConstructor // Generates constructor with all arguments
public class Ship {

    @Id // Primary Key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-Increment (1, 2, 3...)
    private Long id;

    @Column(nullable = false, unique = true) // Name cannot be null and must be unique
    private String name;

    @Column(nullable = false) // Capacity is mandatory
    private int capacity;

    private String status; // DOCKED, SAILING, MAINTENANCE
}