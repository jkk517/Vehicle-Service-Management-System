package com.app.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class ServiceRecordRequest {

    private LocalDate serviceDate;
    private String serviceType;
    private double cost;
    private String remarks;
    private Long vehicleId;
}