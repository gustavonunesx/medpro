package com.medpro.medpro.service;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.medpro.medpro.infra.exception.ValidacaoException;
import com.medpro.medpro.model.dto.DadosAgendamentoConsulta;
import com.medpro.medpro.model.dto.DadosCancelamentoConsulta;
import com.medpro.medpro.model.dto.DadosDetalhamentoConsulta;
import com.medpro.medpro.model.entity.Consulta;
import com.medpro.medpro.model.entity.Medico;
import com.medpro.medpro.repository.ConsultaRepository;
import com.medpro.medpro.repository.MedicoRepository;
import com.medpro.medpro.repository.PacienteRepository;
import com.medpro.medpro.service.validacoes.agendamento.ValidadorAgendamentoDeConsulta;
import com.medpro.medpro.service.validacoes.cancelamento.ValidadorCancelamentoDeConsulta;

import jakarta.persistence.EntityNotFoundException;

@Service
public class AgendaDeConsultas {

    private final ConsultaRepository consultaRepository;
    private final MedicoRepository medicoRepository;
    private final PacienteRepository pacienteRepository;
    private final List<ValidadorAgendamentoDeConsulta> validadoresAgendamento;
    private final List<ValidadorCancelamentoDeConsulta> validadoresCancelamento;

    public AgendaDeConsultas(ConsultaRepository consultaRepository, MedicoRepository medicoRepository,
            PacienteRepository pacienteRepository, List<ValidadorAgendamentoDeConsulta> validadoresAgendamento,
            List<ValidadorCancelamentoDeConsulta> validadoresCancelamento) {
        this.consultaRepository = consultaRepository;
        this.medicoRepository = medicoRepository;
        this.pacienteRepository = pacienteRepository;
        this.validadoresAgendamento = validadoresAgendamento;
        this.validadoresCancelamento = validadoresCancelamento;
    }

    @Transactional
    public DadosDetalhamentoConsulta agendar(DadosAgendamentoConsulta dados) {
        var paciente = pacienteRepository.findById(dados.idPaciente()).orElseThrow(EntityNotFoundException::new);
        if (dados.idMedico() != null && !medicoRepository.existsById(dados.idMedico())) {
            throw new EntityNotFoundException();
        }

        validadoresAgendamento.forEach(v -> v.validar(dados));

        var consulta = new Consulta(escolherMedico(dados), paciente, dados.data());
        consultaRepository.save(consulta);
        return new DadosDetalhamentoConsulta(consulta);
    }

    @Transactional
    public void cancelar(DadosCancelamentoConsulta dados) {
        var consulta = consultaRepository.findById(dados.idConsulta()).orElseThrow(EntityNotFoundException::new);
        validadoresCancelamento.forEach(v -> v.validar(consulta));
        consulta.cancelar(dados.motivo());
    }

    private Medico escolherMedico(DadosAgendamentoConsulta dados) {
        if (dados.idMedico() != null) {
            return medicoRepository.getReferenceById(dados.idMedico());
        }
        var inicio = dados.data().minusMinutes(Consulta.DURACAO_MINUTOS);
        var fim = dados.data().plusMinutes(Consulta.DURACAO_MINUTOS);
        var livres = medicoRepository.findLivres(inicio, fim);
        if (livres.isEmpty()) {
            throw new ValidacaoException("Nenhum médico disponível nessa data/hora");
        }
        return livres.get(ThreadLocalRandom.current().nextInt(livres.size()));
    }
}
