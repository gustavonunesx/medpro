package com.medpro.medpro.model.dto;

public record Paciente(
    String nome,
    String email,
    String telefone,
    String cpf,
    Endereco endereco
) {
    
}
