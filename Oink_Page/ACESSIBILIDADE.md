# Acessibilidade — Oink Bank

Este documento descreve as decisões de acessibilidade presentes no site institucional multipáginas. O objetivo é orientar o desenvolvimento segundo os critérios WCAG 2.2 indicados no requisito. A entrega do código, por si só, não equivale a uma certificação formal de conformidade.

| Critério solicitado | Implementação no projeto |
|---|---|
| Tipografia legível | Texto-base com 16 px; parágrafos principais com 16–18 px e line-height ampliado. |
| Contraste visual | Texto principal em tons escuros sobre branco/rosa muito claro; botões usam texto branco sobre rosa escuro. |
| Texto alternativo | Imagens informativas possuem `alt` descritivo; imagens decorativas usam `alt=""`. |
| Rótulos de formulário | O site não possui formulários nem campos de entrada, pois não realiza cadastro ou login. |
| Navegação por teclado | Links e botões seguem a ordem natural de Tab; foco visível; link “Pular para o conteúdo principal”; menu fecha com Escape. |
| Links e botões descritivos | Ações usam rótulos como “Acessar sistema”, “Ver telas do projeto” e “Ver código no GitHub”. |
| Hierarquia semântica | Uso de `header`, `nav`, `main`, `section`, `article`, `figure`, `figcaption` e títulos hierárquicos. |
| Layout adaptável | CSS responsivo com pontos de quebra para telas menores. |
| Mensagens de feedback | Não há operações ou formulários nesta camada institucional; portanto, não há fluxos de sucesso/erro. |
| Independência de cores | Status “integrado”, “simulação visual” e explicações são escritos em texto, além do uso de cor. |

## Cuidados adicionais

- O menu para dispositivos móveis informa seu estado em `aria-expanded` e seu controle em `aria-controls`.
- O usuário pode fechar o menu pela tecla Escape.
- O CSS respeita `prefers-reduced-motion`.
- A ordem de leitura e a hierarquia dos títulos são mantidas no HTML.
- As tabelas possuem cabeçalhos associados às colunas por `scope="col"`.
- Links externos usam `rel="noopener noreferrer"` quando abertos em nova aba.

## Validação recomendada antes da publicação

1. Testar navegação apenas com teclado, inclusive abertura/fechamento do menu.
2. Avaliar as páginas com leitor de tela (NVDA, VoiceOver ou similar).
3. Verificar contraste em ferramenta WCAG para todos os estados de foco, hover e responsividade.
4. Executar auditoria automatizada com axe DevTools ou Lighthouse.
5. Testar zoom de 200% e 400%, orientação horizontal e larguras móveis.

A conformidade WCAG 2.2 AA deve ser confirmada por auditoria manual e automatizada na versão efetivamente publicada.
