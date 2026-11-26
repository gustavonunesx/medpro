package com.medpro.medpro.model.dto;

import com.medpro.medpro.model.entity.Endereco;
import com.medpro.medpro.model.entity.Paciente;

public record DadosDetalhamentoPaciente(Long id, String nome, String email, String telefone, String cpf,
        Endereco endereco, Boolean ativo) {

    public DadosDetalhamentoPaciente(Paciente p) {
        this(p.getId(), p.getNome(), p.getEmail(), p.getTelefone(), p.getCpf(), p.getEndereco(), p.getAtivo());
    }
}
