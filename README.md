# Test Nvoip API

Backend REST desenvolvido em Java com Spring Boot para um teste tecnico. A API permite cadastro e login de usuarios, autenticacao com JWT, CRUD de clientes e integracao com servicos externos da Nvoip para envio de SMS e realizacao de chamadas.

O projeto foi estruturado de forma simples e objetiva, seguindo uma arquitetura em camadas com controllers, services, repositories, DTOs, models, configuracoes e tratamento global de erros.

## Funcionalidades Implementadas

- Cadastro de usuarios.
- Login de usuarios.
- Geracao de token JWT.
- Protecao de rotas privadas com Spring Security.
- Filtro JWT customizado.
- Criptografia de senha com BCrypt.
- CRUD de clientes.
- Envio de SMS para cliente via Feign Client.
- Solicitacao de chamada para cliente via Feign Client.
- Validacao de DTOs com Bean Validation.
- Tratamento global de exceptions.
- Respostas JSON padronizadas para mensagens.
- Banco em memoria H2.
- H2 Console habilitado para ambiente local.
- Configuracao por variaveis de ambiente.

## Tecnologias Utilizadas

- Java 17
- Spring Boot 4.0.6
- Spring Web MVC
- Spring Data JPA
- Spring Security
- Spring Validation
- Spring Cloud OpenFeign
- H2 Database
- JJWT
- Lombok
- Maven

## Arquitetura Utilizada

O projeto utiliza uma arquitetura em camadas:

```text
Controller -> Service -> Repository -> Model -> Database
```

Tambem utiliza DTOs para entrada e saida de dados:

```text
Request JSON -> DTO -> Service -> Model -> Repository
```

Principais responsabilidades:

- `controller`: recebe requisicoes HTTP e retorna respostas.
- `service`: concentra regras de negocio.
- `repository`: acessa o banco de dados usando Spring Data JPA.
- `database/model`: representa entidades persistidas no banco.
- `domain/dto`: representa objetos de entrada e saida da API.
- `config`: concentra configuracoes de seguranca, JWT, CORS e Feign.
- `exception`: possui exceptions customizadas.
- `handler`: possui tratamento global de erros.
- `utils`: possui utilitarios como geracao e validacao de JWT.

## Estrutura de Pastas

```text
src
└── main
    ├── java
    │   └── RestAPI
    │       └── com
    │           └── br
    │               └── TestNvoipJava
    │                   └── demo
    │                       ├── config
    │                       │   ├── ClientCall.java
    │                       │   ├── ClientSms.java
    │                       │   ├── JwtAuthenticationFilter.java
    │                       │   ├── NvoipFeignConfig.java
    │                       │   └── SecurityConfig.java
    │                       ├── controller
    │                       │   ├── CallController.java
    │                       │   ├── ClientController.java
    │                       │   ├── HealthCheck.java
    │                       │   ├── SmsController.java
    │                       │   └── UserController.java
    │                       ├── database
    │                       │   ├── model
    │                       │   │   ├── ClientModel.java
    │                       │   │   └── UserModel.java
    │                       │   └── repository
    │                       │       ├── ClientRepository.java
    │                       │       └── UserRepository.java
    │                       ├── domain
    │                       │   └── dto
    │                       ├── exception
    │                       ├── handler
    │                       ├── service
    │                       ├── utils
    │                       └── DemoApplication.java
    └── resources
        └── application.yaml
```

## Como Rodar o Projeto

### Pre-requisitos

- Java 17 ou superior
- Maven instalado

### 1. Clone o repositorio

```bash
git clone <url-do-repositorio>
cd testJava
```

### 2. Configure variaveis de ambiente

O projeto possui valores padrao para ambiente local, mas recomenda-se configurar as variaveis abaixo:

#### PowerShell

```powershell
$env:JWT_SECRET="minha-chave-jwt-com-tamanho-seguro-para-hs256"
$env:NVOIP_API_KEY="sua-chave-da-api-nvoip"
$env:APP_CORS_ALLOWED_ORIGIN="http://localhost:5173"
```

#### Linux/macOS

```bash
export JWT_SECRET="minha-chave-jwt-com-tamanho-seguro-para-hs256"
export NVOIP_API_KEY="sua-chave-da-api-nvoip"
export APP_CORS_ALLOWED_ORIGIN="http://localhost:5173"
```

### 3. Execute a aplicacao

```bash
mvn spring-boot:run
```

Por padrao, a API fica disponivel em:

```text
http://localhost:8080
```

### 4. Execute os testes

```bash
mvn test
```

## Configuracao do `application.yaml`

```yaml
spring:
  application:
    name: test-nvoip-api

  datasource:
    url: jdbc:h2:mem:testdb
    driver-class-name: org.h2.Driver
    username: sa
    password: ""

  jpa:
    hibernate:
      ddl-auto: update
    show-sql: false
    open-in-view: false

  h2:
    console:
      enabled: true
      path: /h2-console
      settings:
        web-allow-others: false

server:
  error:
    include-message: never
    include-stacktrace: never

jwt:
  secret: ${JWT_SECRET:defaultJwtSecretKeyForTestNvoipJavaBackend1234567890}
  expiration: 86400000

app:
  cors:
    allowed-origin: ${APP_CORS_ALLOWED_ORIGIN:http://localhost:5173}

nvoip:
  api:
    key: ${NVOIP_API_KEY:}
```

### Principais propriedades

| Propriedade | Descricao |
| --- | --- |
| `spring.datasource.url` | URL do banco H2 em memoria. |
| `spring.jpa.hibernate.ddl-auto` | Atualiza automaticamente as tabelas conforme as entities. |
| `spring.jpa.open-in-view` | Desabilitado para evitar acesso ao banco fora da camada de servico. |
| `spring.h2.console.path` | Caminho do console web do H2. |
| `jwt.secret` | Chave usada para assinar os tokens JWT. |
| `jwt.expiration` | Tempo de expiracao do token em milissegundos. |
| `app.cors.allowed-origin` | Origem liberada para chamadas do frontend. |
| `nvoip.api.key` | Chave de autenticacao usada na API da Nvoip. |

## Como Acessar o H2 Console

Com a aplicacao rodando, acesse:

```text
http://localhost:8080/h2-console
```

Use os dados:

| Campo | Valor |
| --- | --- |
| JDBC URL | `jdbc:h2:mem:testdb` |
| User Name | `sa` |
| Password | deixe em branco |

Observacao: o H2 Console deve ser usado apenas em ambiente local/desenvolvimento.

## Autenticacao JWT

A API utiliza JWT para proteger rotas privadas.

Fluxo:

1. Usuario se cadastra em `POST /api/auth/register`.
2. Usuario faz login em `POST /api/auth/login`.
3. API retorna um token JWT.
4. O token deve ser enviado nas proximas requisicoes no header `Authorization`.

Formato do header:

```http
Authorization: Bearer <token>
```

Rotas publicas:

- `POST /api/auth/register`
- `POST /api/auth/login`
- `GET /healthcheck`
- `/h2-console/**` para ambiente local

As demais rotas exigem token JWT valido.

## Endpoints da API

### Auth

| Metodo | Rota | Publica | Descricao |
| --- | --- | --- | --- |
| `POST` | `/api/auth/register` | Sim | Cadastra um usuario. |
| `POST` | `/api/auth/login` | Sim | Autentica um usuario e retorna o token JWT. |

### Healthcheck

| Metodo | Rota | Publica | Descricao |
| --- | --- | --- | --- |
| `GET` | `/healthcheck` | Sim | Verifica se a API esta online. |

### Clientes

| Metodo | Rota | Publica | Descricao |
| --- | --- | --- | --- |
| `POST` | `/api/clients` | Nao | Cria um cliente. |
| `GET` | `/api/clients` | Nao | Lista todos os clientes. |
| `PUT` | `/api/clients/{id}` | Nao | Atualiza um cliente. |
| `DELETE` | `/api/clients/{id}` | Nao | Remove um cliente. |

### SMS e Chamada

| Metodo | Rota | Publica | Descricao |
| --- | --- | --- | --- |
| `POST` | `/api/clients/{id}/sms` | Nao | Envia SMS para o telefone do cliente. |
| `POST` | `/api/clients/{id}/call` | Nao | Solicita chamada para o telefone do cliente. |

## Exemplos de Requests e Responses

### Cadastro de usuario

Request:

```http
POST /api/auth/register
Content-Type: application/json
```

```json
{
  "name": "Maria Silva",
  "email": "maria@email.com",
  "password": "123456"
}
```

Response `201 Created`:

```json
{
  "id": 1,
  "name": "Maria Silva",
  "email": "maria@email.com"
}
```

### Login

Request:

```http
POST /api/auth/login
Content-Type: application/json
```

```json
{
  "email": "maria@email.com",
  "password": "123456"
}
```

Response `200 OK`:

```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9...",
  "user": {
    "id": 1,
    "name": "Maria Silva",
    "email": "maria@email.com"
  }
}
```

### Healthcheck

Request:

```http
GET /healthcheck
```

Response `200 OK`:

```json
{
  "message": "API online."
}
```

### Criar cliente

Request:

```http
POST /api/clients
Content-Type: application/json
Authorization: Bearer <token>
```

```json
{
  "name": "Joao Pereira",
  "email": "joao@email.com",
  "phone": "11999999999"
}
```

Response `201 Created`:

```json
{
  "id": 1,
  "name": "Joao Pereira",
  "email": "joao@email.com",
  "phone": "11999999999"
}
```

### Listar clientes

Request:

```http
GET /api/clients
Authorization: Bearer <token>
```

Response `200 OK`:

```json
[
  {
    "id": 1,
    "name": "Joao Pereira",
    "email": "joao@email.com",
    "phone": "11999999999"
  }
]
```

### Atualizar cliente

Request:

```http
PUT /api/clients/1
Content-Type: application/json
Authorization: Bearer <token>
```

```json
{
  "name": "Joao Pereira Atualizado",
  "email": "joao.atualizado@email.com",
  "phone": "11988888888"
}
```

Response `200 OK`:

```json
{
  "id": 1,
  "name": "Joao Pereira Atualizado",
  "email": "joao.atualizado@email.com",
  "phone": "11988888888"
}
```

### Deletar cliente

Request:

```http
DELETE /api/clients/1
Authorization: Bearer <token>
```

Response `200 OK`:

```json
{
  "message": "Cliente deletado com sucesso."
}
```

### Enviar SMS

Request:

```http
POST /api/clients/1/sms
Content-Type: application/json
Authorization: Bearer <token>
```

```json
{
  "message": "Mensagem de teste"
}
```

Response `200 OK`:

```json
{
  "message": "SMS solicitado com sucesso."
}
```

### Solicitar chamada

Request:

```http
POST /api/clients/1/call
Authorization: Bearer <token>
```

Response `200 OK`:

```json
{
  "message": "Ligacao solicitada com sucesso."
}
```

## Integracao SMS e Call

A integracao com a Nvoip utiliza Spring Cloud OpenFeign.

### SMS

Arquivo:

```text
src/main/java/RestAPI/com/br/TestNvoipJava/demo/config/ClientSms.java
```

Endpoint externo:

```text
POST https://api.nvoip.com.br/v2/sms
```

Fluxo:

1. A API recebe `POST /api/clients/{id}/sms`.
2. O `SmsService` busca o cliente pelo `id`.
3. O telefone usado no envio vem do cadastro do cliente.
4. A mensagem vem do corpo da requisicao.
5. O Feign Client envia a requisicao para a Nvoip.

### Call

Arquivo:

```text
src/main/java/RestAPI/com/br/TestNvoipJava/demo/config/ClientCall.java
```

Endpoint externo:

```text
POST https://api.nvoip.com.br/v2/calls/
```

Fluxo:

1. A API recebe `POST /api/clients/{id}/call`.
2. O `CallService` busca o cliente pelo `id`.
3. O campo `caller` e definido como `40490001`.
4. O campo `called` recebe o telefone cadastrado no cliente.
5. O Feign Client envia a requisicao para a Nvoip.

A chave da Nvoip e adicionada nas requisicoes pelo `NvoipFeignConfig`, usando o parametro de query `napikey`.

## Tratamento de Erros

O projeto possui um handler global:

```text
src/main/java/RestAPI/com/br/TestNvoipJava/demo/handler/GlobalExceptionHandler.java
```

As respostas de erro seguem o formato:

```json
{
  "message": "Mensagem do erro."
}
```

Exemplos:

### Token ausente ou invalido

Response `401 Unauthorized`:

```json
{
  "message": "Token ausente ou invalido."
}
```

### Cliente nao encontrado

Response `404 Not Found`:

```json
{
  "message": "Cliente nao encontrado."
}
```

### Dados invalidos

Response `400 Bad Request`:

```json
{
  "message": "Email invalido."
}
```

### Email duplicado

Response `400 Bad Request`:

```json
{
  "message": "Email ja cadastrado."
}
```

## Validacoes

Os DTOs utilizam Bean Validation:

- `@NotBlank` para campos obrigatorios.
- `@Email` para emails validos.
- `@Size` para limites de tamanho.
- `@Pattern` para telefone numerico entre 10 e 13 digitos.

Exemplo de telefone aceito:

```text
11999999999
```

## Observacoes Finais

- O front-end deste projeto foi fornecido como parte do desafio técnico e utilizado exclusivamente para integração e testes.
- O projeto foi mantido simples, sem refresh token, OAuth2 ou arquitetura enterprise.
- As senhas sao armazenadas com BCrypt.
- As rotas privadas exigem JWT.
- O banco H2 e em memoria, portanto os dados sao perdidos ao reiniciar a aplicacao.
- A chave JWT e a chave da Nvoip devem ser configuradas por variaveis de ambiente em um ambiente real.
- O H2 Console deve ficar habilitado apenas para desenvolvimento.
- A estrutura do projeto foi organizada para facilitar leitura, avaliacao tecnica e manutencao.
