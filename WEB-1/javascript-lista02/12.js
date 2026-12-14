function executarOperacao(a, b, operacao){
    if (operacao == "+"){
        return a + b;
    }else if (operacao == "-"){
        return a - b;
    }else if (operacao == "*"){
        return a * b;
    }
}

console.log(executarOperacao(10, 5, "+"))
console.log(executarOperacao(10, 5, "-"))
console.log(executarOperacao(10, 5, "*"))