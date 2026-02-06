package com.reparaciones.api.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity(name = "repairs")
public class Repair {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name = "technician_name", nullable = false)
    private String technicianName;

    @Column(nullable = false)
    private double cost;

    @Column(name = "entry_date")
    private LocalDate entryDate;

    @Column(name = "is_warranty")
    private boolean isWarranty;

    @Column(nullable = false)
    private String status; // PENDING, COMPLETED, etc.

    @ManyToOne
    @JoinColumn(name = "device_id")
    private Device device;
}
