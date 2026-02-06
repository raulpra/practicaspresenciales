package com.reparaciones.api.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class RepairInDto {
    private String technicianName;
    private double cost;
    private LocalDate entryDate;
    private boolean isWarranty;
    private String status;
    private long deviceId;
}
