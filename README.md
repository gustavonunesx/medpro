# medpro

API REST de clínica (Spring Boot 4, Java 25, PostgreSQL, Flyway, JWT).

## Rodar localmente

```bash
docker compose up -d --build
```

API em `http://localhost:8080`.

## Usuário de teste (criado na migration V3)

- login: `admin@medpro.com`
- senha: `123456`

`POST /login` com `{"login": "...", "senha": "..."}` retorna `{"token": "..."}`.
Todas as outras rotas exigem o header `Authorization: Bearer <token>` (sem token: 401).

## Rotas

| Método | Rota | Descrição |
|---|---|---|
| POST | /login | autenticação (única rota pública) |
| POST/GET | /medicos | cadastrar / listar ativos (paginado) |
| GET/PUT/DELETE | /medicos/{id} | detalhar / atualizar / inativar |
| POST/GET | /pacientes | cadastrar / listar ativos (paginado) |
| GET/PUT/DELETE | /pacientes/{id} | detalhar / atualizar / inativar |
| POST | /consultas | agendar `{"idPaciente": 1, "idMedico": 1, "data": "2027-03-01T10:00"}` (idMedico opcional) |
| GET | /consultas | listar (paginado, ordenado por data) |
| GET | /consultas/{id} | detalhar |
| DELETE | /consultas | cancelar `{"idConsulta": 1, "motivo": "PACIENTE_DESISTIU"}` (`MEDICO_CANCELOU`, `OUTROS`) |

## Variáveis de ambiente

`DB_URL`, `DB_USER`, `DB_PASSWORD`, `JWT_SECRET`.
