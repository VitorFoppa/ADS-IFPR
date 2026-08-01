function maiorEntreTres(a, b, c){
    let maior = a;
    if(maior < b){
        maior = b;
    }
    if(maior < c){
        maior = c;
    }
    return maior;
}

console.log(maiorEntreTres(1, 2, 3))
console.log(maiorEntreTres(1, 3, 2))
console.log(maiorEntreTres(3, 2, 1))