package com.medpro.medpro.model.dto;

import com.medpro.medpro.enums.Especialidade;

public record Medico(String nome, 
    String email,
    String crm,
    Especialidade especialidade,
    Endereco endereco
) {
    
}
