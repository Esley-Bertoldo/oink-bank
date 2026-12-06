# Oink Bank — Sistema Bancário Web

O **Oink Bank** é um projeto acadêmico de Ciência da Computação que reúne uma aplicação web progressiva (PWA), uma API REST e um site institucional. O projeto simula operações bancárias básicas em ambiente demonstrativo, aplicando conceitos de desenvolvimento frontend e backend, arquitetura em camadas, persistência de dados e integração entre sistemas.

> **Aviso:** o Oink Bank foi desenvolvido exclusivamente para fins acadêmicos e de aprendizado. Não possui integração com o Sistema Financeiro Nacional nem com a infraestrutura oficial do Pix e não realiza movimentações financeiras reais. Utilize somente dados fictícios; não informe dados pessoais, senhas ou valores reais.

---

## Acessos do projeto

| Recurso | Endereço |
|---|---|
| Aplicação demonstrativa (PWA) | [oiink.netlify.app](https://oiink.netlify.app) |
| Site institucional | [oinkbank.netlify.app](https://oinkbank.netlify.app) |
| API REST | [banking-system-4pwt.onrender.com](https://banking-system-4pwt.onrender.com) |
| Documentação da API (Swagger) | [Abrir Swagger UI](https://banking-system-4pwt.onrender.com/swagger-ui/index.html) |
| Repositório | [github.com/Esley-Bertoldo/oink-bank](https://github.com/Esley-Bertoldo/oink-bank) |
| Documentação do Backend | [Backend/README.md](Backend/README.md) |
| Documentação do Frontend | [Frontend/README.md](Frontend/README.md) |
| Documentação do site institucional | [Oink_Page/README.md](Oink_Page/README.md) |
| Critérios de acessibilidade do site | [Oink_Page/ACESSIBILIDADE.md](Oink_Page/ACESSIBILIDADE.md) |

## Visão geral da solução

O repositório está organizado em três módulos complementares, com responsabilidades e implantações independentes:

### 1. Aplicação demonstrativa — PWA

É a interface bancária utilizada pelo cliente. Foi desenvolvida com HTML5, CSS3 e JavaScript puro, possui layout mobile-first e recursos de instalação como Progressive Web App. Quando configurada para usar a API real, comunica-se com o backend por requisições HTTP e dados JSON. Também possui um modo simulado no navegador para demonstração da interface sem depender da API.

**Acesso:** [oiink.netlify.app](https://oiink.netlify.app)

### 2. API REST — Backend

Desenvolvida em Java 25 com Spring Boot, concentra as regras de negócio, recebe e valida requisições, gerencia clientes e contas, processa transferências e realiza a persistência dos dados. Sua organização utiliza camadas como Controller, Service e Repository/JPA.

**Acesso:** [API no Render](https://banking-system-4pwt.onrender.com) · [Swagger UI](https://banking-system-4pwt.onrender.com/swagger-ui/index.html)

### 3. Site institucional

É a página pública de apresentação do Oink Bank. Foi desenvolvido separadamente em HTML, CSS e JavaScript, possui conteúdo informativo, layout responsivo e recursos de acessibilidade. É um site estático e independente: não realiza cadastro, login, operações bancárias nem integração com a API.

O site contém seis páginas dedicadas:

- **Início:** apresentação do Oink Bank e direcionamento para os demais conteúdos.
- **Funcionalidades:** visão geral dos recursos do sistema.
- **Demonstração:** apresentação visual de telas do aplicativo.
- **Como funciona:** explicação dos fluxos e etapas de utilização.
- **Tecnologia:** apresentação das tecnologias e da organização técnica.
- **Sobre:** informações gerais sobre o projeto.

**Acesso:** [oinkbank.netlify.app](https://oinkbank.netlify.app)

---

## Funcionalidades da aplicação bancária

### Recursos integrados à API

- Cadastro de cliente com criação automática do usuário de acesso e de uma conta bancária.
- Login por CPF e senha.
- Consulta dos dados da conta, incluindo saldo, número, agência e situação.
- Consulta do extrato de transferências enviadas e recebidas.
- Histórico de movimentações com filtros por período e tipo aplicados no frontend.
- Transferências entre contas do próprio sistema, identificadas pelo CPF do destinatário.
- Confirmação de transferências por PIN transacional numérico de quatro dígitos.
- Desativação da conta quando ela está ativa e possui saldo zerado.
- Reativação da conta dentro do prazo de sete dias após a desativação.
- Validação de dados e tratamento de erros no frontend e no backend.

### Recursos demonstrativos ou ainda não integrados

| Recurso | Situação |
|---|---|
| Cartão virtual | Simulação visual; não realiza operações financeiras. |
| Saque e depósito | Simulação; não altera o saldo da conta. |
| Cofrinho | Tela visual, sem funcionalidade financeira integrada. |
| Recuperação de senha | Tela identificada como “Em breve”; não há fluxo funcional integrado à API. |
| Demais páginas futuras | Conteúdo visual ou informativo, sem operação implementada na API. |

> A interface utiliza o nome “Pix” para a área de transferência, mas a operação implementada é uma transferência interna entre contas do próprio Oink Bank, identificadas pelo CPF. Não existe integração com o Pix real.

---

## Fluxos principais

Os diagramas a seguir representam o funcionamento geral da solução. O site institucional é independente do fluxo transacional da aplicação bancária.

### 1. Organização dos três módulos

```mermaid
flowchart TD
    USER[Pessoa visitante ou cliente]
    USER --> SITE[Site institucional\nHTML + CSS + JavaScript]
    USER --> PWA[Aplicação bancária\nPWA]
    PWA --> API[API REST\nJava + Spring Boot]
    API --> CTRL[Controller]
    CTRL --> SERVICE[Service\nRegras de negócio]
    SERVICE --> REPO[Repository / JPA]
    REPO --> DB[(Banco de dados)]
```

O site institucional apresenta o projeto e direciona o visitante para a aplicação demonstrativa. Já as operações bancárias da PWA passam pelo backend quando o modo de API real está habilitado.

### 2. Fluxo de cadastro e acesso

```mermaid
flowchart TD
    START[Abrir a aplicação] --> CHOICE{Já possui cadastro?}
    CHOICE -->|Não| FORM[Preencher formulário de cadastro]
    FORM --> REGISTER[POST /clients/register]
    REGISTER --> CREATE[API cria cliente, usuário e conta]
    CREATE --> ACCESS[Aplicação apresenta a área inicial]
    CHOICE -->|Sim| LOGIN[Informar CPF e senha]
    LOGIN --> AUTH[POST /auth/login]
    AUTH --> VALID{Credenciais válidas?}
    VALID -->|Sim| ACCESS
    VALID -->|Não| ERROR[Frontend apresenta mensagem de erro]
    ERROR --> LOGIN
    ACCESS --> CONSULT[Consultar saldo, dados da conta e extrato]
```

### 3. Fluxo de transferência

```mermaid
flowchart TD
    START[Informar CPF do destinatário e valor] --> VALIDATE[Frontend valida os dados]
    VALIDATE --> REQUEST[Enviar POST /transfers]
    REQUEST --> PIN{PIN já cadastrado?}
    PIN -->|Não| CREATE_PIN[API retorna PIN_NOT_REGISTERED\nFrontend solicita criação do PIN]
    CREATE_PIN --> RESEND[Reenviar transferência com PIN]
    PIN -->|Sim| ENTER_PIN[Usuário informa o PIN existente]
    ENTER_PIN --> SEND_PIN[Enviar transferência com PIN]
    RESEND --> RULES[API valida as regras da operação]
    SEND_PIN --> RULES
    RULES --> APPROVED{Operação aprovada?}
    APPROVED -->|Sim| PROCESS[Atualizar saldos e registrar transferência]
    PROCESS --> SUCCESS[API retorna HTTP 201 Created]
    SUCCESS --> REFRESH[Frontend consulta novamente conta e extrato]
    APPROVED -->|Não| ERROR[API retorna erro estruturado]
    ERROR --> MESSAGE[Frontend apresenta mensagem correspondente]
```

O primeiro cadastro do PIN ocorre durante a primeira tentativa de transferência: a API informa `PIN_NOT_REGISTERED`, o frontend solicita a criação do PIN e envia novamente a operação. O retorno de sucesso é HTTP `201 Created`, sem corpo JSON; por isso, o frontend consulta novamente os dados da conta e o extrato.

---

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

---

## Tecnologias utilizadas

### PWA — Frontend bancário

| Tecnologia | Aplicação no projeto |
|---|---|
| HTML5 | Estrutura das páginas e formulários. |
| CSS3 | Estilização, layout responsivo e componentes visuais. |
| JavaScript (ES Modules) | Lógica das telas, validações e integração com a API, sem framework. |
| Fetch API | Requisições HTTP e comunicação em JSON. |
| Web App Manifest | Configuração de instalação do PWA. |
| Service Worker | Cache dos arquivos da interface para permitir a abertura das telas sem conexão; as chamadas à API não são armazenadas. |
| `localStorage` | Armazenamento local de informações utilizadas pela interface e pelo modo simulado. |
| Netlify | Hospedagem do frontend. |

### Backend — API REST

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

### Site institucional

| Tecnologia | Aplicação no projeto |
|---|---|
| HTML | Estrutura semântica das seis páginas institucionais. |
| CSS | Estilização e adaptação do layout a diferentes tamanhos de tela. |
| JavaScript | Interações e recursos de navegação do site. |
| Netlify | Hospedagem independente do site institucional. |

---

## Estrutura do repositório

O repositório mantém os três módulos separados na raiz. Cada um possui uma finalidade própria e documentação específica.

```text
oink-bank/
├── Backend/
│   └── README.md
│
├── Frontend/
│   └── README.md
│
├── Oink_Page/
│   ├── index.html
│   ├── funcionalidades.html
│   ├── demonstracao.html
│   ├── como-funciona.html
│   ├── tecnologia.html
│   ├── sobre.html
│   ├── CSS/
│   │   └── style.css
│   ├── JavaScript/
│   │   └── script.js
│   ├── IMG/
│   ├── ACESSIBILIDADE.md
│   └── README.md
│
├── .gitignore
└── README.md
```

**Observação:** a árvore acima destaca os arquivos e diretórios principais descritos na documentação do projeto. Os módulos Backend e Frontend possuem estruturas internas próprias, detalhadas em seus respectivos READMEs.

### Arquitetura do backend

O backend utiliza arquitetura em camadas para separar o recebimento das requisições, as regras de negócio e o acesso aos dados.

| Camada | Responsabilidade |
|---|---|
| Controller | Recebe requisições HTTP, aciona os serviços e retorna respostas. |
| DTO + Validation | Define e valida os dados de entrada e saída da API. |
| Service | Executa regras de negócio e coordena as operações. |
| Repository / JPA | Realiza operações de acesso e persistência de dados. |

### Organização do frontend PWA

A aplicação foi construída sem frameworks JavaScript. As páginas HTML são acompanhadas por scripts específicos e módulos compartilhados. A comunicação com o backend fica centralizada em `js/api.js`, enquanto `js/mock.js` oferece o modo simulado.

### Organização do site institucional

O diretório `Oink_Page/` mantém os arquivos do site separados da aplicação bancária. Essa separação permite publicar e atualizar o site institucional sem alterar a implantação da PWA ou da API.

---

## Integração entre frontend e backend

As principais rotas consumidas pela PWA são:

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

---

## Como executar localmente

### Pré-requisitos

- Git.
- JDK 25 para executar o backend.
- Maven ou o Maven Wrapper incluído no backend.
- Visual Studio Code.
- Extensão Live Server no VS Code para executar os frontends.
- Para utilizar os perfis `dev` ou `prod`, banco MySQL e configurações de conexão correspondentes. O perfil `test` utiliza H2 em memória.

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

```powershell
mvnw.cmd spring-boot:run -Dspring-boot.run.profiles=test
```

Com a aplicação iniciada, a documentação local da API estará disponível em `http://localhost:8080/swagger-ui/index.html`.

Para utilizar outro perfil, configure o banco de dados e as propriedades correspondentes. Em produção, as credenciais devem ser fornecidas por variáveis de ambiente, como `DB_URL`, `DB_USERNAME` e `DB_PASSWORD`, e nunca publicadas no repositório.

### 3. Executar a aplicação PWA

Em outro terminal, a partir da raiz do repositório:

```bash
cd Frontend
```

Abra a pasta `Frontend` no Visual Studio Code e clique em **Go Live** na extensão Live Server. A aplicação deverá abrir em `http://localhost:5173`.

Para executar a interface sem depender da API:

1. Abra `Frontend/js/config.js`.
2. Altere `USAR_API_REAL` para `false`.
3. Salve o arquivo e recarregue a aplicação.

O frontend passará a utilizar `js/mock.js`, que simula as rotas, regras e códigos de erro da API e mantém os dados no armazenamento local do navegador.

> **CORS:** para executar o frontend localmente com a API, utilize a origem `http://localhost:5173`, liberada na configuração documentada do backend. Abrir o frontend por outra porta ou por `127.0.0.1` pode fazer o navegador bloquear as requisições.

### 4. Executar o site institucional

O site institucional é independente da PWA e não precisa da API para funcionar.

1. Abra a pasta `Oink_Page` no Visual Studio Code.
2. Execute o arquivo `index.html` com a extensão Live Server.
3. Navegue pelas páginas institucionais pelo menu do próprio site.

Como o site é estático, não é necessário iniciar o backend para visualizar suas páginas.

---

## PWA e funcionamento sem conexão

A aplicação bancária possui `manifest.webmanifest` e `sw.js`, permitindo sua instalação em dispositivos compatíveis quando acessada por HTTPS. O Service Worker utiliza uma estratégia de rede primeiro para os arquivos da interface e mantém uma cópia local para que as telas possam ser abertas sem conexão.

As requisições à API não são armazenadas em cache. Portanto, a disponibilidade offline da interface não significa que consultas de saldo ou transferências possam ser realizadas sem conexão com o backend.

---

## Acessibilidade do site institucional

O site institucional foi desenvolvido com foco em acessibilidade e adaptação a diferentes tamanhos de tela. O documento `Oink_Page/ACESSIBILIDADE.md` reúne os critérios considerados e as medidas implementadas, tendo como referência critérios da WCAG 2.2.

Entre os recursos documentados estão:

- HTML semântico.
- Foco visual para elementos navegáveis.
- Link para saltar diretamente ao conteúdo principal.
- Navegação por teclado.
- Menu mobile com recursos de acessibilidade.
- Textos alternativos para imagens.
- Layout responsivo.
- Comunicação clara de que o ambiente é demonstrativo e utiliza dados fictícios.

---

## Implantação

| Módulo | Plataforma | Endereço |
|---|---|---|
| Aplicação PWA | Netlify | [oiink.netlify.app](https://oiink.netlify.app) |
| Site institucional | Netlify | [oinkbank.netlify.app](https://oinkbank.netlify.app) |
| Backend / API | Render | [banking-system-4pwt.onrender.com](https://banking-system-4pwt.onrender.com) |
| Documentação da API | Swagger UI | [Abrir documentação](https://banking-system-4pwt.onrender.com/swagger-ui/index.html) |

A PWA e o site institucional são publicados separadamente no Netlify. O backend permanece hospedado no Render. A API pode levar mais tempo para responder à primeira requisição após um período de inatividade, conforme o comportamento do plano de hospedagem utilizado.

---

## Equipe e responsabilidades

| Integrante | Área | Responsabilidades e contribuições |
|---|---|---|
| Alonso Albuquerque (Chris) | Documentação e slides | Produção da documentação em HTML e criação e organização dos slides de apresentação. |
| Erick Rafael (Rafael) | Documentação e organização | Organização da documentação do projeto, especificação de requisitos, registro de decisões técnicas, acompanhamento das atividades e revisão geral. |
| Esley Bertoldo | Backend | Desenvolvimento do backend, implementação de regras de negócio, serviços, repositórios, persistência e integração com o banco de dados. |
| Guilherme | Backend | Desenvolvimento do backend, implementação de regras de negócio, serviços, repositórios, persistência e integração com o banco de dados. |
| Gabriel | Frontend | Desenvolvimento das telas de entrada, cadastro, recuperação de senha, início/dashboard, saldo e extrato, além da integração centralizada com a API. |
| Adrian | Frontend | Desenvolvimento das telas de transferência, histórico de transações, desativação e reativação da conta. |

Para conhecer detalhes de implementação e responsabilidades técnicas de cada módulo, consulte os READMEs do [Backend](Backend/README.md), [Frontend](Frontend/README.md) e [site institucional](Oink_Page/README.md).

---

## Limitações e melhorias futuras

O Oink Bank é uma aplicação acadêmica e não está preparado para uso bancário real. Entre as limitações técnicas registradas na documentação estão:

- Ausência de autenticação baseada em token, como JWT, e de controle individual de acesso por identidade autenticada.
- Senhas e PIN transacional sem hash na implementação documentada.
- Necessidade de ampliar a cobertura de testes unitários e de integração do backend.
- Possibilidade de evolução em monitoramento, logging, confiabilidade e auditoria.
- Integração a considerar: saldo inicial de novas contas, data de desativação e alguns dados cadastrais que não são retornados pela API em determinadas consultas.

Os recursos demonstrativos da interface não devem ser confundidos com operações efetivamente integradas ao backend. Utilize exclusivamente dados fictícios ao experimentar o sistema.

---

## Documentação dos módulos

Este README apresenta a visão geral do projeto integrado. Para detalhes específicos de implementação, instalação, estrutura do código e funcionamento de cada parte, consulte:

- [Backend — API REST](Backend/README.md)
- [Frontend — Aplicação PWA](Frontend/README.md)
- [Site institucional](Oink_Page/README.md)
- [Documento de acessibilidade do site](Oink_Page/ACESSIBILIDADE.md)

---

## Finalidade acadêmica

O Oink Bank foi desenvolvido como projeto acadêmico para aplicar conceitos de desenvolvimento frontend e backend, arquitetura em camadas, APIs REST, persistência de dados, integração entre sistemas, regras de negócio, desenvolvimento de aplicações web progressivas e construção de um site institucional acessível.
