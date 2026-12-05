# Oink Bank — Site institucional multipáginas

Site estático e independente para apresentar o projeto acadêmico Oink Bank. Não possui cadastro, login, formulários bancários ou integração com a API.

## Estrutura

```text
Oink-Bank-Site/
├── index.html
├── funcionalidades.html
├── demonstracao.html
├── como-funciona.html
├── tecnologia.html
├── sobre.html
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

## Como visualizar

Abra `index.html` no navegador ou inicie um servidor estático na pasta raiz:

```bash
python -m http.server 8000
```

Depois visite `http://localhost:8000`.

## Links externos

- Sistema demonstrativo: https://oiink.netlify.app/
- Repositório GitHub: https://github.com/Esley-Bertoldo/oink-bank

## Escopo e transparência

O site é apenas institucional e visual. Seus botões externos direcionam ao sistema publicado ou ao repositório. Nenhum formulário, sessão de usuário, operação financeira ou conexão com a API foi criada nesta versão.

O Oink Bank é um projeto acadêmico. Não possui integração com o Sistema Financeiro Nacional ou com o Pix oficial e não movimenta dinheiro real. A área chamada “Pix” no aplicativo representa transferências internas entre contas do próprio Oink Bank. Utilize dados fictícios.

## Acessibilidade

Consulte `ACESSIBILIDADE.md` para o mapeamento dos critérios WCAG 2.2 solicitados e as medidas implementadas. O projeto foi construído com HTML semântico, foco visível, link para saltar ao conteúdo, navegação por teclado, menu mobile acessível, textos alternativos e layout adaptável.
