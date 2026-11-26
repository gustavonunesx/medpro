package com.medpro.medpro.model.dto;

import java.time.LocalDateTime;

import com.medpro.medpro.enums.MotivoCancelamento;
import com.medpro.medpro.model.entity.Consulta;

public record DadosDetalhamentoConsulta(
    Long id,
    Long idPaciente,
    String paciente,
    Long idMedico,
    String medico,
    LocalDateTime data,
    boolean cancelada,
    MotivoCancelamento motivoCancelamento
) {

    public DadosDetalhamentoConsulta(Consulta c) {
        this(c.getId(), c.getPaciente().getId(), c.getPaciente().getNome(), c.getMedico().getId(),
                c.getMedico().getNome(), c.getData(), c.isCancelada(), c.getMotivoCancelamento());
    }
}
