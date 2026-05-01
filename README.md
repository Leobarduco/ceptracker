# cep-tracker-api

API REST em Java 17 com Spring Boot 3 para consulta de CEP em uma API externa mockada com WireMock. Cada consulta é persistida em PostgreSQL com horário, CEP, dados retornados e status da operação.

## Tecnologias

- Java 17
- Spring Boot 3
- Spring Web
- Spring Data JPA
- PostgreSQL
- Flyway
- WireMock
- Docker Compose
- JUnit 5 e Mockito
- Swagger/OpenAPI

## Desenho de solução

```mermaid
flowchart LR
    Client[Cliente HTTP] --> Controller[Controllers REST]
    Controller --> UseCase[Use Cases]
    UseCase --> CepGateway[CepGateway]
    UseCase --> LogGateway[ConsultaCepLogGateway]
    CepGateway --> WireMock[WireMock API CEP]
    LogGateway --> JPA[Spring Data JPA]
    JPA --> Postgres[(PostgreSQL)]
```

A aplicação segue uma organização inspirada em Clean Architecture/Hexagonal Architecture:

- `controller`: entrada HTTP e conversão de resposta.
- `usecase`: orquestração da regra de negócio.
- `domain`: modelos e validações centrais.
- `gateway`: contratos para integração externa e persistência.
- `gateway.client`: implementação do cliente HTTP para API mockada.
- `repository` e `entity`: persistência com JPA.
- `mapper`: conversões entre camadas.
- `exception`: exceções de negócio e tratamento global.
- `config`: beans e configuração de OpenAPI.

## Princípios SOLID aplicados

- **S - Single Responsibility Principle**: controllers apenas recebem requisições e devolvem respostas, como `CepController` e `ConsultaCepLogController`. A regra de negócio fica nos use cases, como `ConsultarCepUseCase`.
- **O - Open/Closed Principle**: a aplicação pode trocar a origem dos dados de CEP criando outra implementação de `CepGateway`, sem alterar a use case principal.
- **I - Interface Segregation Principle**: os contratos são pequenos e específicos. `CepGateway` cuida da busca externa de CEP, enquanto `ConsultaCepLogGateway` cuida do histórico de consultas.
- **D - Dependency Inversion Principle**: `ConsultarCepUseCase` depende das abstrações `CepGateway` e `ConsultaCepLogGateway`, não diretamente de WireMock, JPA ou PostgreSQL.

O princípio **L - Liskov Substitution Principle** não aparece de forma explícita porque o projeto não usa hierarquias de herança relevantes. A escolha foi favorecer composição e interfaces simples.

## Como subir dependências com Docker

Crie um arquivo `.env` a partir do exemplo, se ele ainda não existir:

```bash
cp .env.example .env
```

No Windows PowerShell:

```powershell
Copy-Item .env.example .env
```

```bash
docker compose up -d
```

Serviços:

- PostgreSQL: `localhost:5432`
- WireMock: `http://localhost:8089`

As portas do Docker Compose ficam vinculadas a `127.0.0.1`, ou seja, expostas apenas localmente na máquina.

Mappings disponíveis no WireMock:

- `GET /ceps/01001000`: retorna endereço válido.
- `GET /ceps/01310930`: retorna endereço válido.
- `GET /ceps/99999999`: retorna 404.
- `GET /ceps/00000000`: retorna 500.

## Como rodar a aplicação

Com PostgreSQL e WireMock ativos:

```bash
mvn spring-boot:run
```

A API ficará disponível em:

```text
http://localhost:8080
```

Swagger:

```text
http://localhost:8080/swagger-ui.html
```

## Endpoints

### Health

```http
GET /api/v1/health
```

Resposta:

```json
{
  "status": "UP"
}
```

### Consultar CEP

```http
GET /api/v1/ceps/{cep}
```

Exemplo:

```bash
curl http://localhost:8080/api/v1/ceps/01001000
```

Resposta:

```json
{
  "cep": "01001000",
  "logradouro": "Praça da Sé",
  "bairro": "Sé",
  "localidade": "São Paulo",
  "uf": "SP"
}
```

Regras:

- O CEP deve conter exatamente 8 dígitos numéricos.
- Consultas com sucesso são gravadas com status `SUCESSO`.
- CEP não encontrado é gravado com status `NAO_ENCONTRADO`.
- Erros da API externa são gravados com status `ERRO`.

### Listar histórico

```http
GET /api/v1/consultas
```

Parâmetros opcionais de paginação:

- `page`: número da página, começando em `0`.
- `size`: quantidade de itens por página.
- `sort`: campo e direção da ordenação.

Exemplo:

```bash
curl "http://localhost:8080/api/v1/consultas?page=0&size=10&sort=dataHoraConsulta,desc"
```

### Listar histórico por CEP

```http
GET /api/v1/consultas/{cep}
```

Exemplo:

```bash
curl "http://localhost:8080/api/v1/consultas/01001000?page=0&size=10&sort=dataHoraConsulta,desc"
```

## Banco de dados

Tabela criada via Flyway:

```text
consulta_cep_log
```

Campos:

- `id UUID`
- `cep VARCHAR(8)`
- `logradouro VARCHAR(255)`
- `bairro VARCHAR(255)`
- `localidade VARCHAR(255)`
- `uf VARCHAR(2)`
- `status VARCHAR(30)`
- `mensagem_erro VARCHAR(500)`
- `data_hora_consulta TIMESTAMP`

## Variáveis de ambiente

| Variável | Valor padrão |
| --- | --- |
| `SPRING_DATASOURCE_URL` | `jdbc:postgresql://localhost:${POSTGRES_PORT}/${POSTGRES_DB}` |
| `SPRING_DATASOURCE_USERNAME` | Lido de `POSTGRES_USER`, se não informado |
| `SPRING_DATASOURCE_PASSWORD` | Lido de `POSTGRES_PASSWORD`, se não informado |
| `CEP_EXTERNAL_API_BASE_URL` | `http://localhost:8089` |
| `SERVER_PORT` | `8080` |

O Docker Compose usa as variáveis do arquivo `.env`:

| Variável | Descrição |
| --- | --- |
| `POSTGRES_DB` | Nome do banco criado no container |
| `POSTGRES_USER` | Usuário local do PostgreSQL |
| `POSTGRES_PASSWORD` | Senha local do PostgreSQL |
| `POSTGRES_PORT` | Porta local do PostgreSQL |
| `WIREMOCK_PORT` | Porta local do WireMock |

## Como executar os testes

```bash
mvn test
```

Os testes unitários cobrem:

- Validação de CEP.
- Consulta com sucesso.
- CEP não encontrado.
- Erro da API externa.
- Garantia de que CEP inválido não aciona gateway externo nem persistência.

## Fluxo principal

1. Cliente chama `GET /api/v1/ceps/{cep}`.
2. Controller encaminha para `ConsultarCepUseCase`.
3. Use case valida o CEP.
4. Use case consulta `CepGateway`.
5. Implementação `WireMockCepClient` chama o WireMock.
6. Use case registra o resultado em `ConsultaCepLogGateway`.
7. Repository persiste o log em PostgreSQL.
8. Controller retorna os dados do endereço ou o erro tratado.
