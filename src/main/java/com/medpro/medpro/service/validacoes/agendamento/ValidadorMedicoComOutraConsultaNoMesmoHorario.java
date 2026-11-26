package com.medpro.medpro.service.validacoes.agendamento;

import org.springframework.stereotype.Component;

import com.medpro.medpro.infra.exception.ValidacaoException;
import com.medpro.medpro.model.dto.DadosAgendamentoConsulta;
import com.medpro.medpro.model.entity.Consulta;
import com.medpro.medpro.repository.ConsultaRepository;

// Como cada consulta dura 1h, qualquer consulta do médico que comece a menos de 1h
// (antes ou depois) do horário pedido ocupa o mesmo horário.
@Component
public class ValidadorMedicoComOutraConsultaNoMesmoHorario implements ValidadorAgendamentoDeConsulta {

    private final ConsultaRepository repository;

    public ValidadorMedicoComOutraConsultaNoMesmoHorario(ConsultaRepository repository) {
        this.repository = repository;
    }

    @Override
    public void validar(DadosAgendamentoConsulta dados) {
        if (dados.idMedico() == null) {
            return; // o serviço só escolhe médicos livres
        }
        var inicio = dados.data().minusMinutes(Consulta.DURACAO_MINUTOS);
        var fim = dados.data().plusMinutes(Consulta.DURACAO_MINUTOS);
        if (repository.medicoOcupado(dados.idMedico(), inicio, fim)) {
            throw new ValidacaoException("Médico já possui outra consulta agendada nesse horário");
        }
    }
}
