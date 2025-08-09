package com.mirian.nubank.mapper;

import com.mirian.nubank.dto.ContactDTO;
import com.mirian.nubank.model.BaseContact;
import com.mirian.nubank.model.Contact;
import com.mirian.nubank.model.Customer;

public class ContactMapper {

  static public Contact toEntity(BaseContact dto, Customer customer) {
    Contact contact = new Contact();
    contact.setTelephone(dto.telephone());
    contact.setEmail(dto.email());
    contact.setCustomer(customer);
    return contact;
  }

  static public ContactDTO toDTO(Contact contact) {
    return new ContactDTO(contact.getTelephone(), contact.getEmail(), contact.getCustomer());
  }
}
