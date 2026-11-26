create table usuarios (
    id bigserial primary key,
    login varchar(100) not null unique,
    senha varchar(255) not null
);

-- usuário de teste: login admin@medpro.com / senha 123456 (hash BCrypt)
insert into usuarios (login, senha) values ('admin@medpro.com', '$2a$10$8i9HkZCVLpnGaQZIMZ9o.OSCW8EqmPDmYd50VyGdRONhePWaLXdHa');
