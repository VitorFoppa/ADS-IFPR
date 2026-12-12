# 🕹️ ARCADE_VERSE // Terminal_R00T

Este projeto consiste no desenvolvimento da interface da página inicial (Home) de um **Portal de Conteúdo temático sobre Subcultura Digital, Retro Gaming e Leaks Corporativos**. A aplicação foi construída utilizando **HTML5 semântico** e os recursos de estilização e responsividade do framework **Bootstrap 5**, cumprindo todos os requisitos académicos de design fluído, componentes interativos e acessibilidade.

---

## 🚀 Requisitos do Projeto Implementados

O portal foi estruturado seguindo rigorosamente os itens obrigatórios estipulados no enunciado:

1. **Barra de Navegação (Navbar):** Fixa no topo (`fixed-top`), com logótipo temático, links funcionais de navegação e uma barra de pesquisa integrada. Converte-se automaticamente num menu "hambúrguer" em resoluções mobile.
2. **Área de Destaque (Hero Section):** Secção principal de impacto (`hero-cyber-decay`) que destaca a principal notícia do ecossistema (*GTA 6*) com imagem de fundo imersiva, tipografia proeminente e botão de chamada para ação (CTA).
3. **Sistema de Grid & Layout Principal:** Organização assimétrica fluida em ambiente Desktop dividida entre a coluna de conteúdo principal (`col-lg-8`) e uma barra lateral de utilitários (`col-lg-4`).
4. **Cards de Conteúdo:** Exibição de 6 notícias detalhadas utilizando o componente `.card` do Bootstrap, cada um equipado com imagens fluidas (`.card-img-top`), metadados, resumos textuais e botões de acesso dedicados.
5. **Componente Interativo (Modal):** Implementação de modais nativos centralizados (`modal-dialog-centered`) para inscrição de operadores (Newsletter/Autenticação) e termos de uso, acionados por gatilhos na Sidebar e no Rodapé.
6. **Formulário Padrão:** Formulado dentro do ambiente modal de newsletter utilizando estritamente as classes estruturais `.form-control`, `.form-label` e `.form-check`, validando a entrada de dados do utilizador.
7. **Rodapé (Footer):** Secção escura terminal contextualizada com links utilitários, informações de direitos autorais e integração de link para redes sociais (GitHub).

---

## ⚡ Diferenciais de Engenharia Customizada (Efeitos Avançados)

Além dos requisitos básicos do framework, foram injetadas lógicas exclusivas em CSS nativo e JavaScript para elevar a fidelidade visual e a experiência do utilizador:

* **Favicon Dinâmico via Código:** Substituição de imagens externas por um vetor SVG encapsulado em string Base64 (`data:image/svg+xml`) diretamente no `<link rel="icon">`, renderizando um comando de videojogo retro na aba do navegador.
* **Barra Lateral Inteligente (`position: sticky` Responsiva):** A Sidebar acompanha o scroll do utilizador em tempo real, mas a regra de fixação foi isolada em Media Queries (`@media (min-width: 992px)`) para evitar colapsos e quebras horizontais no layout de smartphones.
* **Motor de Pesquisa Sem Bloqueios (Anti-Scroll Bug):** O algoritmo de filtragem em JavaScript Vanilla altera dinamicamente a opacidade (`opacity: 0.15`) dos cards não correspondentes em tempo real. O foco e scroll automático (`scrollIntoView`) foram desacoplados do evento de digitação e movidos exclusivamente para o *submit* do formulário, garantindo fluidez total na navegação.
* **Easter Eggs Interativos Terminais:** Cliques nos componentes de "Protocolos Ativos" e no botão de interação do rodapé (*>> INSERT COIN OR DIE <<*) disparam alertas dinâmicos customizados que geram códigos de transação criptográfica aleatórios via JS, simulando um hack à carteira virtual do utilizador.
* **Data de Log Automatizada:** O carimbo temporal de execução do sistema (`LOG_DATE`) no rodapé recolhe a data do sistema do utilizador e formata-a automaticamente em tempo real sob o padrão internacional de terminais `AAAA.MM.DD`.

---

## 🛠️ Tecnologias Utilizadas

* **HTML5** - Estruturação Semântica.
* **CSS3 Customizado** - Animações avançadas (`@keyframes`) de Glitch visual, efeitos Flicker de neon e personalização de paleta de cores root cibernética.
* **Bootstrap v5.3.3** - Framework CSS para grelha responsiva, utilitários de espaçamento, navegação fixa e componentes injetados (Modais, Cards, Badges, Lists).
* **Bootstrap Icons v1.11.3** - Biblioteca de vetores iconográficos digitais.
* **JavaScript Vanilla (ES6)** - Manipulação ativa do DOM, lógica de filtragem de dados, tratamento de submissões de formulários e injeção cronológica de alertas temporizados.

---

## 📦 Como Executar o Projeto

1. Faça o clone deste repositório ou descarregue os ficheiros locais:
   ```bash
   git clone https://github.com/VitorFoppa/AtividadeBootstrap5.git