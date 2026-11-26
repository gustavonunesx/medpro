package com.medpro.medpro.service.validacoes.agendamento;

import org.springframework.stereotype.Component;

import com.medpro.medpro.infra.exception.ValidacaoException;
import com.medpro.medpro.model.dto.DadosAgendamentoConsulta;
import com.medpro.medpro.repository.MedicoRepository;

@Component
public class ValidadorMedicoAtivo implements ValidadorAgendamentoDeConsulta {

    private final MedicoRepository repository;

    public ValidadorMedicoAtivo(MedicoRepository repository) {
        this.repository = repository;
    }

    @Override
    public void validar(DadosAgendamentoConsulta dados) {
        if (dados.idMedico() == null) {
            return; // médico será escolhido automaticamente entre os ativos
        }
        var ativo = repository.findById(dados.idMedico()).map(m -> m.getAtivo()).orElse(false);
        if (!ativo) {
            throw new ValidacaoException("Consulta não pode ser agendada com médico inativo");
        }
    }
}
