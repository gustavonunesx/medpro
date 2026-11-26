package com.medpro.medpro.service.validacoes.agendamento;

import java.time.LocalDateTime;

import org.springframework.stereotype.Component;

import com.medpro.medpro.infra.exception.ValidacaoException;
import com.medpro.medpro.model.dto.DadosAgendamentoConsulta;
import com.medpro.medpro.model.entity.Consulta;

// Duração fixa de 1h: a consulta precisa terminar no mesmo dia em que começa.
// O choque de horários usando essa duração é verificado nos validadores de médico/paciente.
@Component
public class ValidadorDuracaoConsulta implements ValidadorAgendamentoDeConsulta {

    @Override
    public void validar(DadosAgendamentoConsulta dados) {
        LocalDateTime fim = dados.data().plusMinutes(Consulta.DURACAO_MINUTOS);
        if (!fim.toLocalDate().equals(dados.data().toLocalDate())) {
            throw new ValidacaoException("A consulta tem duração fixa de 1 hora e deve terminar no mesmo dia");
        }
    }
}
