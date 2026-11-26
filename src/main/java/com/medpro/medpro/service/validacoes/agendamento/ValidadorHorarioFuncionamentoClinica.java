package com.medpro.medpro.service.validacoes.agendamento;

import java.time.DayOfWeek;
import java.time.LocalTime;

import org.springframework.stereotype.Component;

import com.medpro.medpro.infra.exception.ValidacaoException;
import com.medpro.medpro.model.dto.DadosAgendamentoConsulta;
import com.medpro.medpro.model.entity.Consulta;

// Segunda a sábado, 07:00 às 19:00. Como a consulta dura 1h, o último início possível é 18:00.
@Component
public class ValidadorHorarioFuncionamentoClinica implements ValidadorAgendamentoDeConsulta {

    private static final LocalTime ABERTURA = LocalTime.of(7, 0);
    private static final LocalTime ULTIMO_INICIO = LocalTime.of(19, 0).minusMinutes(Consulta.DURACAO_MINUTOS);

    @Override
    public void validar(DadosAgendamentoConsulta dados) {
        var data = dados.data();
        var horario = data.toLocalTime();
        var domingo = data.getDayOfWeek() == DayOfWeek.SUNDAY;

        if (domingo || horario.isBefore(ABERTURA) || horario.isAfter(ULTIMO_INICIO)) {
            throw new ValidacaoException("Consulta fora do horário de funcionamento da clínica (segunda a sábado, das 07:00 às 19:00)");
        }
    }
}
