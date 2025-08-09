package com.mirian.nubank.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mirian.nubank.model.Contact;

@Repository
public interface ContactRepository extends JpaRepository<Contact, Long> {

}
