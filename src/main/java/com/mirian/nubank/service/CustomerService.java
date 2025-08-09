package com.mirian.nubank.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mirian.nubank.dto.CustomerDTO;
import com.mirian.nubank.exception.CustomerNotFound;
import com.mirian.nubank.mapper.ContactMapper;
import com.mirian.nubank.model.Contact;
import com.mirian.nubank.model.Customer;
import com.mirian.nubank.repository.CustomerRepository;

@Service
public class CustomerService {

  @Autowired
  private CustomerRepository customerRepository;

  public Customer create(CustomerDTO body) {
    Customer newCustomer = new Customer();
    newCustomer.setName(body.name());

    if (body.contacts() != null && !body.contacts().isEmpty()) {
      List<Contact> contacts = body.contacts()
          .stream()
          .map(c -> ContactMapper.toEntity(c, newCustomer))
          .collect(Collectors.toList());
      newCustomer.setContacts(contacts);
    }
    return customerRepository.save(newCustomer);
  }

  public List<Customer> getAll() {
    return customerRepository.findAll();
  }

  public Customer getOne(Long customerId) {
    return customerRepository.findById(customerId)
        .orElseThrow(() -> new CustomerNotFound(customerId));
  }

  public List<Contact> getContactsByClient(Long customerId) {
    Customer customer = getOne(customerId);
    return customer.getContacts();
  }

  public Customer update(Long customerId, CustomerDTO body) {
    Customer customer = getOne(customerId);
    customer.setName(body.name());
    return customerRepository.save(customer);
  }

  public Customer delete(Long customerId) {
    Customer customer = getOne(customerId);
    customerRepository.delete(customer);
    return customer;
  }
}
