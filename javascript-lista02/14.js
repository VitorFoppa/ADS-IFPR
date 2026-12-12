function criarSaudacao(saudacaoBase) {
    return function(nome) {
        return `${saudacaoBase}, ${nome}!`;
    };
}

console.log(criarSaudacao("Bom dia")("Carlos"));
console.log(criarSaudacao("Boa tarde")("Ana"));