<div align="center">
  <img src="IMG/porquinho-icone.webp" alt="Ícone do Oink Bank" width="104">
  <h1>Oink Bank — Site Institucional</h1>
  <p><strong>Apresentação do projeto acadêmico em um site estático, responsivo e multipáginas.</strong></p>
  <p>
    <a href="https://oinkbank.netlify.app/">Site institucional</a> ·
    <a href="https://oiink.netlify.app/">Aplicação demonstrativa (PWA)</a> ·
    <a href="https://github.com/Esley-Bertoldo/oink-bank">Repositório GitHub</a>
  </p>
</div>

---

## Sobre o projeto

O `Oink_Page` é o site institucional do **Oink Bank**, um projeto acadêmico de Ciência da Computação da UNINASSAU. Seu objetivo é apresentar o sistema, explicar suas funcionalidades, mostrar telas da aplicação e documentar sua arquitetura e tecnologias.

O site foi desenvolvido com **HTML5, CSS3 e JavaScript**, sem framework ou processo de compilação. É uma aplicação estática e independente: não possui cadastro, login, formulários bancários, sessão de usuário, operações financeiras ou integração direta com a API. Quando o visitante escolhe acessar o sistema, é direcionado à aplicação PWA publicada separadamente.

> **Aviso:** o Oink Bank é um projeto acadêmico e demonstrativo. Não é uma instituição financeira, não possui integração com o Sistema Financeiro Nacional nem com o Pix oficial e não movimenta dinheiro real. Utilize somente dados fictícios e não informe CPF, senhas ou dados financeiros verdadeiros.

## Acessos

| Recurso | Endereço |
|---|---|
| Site institucional | [oinkbank.netlify.app](https://oinkbank.netlify.app/) |
| Aplicação demonstrativa (PWA) | [oiink.netlify.app](https://oiink.netlify.app/) |
| Repositório do projeto | [github.com/Esley-Bertoldo/oink-bank](https://github.com/Esley-Bertoldo/oink-bank) |

O site institucional e a aplicação PWA são publicações separadas. O primeiro apresenta e documenta o projeto; a segunda contém a interface demonstrativa do sistema bancário.

## Páginas do site

| Arquivo | Conteúdo |
|---|---|
| `index.html` | Página inicial, apresentação do Oink Bank e atalhos para as demais áreas. |
| `funcionalidades.html` | Distingue operações descritas como integradas à API dos recursos que são apenas visuais, simulados ou indisponíveis. |
| `demonstracao.html` | Exibe capturas de telas do painel e da área de transferência, com aviso de que os dados são ilustrativos. |
| `como-funciona.html` | Apresenta as etapas de cadastro, login, consulta da conta e transferência, além das principais regras de negócio. |
| `tecnologia.html` | Explica a arquitetura geral e as tecnologias utilizadas no frontend, na API e na persistência. |
| `sobre.html` | Contextualiza o projeto acadêmico, apresenta a equipe e reúne links de acesso. |

## Recursos implementados no site

- Navegação entre as seis páginas por meio de cabeçalho e rodapé compartilhados.
- Layout responsivo, adaptado a celulares, tablets e computadores.
- Menu para telas menores com estado comunicado por `aria-expanded` e relacionamento definido por `aria-controls`.
- Fechamento do menu após selecionar um link, clicar fora dele ou pressionar `Escape`.
- Link para saltar diretamente ao conteúdo principal.
- Indicação visual de foco para navegação por teclado.
- HTML semântico e textos alternativos para imagens informativas.
- Respeito à preferência do sistema por redução de movimento (`prefers-reduced-motion`).
- Atualização automática do ano exibido no rodapé.
- Links para a aplicação demonstrativa e para o repositório do GitHub.

## Tecnologias

| Tecnologia | Uso no projeto |
|---|---|
| HTML5 | Estrutura das páginas, conteúdo e elementos semânticos. |
| CSS3 | Identidade visual, componentes, responsividade e estados de foco. |
| JavaScript | Controle do menu de navegação, interações simples e atualização do ano no rodapé. |
| Netlify | Hospedagem do site institucional. |
| Git e GitHub | Versionamento e armazenamento do código-fonte. |

Não é necessário instalar dependências Node.js, executar `npm install` ou gerar uma pasta de build para visualizar este site.

## Estrutura de pastas

A partir da raiz do repositório, o módulo está organizado desta forma:

```text
Oink_Page/
├── README.md
├── index.html
├── funcionalidades.html
├── demonstracao.html
├── como-funciona.html
├── tecnologia.html
├── sobre.html
├── ACESSIBILIDADE.md
├── CSS/
│   └── style.css
├── JavaScript/
│   └── script.js
└── IMG/
    ├── porquinho.webp
    ├── porquinho-icone.webp
    ├── painel-oink.webp
    └── transferencia-oink.webp
```

**Responsabilidade dos diretórios:**

- `CSS/`: folha de estilos compartilhada pelas páginas.
- `JavaScript/`: comportamento do menu responsivo e pequenas interações comuns.
- `IMG/`: mascote, ícone e imagens utilizadas na apresentação visual.
- `ACESSIBILIDADE.md`: registro das decisões de acessibilidade, medidas implementadas e verificações recomendadas.

## Como executar localmente

### Opção 1 — Python

Abra um terminal na raiz do repositório e execute:

```bash
cd Oink_Page
python -m http.server 8000
```

No Windows, também é possível utilizar `py` caso o comando `python` não esteja disponível:

```powershell
py -m http.server 8000
```

Depois, abra no navegador:

```text
http://localhost:8000
```

Para encerrar o servidor, pressione `Ctrl + C` no terminal.

### Opção 2 — Visual Studio Code

1. Abra a pasta `Oink_Page` no Visual Studio Code.
2. Abra o arquivo `index.html`.
3. Inicie a extensão **Live Server**.
4. Acesse o endereço local exibido pela extensão.

Como o site é estático, basta servir os arquivos da pasta; não há backend para iniciar.

## Publicar separadamente no Netlify

O `Oink_Page` pode ser publicado como um site próprio, mesmo permanecendo no mesmo repositório GitHub do Backend e do Frontend PWA. Para isso, crie um novo site no Netlify e conecte-o ao repositório `Esley-Bertoldo/oink-bank`.

Configure a publicação para a branch principal (`main`) e utilize:

| Configuração | Valor |
|---|---|
| Base directory | `Oink_Page` |
| Build command | Deixar vazio |
| Publish directory | `.` |

Nesse formato, o Netlify publica os arquivos que estão dentro de `Oink_Page`. Como o site não precisa de compilação, não é necessário executar um comando de build.

**Alternativa:** também é possível manter a base directory na raiz do repositório e informar `Oink_Page` como publish directory. Não use `Oink_Page` nos dois campos ao mesmo tempo, pois o diretório de publicação é relativo à base directory.

Depois de conectar o repositório, novos commits na branch configurada podem disparar novas publicações automaticamente. Consulte a [documentação oficial de configuração de builds do Netlify](https://docs.netlify.com/build/configure-builds/overview/) para detalhes sobre os campos de diretório e publicação.

## Acessibilidade

O site inclui medidas como HTML semântico, hierarquia de títulos, textos alternativos, link para pular ao conteúdo, foco visível, navegação por teclado, controle acessível do menu mobile e layout adaptável.

O arquivo [`ACESSIBILIDADE.md`](ACESSIBILIDADE.md) registra o mapeamento dos critérios considerados, as implementações correspondentes e os testes recomendados. Essas medidas **não representam, por si só, uma certificação formal de conformidade WCAG 2.2**. A conformidade precisa ser verificada na versão publicada por meio de testes manuais e automatizados.

## Limites e transparência

- Este módulo é exclusivamente institucional e informativo.
- Não coleta nem autentica dados de usuários.
- Não envia formulários ou requisições à API bancária.
- Não consulta saldos, extratos ou contas.
- Não executa transferências, pagamentos ou qualquer movimentação financeira.
- As imagens e os dados que aparecem nas capturas de demonstração são ilustrativos.
- A área denominada “Pix” na aplicação PWA representa transferências internas entre contas do próprio Oink Bank; não é uma integração com o Pix oficial.

A distinção entre o site institucional, o PWA e a API é intencional: cada módulo possui uma finalidade própria e deve ser avaliado de acordo com o que efetivamente implementa.

## Documentação relacionada

- [README Geral do Oink Bank](../README.md)
- [Documento de acessibilidade](ACESSIBILIDADE.md)
- [Repositório do Oink Bank](https://github.com/Esley-Bertoldo/oink-bank)

---

<div align="center">
  <sub>Oink Bank · Projeto acadêmico de Ciência da Computação · UNINASSAU · 2026</sub>
</div>
