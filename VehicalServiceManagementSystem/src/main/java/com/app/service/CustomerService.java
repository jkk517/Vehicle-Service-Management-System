package com.app.service;

import java.util.List;

import com.app.dto.CustomerDto;
import com.app.entity.Customer;
public interface CustomerService {
	 CustomerDto saveCustomer(Customer customer);
	 List<CustomerDto> getAllCustomer();
	 CustomerDto getMyProfile(String email);
	 CustomerDto updateMyProfile(String email, Customer customer);
	 CustomerDto getCustomerById(Long id);
	// CustomerDto updateCustomer(Long id, Customer Customer);
	 void deleteCustomer(Long id);

}
