package com.medpro.medpro.repository;

import java.time.LocalDateTime;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.medpro.medpro.model.entity.Consulta;

public interface ConsultaRepository extends JpaRepository<Consulta, Long> {

    boolean existsByPacienteIdAndDataBetweenAndMotivoCancelamentoIsNull(Long idPaciente, LocalDateTime inicio, LocalDateTime fim);

    @Query("""
            select count(c) > 0 from Consulta c
            where c.medico.id = :idMedico
            and c.data > :inicio and c.data < :fim
            and c.motivoCancelamento is null
            """)
    boolean medicoOcupado(Long idMedico, LocalDateTime inicio, LocalDateTime fim);
}
