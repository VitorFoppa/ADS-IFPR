function contarVogais(palavra) {
    let quantidade = 0;
    let vogais = "aeiou";

    for (let i = 0; i < palavra.length; i++) {
        if (vogais.includes(palavra[i])) {
            quantidade++;
        }
    }

    return quantidade;
}

console.log(contarVogais("banana"));