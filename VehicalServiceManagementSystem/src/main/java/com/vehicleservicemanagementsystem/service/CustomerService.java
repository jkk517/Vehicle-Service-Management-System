package com.vehicleservicemanagementsystem.service;

import java.util.List;
import com.vehicleservicemanagementsystem.entity.Customer;
public interface CustomerService {
	 Customer saveCustomer(Customer customer);
	 List<Customer> getAllCustomer();
	 Customer getCustomerById(Long id);
	 Customer updateCustomer(Long id, Customer Customer);
	 void deleteCustomer(Long id);

}
