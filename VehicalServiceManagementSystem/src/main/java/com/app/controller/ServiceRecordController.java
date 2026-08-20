package com.app.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.app.dto.ServiceRecordRequest;
import com.app.dto.ServiceRecordResponse;
import com.app.service.ServiceRecordService;

@RestController
@RequestMapping("/api/service-records")
public class ServiceRecordController {

    private final ServiceRecordService serviceRecordService;

    public ServiceRecordController(ServiceRecordService serviceRecordService) {
        this.serviceRecordService = serviceRecordService;
    }

    @PostMapping
    public ServiceRecordResponse saveServiceRecord(
            @RequestBody ServiceRecordRequest request) {

        return serviceRecordService.saveServiceRecord(request);
    }

    @GetMapping
    public List<ServiceRecordResponse> getAllServiceRecords() {
        return serviceRecordService.getAllServiceRecords();
    }

    @GetMapping("/{id}")
    public ServiceRecordResponse getServiceRecordById(@PathVariable Long id) {
        return serviceRecordService.getServiceRecordById(id);
    }

    @PutMapping("/{id}")
    public ServiceRecordResponse updateServiceRecord(
            @PathVariable Long id,
            @RequestBody ServiceRecordRequest request) {

        return serviceRecordService.updateServiceRecord(id, request);
    }

    @DeleteMapping("/{id}")
    public String deleteServiceRecord(@PathVariable Long id) {
        serviceRecordService.deleteServiceRecord(id);
        return "Service Record Deleted Successfully";
    }
}