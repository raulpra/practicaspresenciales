package com.reparaciones.api.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class DeviceInDto {
    private String brand;
    private String model;
    private int purchaseYear;
    private LocalDate acquisitionDate;
    private boolean isRecycled;
}
