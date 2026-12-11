package com.example.module07.dao;

import com.example.module07.model.Customer;
import javafx.collections.ObservableList;


public interface CustomerDao {
    void addCustomer(Customer customer);
    ObservableList<Customer> findAllCustomers();
    void updateCusomer(Customer customer);
    void deleteCustomer(int customerId);
}
