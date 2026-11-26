package com.medpro.medpro.service.validacoes.agendamento;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.time.temporal.TemporalAdjusters;

import org.junit.jupiter.api.Test;

import com.medpro.medpro.infra.exception.ValidacaoException;
import com.medpro.medpro.model.dto.DadosAgendamentoConsulta;

class ValidadoresHorarioTest {

    private final ValidadorHorarioFuncionamentoClinica funcionamento = new ValidadorHorarioFuncionamentoClinica();
    private final ValidadorHorarioAntecedencia antecedencia = new ValidadorHorarioAntecedencia();

    private static DadosAgendamentoConsulta em(LocalDateTime data) {
        return new DadosAgendamentoConsulta(null, 1L, data);
    }

    private static LocalDateTime proxima(DayOfWeek dia, int hora, int minuto) {
        return LocalDateTime.now().plusDays(1).with(TemporalAdjusters.next(dia)).withHour(hora).withMinute(minuto).withSecond(0).withNano(0);
    }

    @Test
    void funcionamento() {
        assertDoesNotThrow(() -> funcionamento.validar(em(proxima(DayOfWeek.MONDAY, 7, 0))));
        assertDoesNotThrow(() -> funcionamento.validar(em(proxima(DayOfWeek.SATURDAY, 18, 0))));
        assertThrows(ValidacaoException.class, () -> funcionamento.validar(em(proxima(DayOfWeek.SUNDAY, 10, 0))));
        assertThrows(ValidacaoException.class, () -> funcionamento.validar(em(proxima(DayOfWeek.MONDAY, 6, 59))));
        assertThrows(ValidacaoException.class, () -> funcionamento.validar(em(proxima(DayOfWeek.MONDAY, 18, 30)))); // terminaria 19:30
        assertThrows(ValidacaoException.class, () -> funcionamento.validar(em(proxima(DayOfWeek.MONDAY, 23, 30))));
    }

    @Test
    void antecedencia() {
        assertThrows(ValidacaoException.class, () -> antecedencia.validar(em(LocalDateTime.now().plusMinutes(10))));
        assertDoesNotThrow(() -> antecedencia.validar(em(LocalDateTime.now().plusMinutes(45))));
    }
}
