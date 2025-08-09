package com.mirian.nubank.dto;

import com.mirian.nubank.model.BaseContact;

import jakarta.validation.constraints.NotBlank;

public record ContactRequestDTO(
    @NotBlank(message = "Telefone é obrigatório") String telephone,
    @NotBlank(message = "Telefone é obrigatório") String email,
    @NotBlank(message = "Id do cliente é obrigatório") Long customerId)
    implements BaseContact {
}
