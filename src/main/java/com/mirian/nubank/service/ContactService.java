package com.mirian.nubank.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mirian.nubank.dto.ContactRequestDTO;
import com.mirian.nubank.exception.ContactNotFound;
import com.mirian.nubank.mapper.ContactMapper;
import com.mirian.nubank.model.Contact;
import com.mirian.nubank.model.Customer;
import com.mirian.nubank.repository.ContactRepository;

@Service
public class ContactService {

  @Autowired
  private ContactRepository contactRepository;

  @Autowired
  private CustomerService customerService;

  public Contact create(ContactRequestDTO dto) {
    Customer customer = customerService.getOne(dto.customerId());
    return contactRepository.save(ContactMapper.toEntity(dto, customer));
  }

  public List<Contact> getAll() {
    return contactRepository.findAll();
  }

  public Contact getOne(Long contactId) {
    return contactRepository.findById(contactId)
        .orElseThrow(() -> new ContactNotFound(contactId));
  }

  public Contact update(Long contactId, ContactRequestDTO dto) {
    Contact contact = getOne(contactId);
    contact.setEmail(dto.email());
    contact.setTelephone(dto.telephone());
    return contactRepository.save(contact);
  }

  public Contact delete(Long contactId) {
    Contact contact = getOne(contactId);
    contactRepository.delete(contact);
    return contact;
  }
}
