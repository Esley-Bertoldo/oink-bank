# Oink Bank — Sistema Bancário Web

O **Oink Bank** é um projeto acadêmico full-stack que simula funcionalidades básicas de um banco digital. A solução é composta por um aplicativo web progressivo (**PWA**), desenvolvido com HTML5, CSS3 e JavaScript puro, e por uma **API REST**, desenvolvida em Java 25 com Spring Boot.

O frontend apresenta a interface utilizada pelo cliente e se comunica com a API para consultar dados e realizar operações. O backend concentra as regras de negócio, valida as requisições, gerencia clientes e contas e registra as transferências.

> **Aviso:** o Oink Bank foi desenvolvido exclusivamente para fins acadêmicos e de aprendizado. Não possui integração com o Sistema Financeiro Nacional nem com a infraestrutura oficial do Pix. Não realiza movimentações financeiras reais. Utilize somente dados fictícios; não informe dados pessoais, senhas ou valores reais.

---

## Acessos do projeto

| Recurso | Endereço |
|---|---|
| Aplicação web | [https://oiink.netlify.app](https://oiink.netlify.app) |
| API REST | [https://banking-system-4pwt.onrender.com](https://banking-system-4pwt.onrender.com) |
| Documentação Swagger | [Abrir Swagger UI](https://banking-system-4pwt.onrender.com/swagger-ui/index.html) |
| README do Backend | [Backend/README.md](./Backend/README.md) |
| README do Frontend | [Frontend/README.md](./Frontend/README.md) |

## Visão geral

O sistema está dividido em dois módulos que trabalham em conjunto:

- **Frontend:** interface mobile-first, instalável como PWA, responsável pelas telas, validações de interface, navegação e comunicação HTTP com a API.
- **Backend:** API REST responsável pelo cadastro, login, gerenciamento das contas, consultas de saldo e extrato, transferências e aplicação das regras de negócio.

A comunicação entre os módulos utiliza requisições HTTP e dados no formato JSON. No frontend, as chamadas ao servidor são centralizadas em `js/api.js`. No backend, o processamento é organizado em camadas.

## Funcionalidades

### Funcionalidades integradas à API

- Cadastro de cliente com criação automática do usuário de acesso e de uma conta bancária.
- Login por CPF e senha.
- Consulta dos dados da conta, incluindo saldo, número, agência e situação.
- Consulta do extrato de transferências enviadas e recebidas.
- Histórico de movimentações com filtros por período e tipo aplicados no frontend.
- Transferências entre contas do próprio sistema, identificadas pelo CPF do destinatário.
- Confirmação das transferências por PIN transacional numérico de quatro dígitos.
- Desativação da conta quando ela está ativa e possui saldo zerado.
- Reativação da conta dentro do prazo de sete dias após a desativação.
- Validação de dados e tratamento de erros no frontend e no backend.

### Recursos demonstrativos ou ainda não disponíveis

| Recurso | Situação |
|---|---|
| Cartão virtual | Simulação visual; não realiza operações financeiras. |
| Saque e depósito | Simulação; não altera o saldo da conta. |
| Cofrinho | Tela visual, sem funcionalidade financeira integrada. |
| Recuperação de senha | Tela identificada como “Em breve”; não há fluxo funcional integrado à API. |
| Demais páginas futuras | Conteúdo visual ou informativo, sem operação implementada na API. |

A interface utiliza o nome **Pix** para a área de transferência, mas a operação implementada é uma transferência interna entre contas do próprio Oink Bank, identificadas pelo CPF. Não existe integração com o Pix real.

## Fluxos do sistema

Os diagramas abaixo usam **Mermaid**, recurso renderizado diretamente pelo GitHub. Ao visualizar o README na página do repositório, os blocos devem aparecer como fluxogramas.

### 1. Fluxo geral da aplicação

```mermaid
flowchart TD
    U[Usuário] --> FE[Frontend Oink - PWA]
    FE --> MODE{Modo de operação}

    MODE -->|API real| API[API REST - Spring Boot]
    API --> CTRL[Controllers]
    CTRL --> SERV[Services - regras de negócio]
    SERV --> REPO[Repositories - Spring Data JPA]
    REPO --> DB[(Banco de dados)]

    DB -.->|Dados consultados ou persistidos| REPO
    REPO -.-> SERV
    SERV -.-> CTRL
    CTRL -.->|Resposta HTTP / JSON| FE

    MODE -->|Modo simulado| MOCK[js/mock.js]
    MOCK --> LOCAL[(Armazenamento local do navegador)]
    LOCAL -.->|Dados simulados| FE

    FE --> UI[Atualização das telas]
```

No **modo real**, as operações passam pela API hospedada no Render (ou por uma instância local configurada). No **modo simulado**, `js/mock.js` reproduz as rotas, regras e códigos de erro no próprio navegador, armazenando os dados localmente. Esse modo permite desenvolver e demonstrar a interface sem depender da API.

### 2. Fluxo de cadastro e login

```mermaid
flowchart TD
    START[Abrir o aplicativo] --> CHOICE{Já possui cadastro?}

    CHOICE -->|Não| FORM[Preencher formulário de cadastro]
    FORM --> REGISTER[POST /clients/register]
    REGISTER --> CREATE[API cria cliente, usuário e conta]
    CREATE --> DATA[Aplicativo recebe os dados da conta]

    CHOICE -->|Sim| LOGIN[Informar CPF e senha]
    LOGIN --> AUTH[POST /auth/login]
    AUTH --> VALID{Credenciais válidas?}
    VALID -->|Sim| ACCESS[Aplicativo apresenta a área inicial]
    VALID -->|Não| ERROR[Frontend apresenta mensagem de erro]
    ERROR --> LOGIN

    DATA --> ACCESS
    ACCESS --> CONSULT[Consultar saldo, dados da conta e extrato]
```

### 3. Fluxo de transferência

```mermaid
flowchart TD
    START[Informar CPF do destinatário e valor] --> VALIDATE[Frontend valida os dados]
    VALIDATE --> CONFIRM[Conferir e confirmar a operação]
    CONFIRM --> REQUEST[Enviar POST /transfers]
    REQUEST --> PIN{A API identificou um PIN cadastrado?}

    PIN -->|Não| NOT_REGISTERED[API retorna PIN_NOT_REGISTERED]
    NOT_REGISTERED --> CREATE_PIN[Usuário cria um PIN de 4 dígitos]
    CREATE_PIN --> RESEND[Frontend reenvia a transferência com o PIN]
    RESEND --> RULES[API valida as regras da transferência]

    PIN -->|Sim| ENTER_PIN[Usuário informa o PIN existente]
    ENTER_PIN --> SEND_PIN[Frontend envia a transferência com o PIN]
    SEND_PIN --> RULES

    RULES --> APPROVED{Operação aprovada?}
    APPROVED -->|Sim| PROCESS[API atualiza os saldos e registra a transferência]
    PROCESS --> SUCCESS[API retorna HTTP 201 - sem corpo]
    SUCCESS --> REFRESH[Frontend consulta novamente a conta e o extrato]
    REFRESH --> UPDATED[Interface apresenta os dados atualizados]

    APPROVED -->|Não| ERROR[API retorna erro estruturado]
    ERROR --> MESSAGE[Frontend apresenta a mensagem correspondente]
```

O primeiro cadastro do PIN ocorre durante a primeira tentativa de transferência: a API informa `PIN_NOT_REGISTERED`, o frontend solicita a criação do PIN e envia novamente a operação. O retorno de sucesso da transferência é HTTP `201 Created`, sem corpo JSON; por isso, o frontend consulta novamente os dados da conta e o extrato.

## Regras de negócio principais

| Regra | Comportamento |
|---|---|
| Conta por cliente | Cada cliente possui uma única conta, criada automaticamente no cadastro. |
| Valor da transferência | Mínimo de R$ 0,01 e máximo de R$ 250.000,00, com até duas casas decimais. |
| PIN transacional | PIN numérico de quatro dígitos. Na primeira transferência, o frontend trata `PIN_NOT_REGISTERED` e solicita a criação do PIN. |
| Contas envolvidas | As contas de origem e destino devem existir, ser diferentes e estar ativas. |
| Saldo | A conta de origem deve possuir saldo suficiente para a operação. |
| Transferências repetidas | São permitidas até duas transferências com o mesmo valor pela mesma conta de origem em uma janela de dois minutos; uma nova tentativa igual dentro desse período é bloqueada. |
| Desativação | Permitida somente para conta `ACTIVE` com saldo igual a zero. |
| Reativação | Permitida durante o prazo de até sete dias após a desativação. |

### Situações da conta

| Status | Comportamento |
|---|---|
| `ACTIVE` | Conta ativa, apta a realizar e receber transferências, respeitadas as demais regras. |
| `DEACTIVATED` | Conta desativada temporariamente; não pode enviar nem receber transferências e pode ser reativada dentro do prazo permitido. |
| `CLOSED` | Conta encerrada; não permite login nem reativação pelo fluxo disponível. |

## Tecnologias utilizadas

### Frontend

| Tecnologia | Aplicação no projeto |
|---|---|
| HTML5 | Estrutura das páginas e formulários. |
| CSS3 | Estilização, layout responsivo e componentes visuais. |
| JavaScript (ES Modules) | Lógica das telas, validações e integração com a API, sem framework. |
| Fetch API | Requisições HTTP e comunicação em JSON. |
| Web App Manifest | Configuração de instalação do PWA. |
| Service Worker | Armazenamento em cache dos arquivos da interface para acesso às telas sem conexão; as chamadas à API não são armazenadas. |
| `localStorage` | Armazenamento local de informações utilizadas pela interface e pelo modo simulado. |
| Live Server | Servidor local de desenvolvimento. |
| Netlify | Hospedagem do frontend. |

### Backend

| Tecnologia | Aplicação no projeto |
|---|---|
| Java 25 | Linguagem principal do backend. |
| Spring Boot | Estrutura e configuração da aplicação. |
| Spring Web MVC | Criação dos endpoints REST e tratamento das requisições HTTP. |
| Spring Data JPA | Abstração de acesso e persistência de dados. |
| Hibernate / JPA | Mapeamento objeto-relacional (ORM). |
| Maven | Gerenciamento de dependências e processo de build. |
| MySQL | Banco de dados relacional utilizado nos perfis de desenvolvimento e produção. |
| H2 Database | Banco em memória utilizado no perfil de testes. |
| Jakarta Bean Validation | Validação dos dados recebidos pela API. |
| Springdoc OpenAPI / Swagger | Documentação e exploração dos endpoints. |
| Docker | Empacotamento da aplicação em contêiner. |
| Render | Hospedagem da API. |

## Arquitetura e organização do código

### Frontend

A aplicação foi construída sem frameworks JavaScript. As páginas HTML são acompanhadas por scripts específicos e módulos compartilhados. A comunicação com o backend fica concentrada em `js/api.js`, enquanto `js/mock.js` oferece o modo simulado.

```text
Frontend/
├── páginas HTML
├── manifest.webmanifest
├── sw.js
├── css/
│   ├── base.css
│   ├── componentes.css
│   └── paginas.css
├── js/
│   ├── config.js
│   ├── api.js
│   ├── mock.js
│   ├── sessao.js
│   ├── ui.js
│   └── paginas/
└── assets/
```

### Backend

O backend utiliza arquitetura em camadas para separar o recebimento das requisições, as regras de negócio, o acesso aos dados e as configurações da aplicação.

```text
Backend/
└── src/
    ├── main/
    │   ├── java/com/banco/sistema_bancario/
    │   │   ├── controller/
    │   │   ├── service/
    │   │   ├── repository/
    │   │   ├── entities/
    │   │   ├── dto/
    │   │   ├── enums/
    │   │   ├── config/
    │   │   └── exception/
    │   └── resources/
    └── test/
```

| Camada | Responsabilidade |
|---|---|
| Controller | Recebe requisições HTTP, aciona os serviços e retorna respostas. |
| Service | Executa regras de negócio e coordena as operações. |
| Repository | Realiza operações de acesso e persistência de dados. |
| Entity | Representa os objetos do domínio mapeados para o banco. |
| DTO | Define os dados de entrada e saída da API. |
| Enum | Reúne valores enumerados utilizados pelo domínio, como os estados da conta. |
| Config | Reúne configurações da aplicação, incluindo CORS. |
| Exception | Reúne exceções próprias e tratamento centralizado de erros. |

### Modelo de domínio

O backend trabalha com quatro entidades principais:

- **Client:** dados cadastrais do cliente.
- **User:** credenciais de acesso associadas a um cliente.
- **Account:** conta bancária, saldo, número, agência e situação.
- **Transfer:** transferência entre duas contas.

No cadastro, o sistema cria automaticamente o cliente, o usuário e a conta correspondente. As relações entre cliente, usuário e conta são de um para um; uma conta pode participar de várias transferências como origem ou destino.

## Integração entre frontend e backend

O frontend utiliza a API REST publicada no Render. As principais rotas consumidas pela interface são:

| Operação | Método e rota |
|---|---|
| Cadastro | `POST /clients/register` |
| Login | `POST /auth/login` |
| Consultar conta e saldo | `GET /accounts/client/{cpf}` |
| Consultar extrato | `GET /accounts/client/{cpf}/statement` |
| Transferir entre contas | `POST /transfers` |
| Desativar conta | `PATCH /accounts/client/{cpf}/deactivate` |
| Reativar conta | `PATCH /accounts/client/{cpf}/reactivate` |

As requisições e respostas utilizam HTTP e JSON. A documentação completa dos endpoints, parâmetros, exemplos e códigos de erro está disponível no [Swagger UI](https://banking-system-4pwt.onrender.com/swagger-ui/index.html).

> **Observação sobre a sessão:** o login atual valida CPF e senha, mas não gera JWT nem cookie de sessão. O frontend mantém no aparelho os dados necessários à experiência da interface e utiliza o CPF nas chamadas subsequentes. Essa é uma limitação do projeto acadêmico, não um modelo de autenticação recomendado para sistemas reais.

## Como executar localmente

### Pré-requisitos

- Git.
- JDK 25 para executar o backend.
- Maven ou o Maven Wrapper incluído no backend.
- Visual Studio Code.
- Extensão Live Server no VS Code para executar o frontend.
- Para utilizar o perfil `dev` ou `prod`, banco MySQL e configurações de conexão correspondentes. O perfil `test` utiliza H2 em memória.

### 1. Clonar o repositório

```bash
git clone https://github.com/Esley-Bertoldo/oink-bank.git
cd oink-bank
```

### 2. Executar o backend

Em um terminal, entre na pasta do backend:

```bash
cd Backend
```

Para executar utilizando o perfil de testes com H2:

**Linux ou macOS**

```bash
./mvnw spring-boot:run -Dspring-boot.run.profiles=test
```

**Windows**

```bat
mvnw.cmd spring-boot:run -Dspring-boot.run.profiles=test
```

Para utilizar outro perfil, configure o banco de dados e as propriedades correspondentes. Em produção, as credenciais devem ser fornecidas por variáveis de ambiente, como `DB_URL`, `DB_USERNAME` e `DB_PASSWORD`, e nunca publicadas no repositório.

Com a aplicação iniciada, a documentação local da API estará disponível em:

[http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html)

### 3. Executar o frontend

Em outro terminal, a partir da raiz do repositório:

```bash
cd Frontend
```

Abra a pasta `Frontend` no Visual Studio Code e clique em **Go Live** na extensão Live Server. A aplicação deverá abrir em:

[http://localhost:5173](http://localhost:5173)

Utilize o modo de visualização de dispositivo móvel nas ferramentas de desenvolvedor do navegador para testar a interface, que foi projetada para smartphones.

> **Importante — CORS:** para executar o frontend localmente com a API, utilize a origem `http://localhost:5173`, que está liberada na configuração documentada do backend. Abrir o frontend por outra porta ou por `127.0.0.1` pode fazer o navegador bloquear as requisições.

### 4. Executar com o backend simulado

Para testar a interface sem depender da API ou de conexão com o servidor:

1. Abra `Frontend/js/config.js`.
2. Altere `USAR_API_REAL` para `false`.
3. Salve o arquivo e recarregue a aplicação.

O frontend passará a utilizar `js/mock.js`, que simula as rotas, regras e códigos de erro da API e mantém os dados no armazenamento local do navegador.

## PWA e funcionamento sem conexão

O frontend possui `manifest.webmanifest` e `sw.js`, permitindo sua instalação em dispositivos compatíveis quando acessado por HTTPS. O Service Worker utiliza uma estratégia de rede primeiro para os arquivos da interface e mantém uma cópia local para que as telas possam ser abertas sem conexão.

As requisições à API não são armazenadas em cache. Portanto, a disponibilidade offline da interface não significa que consultas de saldo ou transferências possam ser realizadas sem conexão com o backend.

## Implantação

| Módulo | Plataforma | Endereço |
|---|---|---|
| Frontend | Netlify | [oiink.netlify.app](https://oiink.netlify.app) |
| Backend / API | Render | [banking-system-4pwt.onrender.com](https://banking-system-4pwt.onrender.com) |
| Documentação da API | Swagger UI | [Abrir documentação](https://banking-system-4pwt.onrender.com/swagger-ui/index.html) |

A API hospedada no Render pode levar mais tempo para responder à primeira requisição após um período de inatividade, conforme o comportamento do plano de hospedagem documentado no projeto.

## Tratamento de erros

O backend valida os dados recebidos e as regras de negócio, utiliza exceções personalizadas e realiza o tratamento centralizado de erros. As respostas de erro seguem uma estrutura com código, mensagem e horário, permitindo ao frontend identificar o problema e apresentar mensagens mais compreensíveis ao usuário.

O frontend interpreta os códigos de erro recebidos pela API e os traduz em mensagens apresentadas na interface. A integração considera o código HTTP e o campo `code`, sem depender exclusivamente do texto de `message`.

## Equipe e responsabilidades

A divisão abaixo reúne as responsabilidades registradas no planejamento do projeto e nos READMEs dos módulos.

| Integrante | Área | Responsabilidades e contribuições |
|---|---|---|
| Erick Rafael (Rafael) | Documentação e organização | Organização da documentação do projeto, especificação de requisitos, registro de decisões técnicas, acompanhamento das atividades e revisão geral. |
| Esley Bertoldo | Backend | Desenvolvimento do backend, implementação de regras de negócio, serviços, repositórios, persistência e integração com o banco de dados. |
| Guilherme | Backend | Desenvolvimento do backend, implementação de regras de negócio, serviços, repositórios, persistência e integração com o banco de dados. |
| Gabriel | Frontend | Desenvolvimento das telas de entrada, cadastro, recuperação de senha, início/dashboard, saldo e extrato, além da integração centralizada com a API. |
| Adrian | Frontend | Desenvolvimento das telas de transferência, histórico de transações, desativação e reativação da conta. |

Para conhecer em detalhes a implementação e as responsabilidades técnicas de cada módulo, consulte os READMEs individuais: [Backend](./Backend/README.md) e [Frontend](./Frontend/README.md).

## Limitações e melhorias futuras

O Oink Bank é uma aplicação acadêmica e não está preparado para uso bancário real. Entre as limitações técnicas registradas na documentação do backend estão:

- Ausência de Spring Security e de autenticação/autorização baseada em token, como JWT.
- Ausência de controle individual de acesso aos recursos por uma identidade autenticada.
- Senhas e PIN transacional sem hash na implementação documentada.
- Necessidade de ampliar a cobertura de testes unitários e de integração do backend.
- Possibilidade de evolução em monitoramento, logging, confiabilidade e auditoria.

A documentação do frontend também registra pontos de integração a considerar, como a ausência de saldo inicial nas novas contas, a data de desativação não retornada pela API e alguns dados cadastrais que não são devolvidos no login.

**Use exclusivamente dados fictícios ao experimentar o sistema. Não reutilize senhas pessoais nem informe informações reais.**

## Documentação dos módulos

Este README apresenta a visão geral do projeto integrado. Para detalhes específicos de implementação, instalação, estrutura do código e funcionamento de cada parte, consulte:

- [Documentação do Backend](./Backend/README.md)
- [Documentação do Frontend](./Frontend/README.md)

## Finalidade acadêmica

O Oink Bank foi desenvolvido como projeto acadêmico para aplicar conceitos de desenvolvimento frontend e backend, arquitetura em camadas, APIs REST, persistência de dados, integração entre sistemas, regras de negócio e desenvolvimento de aplicações web progressivas.
