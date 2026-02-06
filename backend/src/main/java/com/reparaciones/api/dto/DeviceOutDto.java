package com.reparaciones.api.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class DeviceOutDto {
    private long id;
    private String brand;
    private String model;
    private int purchaseYear;
    private LocalDate acquisitionDate;
    private boolean isRecycled;
}
