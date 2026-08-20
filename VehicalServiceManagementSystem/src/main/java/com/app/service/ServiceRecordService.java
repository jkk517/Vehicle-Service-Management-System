package com.app.service;

import java.util.List;

import com.app.dto.ServiceRecordRequest;
import com.app.dto.ServiceRecordResponse;

public interface ServiceRecordService {

    ServiceRecordResponse saveServiceRecord(ServiceRecordRequest request);

    List<ServiceRecordResponse> getAllServiceRecords();

    ServiceRecordResponse getServiceRecordById(Long id);

    ServiceRecordResponse updateServiceRecord(Long id, ServiceRecordRequest request);

    void deleteServiceRecord(Long id);
}