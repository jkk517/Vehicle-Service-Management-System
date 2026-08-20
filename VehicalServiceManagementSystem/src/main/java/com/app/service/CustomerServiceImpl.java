package com.app.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.app.dto.CustomerDto;
import com.app.entity.Customer;
import com.app.entity.Role;
import com.app.entity.Users;
import com.app.mapper.DtoMapper;
import com.app.repository.CustomerRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;
    private final PasswordEncoder passwordEncoder;
    
    

    @Override
    public CustomerDto saveCustomer(Customer customer) {
    		Users user = new Users();
    		user.setEmail(customer.getEmail());
    		user.setPassword(passwordEncoder.encode(customer.getEmail().substring(0, 4)+"123") );
    		user.setRole(Role.CUSTOMER);
    		customer.setUser(user);
        customer= customerRepository.save(customer);
        
       return DtoMapper.customerToDto(customer);
    }

    @Override
    public List<CustomerDto> getAllCustomer() {
    	
        List<Customer> customerList= customerRepository.findAll();
        List<CustomerDto> customerDtoList=new ArrayList<CustomerDto>();
        
        for (Customer customer : customerList) {
        	
        		//CustomerDto dto= new CustomerDto(customer.getCustomerId(),customer.getCustomerName(), customer.getEmail(), customer.getPhoneNumber(), customer.getAddress(), customer.getUser().getId());
        		customerDtoList.add(DtoMapper.customerToDto(customer));
		}
        
        return customerDtoList;
        
        
    }

    @Override
    public CustomerDto getCustomerById(Long id) {
        Customer customer= customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer Not Found"));
        
        return DtoMapper.customerToDto(customer);
    }
    @Override
    public CustomerDto getMyProfile(String email) {

        Customer customer = customerRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("Customer not found"));

        return DtoMapper.customerToDto(customer);
    }
    @Override
    public CustomerDto updateMyProfile(String email, Customer customer) {

        Customer existing = customerRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("Customer not found"));

        existing.setCustomerName(customer.getCustomerName());
        existing.setPhoneNumber(customer.getPhoneNumber());
        existing.setAddress(customer.getAddress());

        customerRepository.save(existing);

        return DtoMapper.customerToDto(existing);
    }

  //  @Override
 /*   public CustomerDto updateCustomer(Long id, Customer customer) {
    	 Customer existing= customerRepository.findById(id)
                 .orElseThrow(() -> new RuntimeException("Customer Not Found"));
       
        existing.setCustomerName(customer.getCustomerName());
        existing.setEmail(customer.getEmail());
        existing.setPhoneNumber(customer.getPhoneNumber());
        existing.setAddress(customer.getAddress());
        customer= customerRepository.save(existing);
        
        return DtoMapper.customerToDto(customer);
    }*/

    @Override
    public void deleteCustomer(Long id) {
        customerRepository.deleteById(id);
    }
}