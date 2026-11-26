package com.medpro.medpro.model.dto;

import com.medpro.medpro.enums.Especialidade;
import com.medpro.medpro.model.entity.Endereco;
import com.medpro.medpro.model.entity.Medico;

public record DadosDetalhamentoMedico(Long id, String nome, String email, String telefone, String crm,
        Especialidade especialidade, Endereco endereco, Boolean ativo) {

    public DadosDetalhamentoMedico(Medico m) {
        this(m.getId(), m.getNome(), m.getEmail(), m.getTelefone(), m.getCrm(), m.getEspecialidade(), m.getEndereco(), m.getAtivo());
    }
}
