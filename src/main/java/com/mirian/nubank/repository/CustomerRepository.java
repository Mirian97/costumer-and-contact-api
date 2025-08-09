package com.mirian.nubank.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mirian.nubank.model.Customer;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {

}
