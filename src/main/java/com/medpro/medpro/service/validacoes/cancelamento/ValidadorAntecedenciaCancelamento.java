package com.medpro.medpro.service.validacoes.cancelamento;

import java.time.Duration;
import java.time.LocalDateTime;

import org.springframework.stereotype.Component;

import com.medpro.medpro.infra.exception.ValidacaoException;
import com.medpro.medpro.model.entity.Consulta;

@Component
public class ValidadorAntecedenciaCancelamento implements ValidadorCancelamentoDeConsulta {

    @Override
    public void validar(Consulta consulta) {
        var horas = Duration.between(LocalDateTime.now(), consulta.getData()).toMinutes() / 60.0;
        if (horas < 24) {
            throw new ValidacaoException("Consulta só pode ser cancelada com antecedência mínima de 24 horas");
        }
    }
}
