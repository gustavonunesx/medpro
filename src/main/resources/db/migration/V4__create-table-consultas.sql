create table consultas (
    id bigserial primary key,
    medico_id bigint not null references medicos(id),
    paciente_id bigint not null references pacientes(id),
    data_hora timestamp not null,
    motivo_cancelamento varchar(100)
);
