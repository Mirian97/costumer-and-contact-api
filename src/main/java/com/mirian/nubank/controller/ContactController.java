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

import com.mirian.nubank.dto.ContactRequestDTO;
import com.mirian.nubank.model.Contact;
import com.mirian.nubank.service.ContactService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/contacts")
public class ContactController {

  @Autowired
  private ContactService contactService;

  @GetMapping
  public ResponseEntity<List<Contact>> getAll() {
    return ResponseEntity.ok().body(contactService.getAll());
  }

  @GetMapping("/{contactId}")
  public ResponseEntity<Contact> getOne(@PathVariable Long contactId) {
    return ResponseEntity.ok().body(contactService.getOne(contactId));
  }

  @PostMapping
  public ResponseEntity<Contact> create(@RequestBody @Valid ContactRequestDTO dto) {
    return ResponseEntity.status(HttpStatus.CREATED).body(contactService.create(dto));
  }

  @PutMapping("/{contactId}")
  public ResponseEntity<Contact> update(@PathVariable Long contactId, @RequestBody ContactRequestDTO dto) {
    return ResponseEntity.ok().body(contactService.update(contactId, dto));
  }

  @DeleteMapping("/{contactId}")
  public ResponseEntity<Contact> delete(@PathVariable Long contactId) {
    contactService.delete(contactId);
    return ResponseEntity.noContent().build();
  }
}
