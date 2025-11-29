package ua.hillel.hw39.dao;

import ua.hillel.hw39.model.Customer;

import java.util.List;

public interface CustomerDao {

    List<Customer> findAll();

    Customer findById(Long id);

    void save(Customer customer);

    void update(Customer customer);

    void deleteById(Long id);
}