package com.app.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class ServiceRecordResponse {

    private Long serviceId;
    private LocalDate serviceDate;
    private String serviceType;
    private double cost;
    private String remarks;
    private Long vehicleId;
    private String vehicleNumber;
}