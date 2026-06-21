package org.northernarc.weeklyassignment3.service;

import org.northernarc.weeklyassignment3.model.Customer;

public interface CustomerService {
    Customer createCustomer(Customer customer);
    Customer getCustomerById(int id);
}