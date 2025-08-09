package com.mirian.nubank.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.NOT_FOUND)
public class ContactNotFound extends RuntimeException {

  public ContactNotFound(String message) {
    super(message);
  }

  public ContactNotFound(Long id) {
    super("Contact id " + id + " not found");
  }
}
