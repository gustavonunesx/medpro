package com.medpro.medpro.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.medpro.medpro.model.entity.Medico;

public interface MedicoRepository extends JpaRepository<Medico, Long> {

    Page<Medico> findAllByAtivoTrue(Pageable paginacao);

    // médicos ativos sem consulta (não cancelada) que se sobreponha ao intervalo informado
    @Query("""
            select m from Medico m
            where m.ativo = true
            and m.id not in (
                select c.medico.id from Consulta c
                where c.data > :inicio and c.data < :fim
                and c.motivoCancelamento is null
            )
            """)
    List<Medico> findLivres(LocalDateTime inicio, LocalDateTime fim);
}
