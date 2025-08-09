package com.mirian.nubank.dto;

import java.util.List;

import jakarta.validation.constraints.NotBlank;

public record CustomerDTO(
    @NotBlank(message = "Nome é obrigatório") String name,
    List<ContactDTO> contacts) {
}
