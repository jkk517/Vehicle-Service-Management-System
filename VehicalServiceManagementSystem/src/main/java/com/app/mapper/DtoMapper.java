package com.app.mapper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.app.dto.CustomerDto;
import com.app.entity.Customer;
import com.app.entity.Users;
import com.app.repository.UsersRepository;

import lombok.RequiredArgsConstructor;

public class DtoMapper {

	public static CustomerDto customerToDto(Customer customer) {
		CustomerDto dto = new CustomerDto(customer.getCustomerId(), customer.getCustomerName(), customer.getEmail(),
				customer.getPhoneNumber(), customer.getAddress(), customer.getUser().getId());

		return dto;
	}

	public static Customer dtoToCustomer(CustomerDto dto, Users user) {

		Customer customer = new Customer(dto.getCustomerId(), dto.getCustomerName(), dto.getEmail(),
				dto.getPhoneNumber(), dto.getAddress(), user);

		return customer;
	}

}
