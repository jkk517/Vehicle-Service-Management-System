package com.vehicleservicemanagementsystem.service;

import java.util.List;
import com.vehicleservicemanagementsystem.entity.ServiceRecord;

public interface ServiceRecordService {

    ServiceRecord saveServiceRecord(ServiceRecord serviceRecord);

    List<ServiceRecord> getAllServiceRecords();

    ServiceRecord getServiceRecordById(Long id);

    ServiceRecord updateServiceRecord(Long id, ServiceRecord serviceRecord);

    void deleteServiceRecord(Long id);
}