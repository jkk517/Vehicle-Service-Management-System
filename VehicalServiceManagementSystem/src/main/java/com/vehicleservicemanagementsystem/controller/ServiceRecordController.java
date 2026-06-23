package com.vehicleservicemanagementsystem.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.vehicleservicemanagementsystem.entity.ServiceRecord;
import com.vehicleservicemanagementsystem.service.ServiceRecordService;

@RestController
@RequestMapping("/service-records")
public class ServiceRecordController {

    private final ServiceRecordService serviceRecordService;

    public ServiceRecordController(ServiceRecordService serviceRecordService) {
        this.serviceRecordService = serviceRecordService;
    }

    @PostMapping
    public ServiceRecord saveServiceRecord(@RequestBody ServiceRecord serviceRecord) {
        return serviceRecordService.saveServiceRecord(serviceRecord);
    }

    @GetMapping
    public List<ServiceRecord> getAllServiceRecords() {
        return serviceRecordService.getAllServiceRecords();
    }

    @GetMapping("/{id}")
    public ServiceRecord getServiceRecordById(@PathVariable Long id) {
        return serviceRecordService.getServiceRecordById(id);
    }

    @PutMapping("/{id}")
    public ServiceRecord updateServiceRecord(@PathVariable Long id,
                                             @RequestBody ServiceRecord serviceRecord) {
        return serviceRecordService.updateServiceRecord(id, serviceRecord);
    }

    @DeleteMapping("/{id}")
    public String deleteServiceRecord(@PathVariable Long id) {
        serviceRecordService.deleteServiceRecord(id);
        return "Service Record Deleted Successfully";
    }
}