package com.mirian.nubank.dto;

import com.mirian.nubank.model.BaseContact;
import com.mirian.nubank.model.Customer;

import jakarta.validation.constraints.NotBlank;

public record ContactDTO(
    @NotBlank(message = "Telefone é obrigatório") String telephone,
    @NotBlank(message = "Email é obrigatório") String email,
    Customer customer)
    implements BaseContact {
}
