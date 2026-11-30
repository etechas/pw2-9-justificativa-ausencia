# API REST — Controle de Justificativas de Ausência

Projeto acadêmico da dupla Davi Ribeiro Calado e Eduardo Marassatti Sassone. API desenvolvida com Java, Spring Boot, Spring Data JPA e Microsoft SQL Server.

## Funcionalidades

Gerencia justificativas de ausência de alunos. No cadastro, calcula automaticamente a data final e define o status inicial como `EM_ANALISE`. A secretaria pode emitir parecer (`ACEITO` ou `RECUSADO`).

## Tecnologias

- Java 25
- Spring Boot 4.2.0
- Spring Web MVC
- Spring Data JPA / Hibernate
- Bean Validation
- Microsoft SQL Server e JDBC Driver
- Maven

## Estrutura

```text
demo/src/main/java/com/trabalho/demo/
├── DemoApplication.java
├── controller/JustificativaController.java
├── entity/JustificativaAusencia.java
├── exception/GlobalExceptionHandler.java
├── exception/ResourceNotFoundException.java
├── repository/JustificativaRepository.java
└── service/JustificativaService.java
```

## 1. Criar o banco

Abra o SQL Server Management Studio (SSMS) e execute `docs/sql/01-criar-banco-e-tabela.sql`. O script cria o banco `EscolaDB` e a tabela `justificativa_ausencia`.

A tabela é criada manualmente. O Hibernate usa `ddl-auto=validate` para validar o mapeamento sem criar ou alterar tabelas.

## 2. Configurar a conexão

Edite `demo/src/main/resources/application.properties` e informe o usuário e a senha do SQL Server. A senha pode ser definida pela variável de ambiente `DB_PASSWORD`. Se não for definida, substitua o valor de exemplo `SUA_SENHA_AQUI`.

Confirme que o SQL Server aceita conexões TCP/IP na porta `1433`.

## 3. Executar

No terminal, entre na pasta `demo`:

```bash
cd demo
```

Windows:
```bat
mvnw.cmd spring-boot:run
```

Linux/macOS:
```bash
./mvnw spring-boot:run
```

A API ficará em `http://localhost:8080`.

## 4. Endpoints

| Método | Rota | Descrição | Resposta |
|---|---|---|---|
| GET | `/api/justificativas` | Lista todas | 200 |
| GET | `/api/justificativas/{id}` | Busca por ID | 200 ou 404 |
| POST | `/api/justificativas` | Cadastra | 201 ou 400 |
| PUT | `/api/justificativas/{id}` | Atualiza dados | 200, 400 ou 404 |
| DELETE | `/api/justificativas/{id}` | Exclui | 204 ou 404 |
| PATCH | `/api/justificativas/{id}/parecer` | Registra parecer | 200, 400 ou 404 |

## 5. Exemplos para Postman

### Cadastrar — POST

`http://localhost:8080/api/justificativas`

Body → raw → JSON:
```json
{
  "matriculaAluno": "2026001",
  "motivo": "SAUDE",
  "dataInicio": "2026-11-20",
  "diasAfastamento": 5
}
```

A resposta terá `dataFim` como `2026-11-24` e `status` como `EM_ANALISE`. Não envie `id`, `dataFim` ou `status`.

### Listar — GET

`http://localhost:8080/api/justificativas`

### Consultar — GET

`http://localhost:8080/api/justificativas/1`

### Atualizar — PUT

`http://localhost:8080/api/justificativas/1`

```json
{
  "matriculaAluno": "2026001",
  "motivo": "TRABALHO",
  "dataInicio": "2026-11-21",
  "diasAfastamento": 3
}
```

A atualização recalcula `dataFim` e mantém o status atual.

### Parecer — PATCH

`http://localhost:8080/api/justificativas/1/parecer`

```json
{
  "status": "ACEITO"
}
```

O parecer só pode ser `ACEITO` ou `RECUSADO` e só pode ser aplicado enquanto o registro estiver `EM_ANALISE`.

### Excluir — DELETE

`http://localhost:8080/api/justificativas/1`

## 6. Regras e validações

- Matrícula obrigatória, com até 20 caracteres.
- Motivo: `SAUDE`, `TRABALHO`, `LUTO` ou `OUTRO`.
- Data de início obrigatória.
- Afastamento entre 1 e 365 dias.
- `dataFim = dataInicio + diasAfastamento - 1`.
- Todo cadastro começa com status `EM_ANALISE`.
- Parecer aceita somente `ACEITO` ou `RECUSADO`.
- Um registro que já recebeu parecer não pode receber outro.
- ID inexistente retorna 404.
- Dados inválidos ou regra de negócio violada retornam 400.

## 7. Teste rápido

1. Execute o script SQL.
2. Configure a senha no `application.properties`.
3. Inicie a aplicação.
4. Faça o POST de cadastro.
5. Faça GET para conferir a data final calculada.
6. Faça PATCH para registrar o parecer.
7. Tente enviar outro parecer para o mesmo registro: deve retornar 400.
8. Consulte um ID inexistente: deve retornar 404.

A coleção de requisições está em `docs/postman/Justificativas.postman_collection.json`.
