function somarTudo(...numeros) {
    let soma = 0;

    for (let i = 0; i < numeros.length; i++) {
        soma += numeros[i];
    }

    return soma;
}

console.log(somarTudo(5, 10, 15)); 