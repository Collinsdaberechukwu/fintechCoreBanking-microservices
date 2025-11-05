package com.collinsd.accountsSer.mapper;

import com.collinsd.accountsSer.dto.CustomerDto;
import com.collinsd.accountsSer.entity.Customer;

public class  CustomerMapper {

    public static CustomerDto mapToCustomerDto(Customer customer, CustomerDto customerDto) {
        customerDto.setName(customer.getName());
        customerDto.setEmail(customer.getEmail());
        customerDto.setMobileNumber(String.valueOf(customer.getMobileNumber()));
        return customerDto;
    }

    public static Customer mapToCustomer(CustomerDto customerDto,Customer customer) {
        customer.setName(customerDto.getName());
        customer.setEmail(customerDto.getEmail());
        customer.setMobileNumber(String.valueOf(customerDto.getMobileNumber()));
        return customer;
    }
}
