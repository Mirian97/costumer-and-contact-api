package com.mirian.nubank.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mirian.nubank.dto.CustomerDTO;
import com.mirian.nubank.model.Contact;
import com.mirian.nubank.model.Customer;
import com.mirian.nubank.service.CustomerService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/customers")
public class CustomerController {

  @Autowired
  private CustomerService customerService;

  @GetMapping
  public ResponseEntity<List<Customer>> getAll() {
    return ResponseEntity.ok().body(customerService.getAll());
  }

  @GetMapping("/{customerId}/contacts")
  public ResponseEntity<List<Contact>> getContacts(@PathVariable Long customerId) {
    return ResponseEntity.ok().body(customerService.getContactsByClient(customerId));
  }

  @PostMapping
  public ResponseEntity<Customer> create(@RequestBody @Valid CustomerDTO dto) {
    return ResponseEntity
        .status(HttpStatus.CREATED)
        .body(customerService.create(dto));
  }

  @PutMapping("/{customerId}")
  public ResponseEntity<Customer> update(@PathVariable Long customerId, @RequestBody CustomerDTO dto) {
    return ResponseEntity.ok().body(customerService.update(customerId, dto));
  }

  @DeleteMapping("/{customerId}")
  public ResponseEntity<Void> update(@PathVariable Long customerId) {
    customerService.delete(customerId);
    return ResponseEntity.noContent().build();
  }
}
