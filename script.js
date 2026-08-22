const inputTexto = document.querySelector('#input-texto');
const selectPrioridade = document.querySelector('#select-prioridade');
const inputBotao = document.querySelector('#btn-adicionar'); // ← nome da variável
const listaLembretes = document.querySelector('#lista-lembretes');
const msgErro = document.querySelector('#msg-erro');

const PRIORIDADE_PADRAO = 'baixa';
const CHAVE_STORAGE = 'lembretes_app';

function getLembretes() {
    const dados = localStorage.getItem(CHAVE_STORAGE);
    return dados ? JSON.parse(dados) : [];
}

function salvarLembretes(lembretes) {
    localStorage.setItem(CHAVE_STORAGE, JSON.stringify(lembretes));
}

function gerarId() {
    return Date.now() + Math.random().toString(36).substr(2, 9);
}

function adicionarAoStorage(texto, prioridade) {
    const lembretes = getLembretes();
    const novo = {
        id: gerarId(),
        texto,
        prioridade,
        concluido: false
    };
    lembretes.push(novo);
    salvarLembretes(lembretes);
    return novo;
}

function removerLembrete(id) {
    const lembretes = getLembretes().filter(l => l.id !== id);
    salvarLembretes(lembretes);
}

function atualizarStatus(id, concluido) {
    const lembretes = getLembretes().map(l => {
        if (l.id === id) return { ...l, concluido };
        return l;
    });
    salvarLembretes(lembretes);
}

function adicionarLembrete() {
    const texto = inputTexto.value.trim();
    const prioridade = selectPrioridade.value;

    if (texto === '') {
        msgErro.textContent = 'Por favor, digite a descrição do lembrete!';
        inputTexto.focus();
        return;
    }

    msgErro.textContent = '';

    const lembrete = adicionarAoStorage(texto, prioridade);
    const novoCard = criarCardLembrete(lembrete);
    listaLembretes.appendChild(novoCard);

    inputTexto.value = '';
    selectPrioridade.value = PRIORIDADE_PADRAO;
    inputTexto.focus();
}
const lixeira = document.querySelector('#lixeira');


function enviarParaLixeira(card, aoConcluir) {
    if (card.classList.contains('saindo')) return; // evita clique duplo

    const origem = card.getBoundingClientRect();
    const destino = lixeira.getBoundingClientRect();

    const dx = (destino.left + destino.width / 2) - (origem.left + origem.width / 2);
    const dy = (destino.top + destino.height / 2) - (origem.top + origem.height / 2);
    const rot = (Math.random() * 30 - 15).toFixed(1); // gira entre -15° e 15°

    card.style.setProperty('--dx', `${dx}px`);
    card.style.setProperty('--dy', `${dy}px`);
    card.style.setProperty('--rot', `${rot}deg`);
    card.classList.add('saindo');

    card.addEventListener('transitionend', () => {
        lixeira.classList.add('recebendo');
        lixeira.addEventListener('animationend', () => {
            lixeira.classList.remove('recebendo');
        }, { once: true });

        aoConcluir();
    }, { once: true });
}

function criarCardLembrete(lembrete) {
    const { id, texto, prioridade, concluido } = lembrete;

    const card = document.createElement('div');
    card.classList.add('card-item', prioridade);
    if (concluido) card.classList.add('concluido');
    card.dataset.id = id;

    const infoWrapper = document.createElement('div');

    const paragrafo = document.createElement('p');
    const strong = document.createElement('strong');
    strong.textContent = texto;
    paragrafo.appendChild(strong);

    const pequeno = document.createElement('small');
    pequeno.textContent = `Prioridade: ${prioridade.toUpperCase()}`;

    infoWrapper.append(paragrafo, pequeno);

    const btnDeletar = document.createElement('button');
    btnDeletar.type = 'button';
    btnDeletar.classList.add('btn-deletar');
    btnDeletar.textContent = 'Excluir';
    btnDeletar.setAttribute('aria-label', `Excluir lembrete: ${texto}`);

    btnDeletar.addEventListener('click', (event) => {
    event.stopPropagation();
    enviarParaLixeira(card, () => {
        removerLembrete(id);
        card.remove();
    });
});

    card.addEventListener('click', () => {
        const estaConcluido = card.classList.toggle('concluido');
        atualizarStatus(id, estaConcluido);
    });

    card.append(infoWrapper, btnDeletar);

    return card;
}

function carregarLembretes() {
    const lembretes = getLembretes();
    lembretes.forEach(lembrete => {
        const card = criarCardLembrete(lembrete);
        listaLembretes.appendChild(card);
    });
}

const btnTema = document.querySelector('#btn-tema');
const CHAVE_TEMA = 'tema_escuro';

function carregarTema() {
    const temaSalvo = localStorage.getItem(CHAVE_TEMA);
    if (temaSalvo === 'true') {
        document.body.classList.add('tema-escuro');
        btnTema.textContent = '☀️';
    }
}

function alternarTema() {
    const estaEscuro = document.body.classList.toggle('tema-escuro');
    localStorage.setItem(CHAVE_TEMA, estaEscuro);
    btnTema.textContent = estaEscuro ? '☀️' : '🌙';
}

const inputPesquisa = document.querySelector('#input-pesquisa');

function filtrarLembretes() {
    const termo = inputPesquisa.value.trim().toLowerCase();
    const cards = document.querySelectorAll('.card-item');

    cards.forEach(card => {
        const texto = card.querySelector('strong').textContent.toLowerCase();
        const prioridade = card.querySelector('small').textContent.toLowerCase();
        const corresponde = texto.includes(termo) || prioridade.includes(termo);

        if (corresponde) {
            card.classList.remove('oculto');
            // Só destaca se o usuário está realmente digitando algo
            if (termo !== '') {
                card.classList.add('destacado');
            } else {
                card.classList.remove('destacado');
            }
        } else {
            card.classList.add('oculto');
            card.classList.remove('destacado');
        }
    });
}



// Escuta enquanto digita (filtro em tempo real)
inputPesquisa.addEventListener('input', filtrarLembretes);

document.addEventListener('DOMContentLoaded', () => {
    carregarTema();
    carregarLembretes();
    
    inputBotao.addEventListener('click', adicionarLembrete);
    btnTema.addEventListener('click', alternarTema);
    inputPesquisa.addEventListener('input', filtrarLembretes);  // ← novo
    
    inputTexto.addEventListener('keypress', (e) => {
        if (e.key === 'Enter') adicionarLembrete();
    });
});