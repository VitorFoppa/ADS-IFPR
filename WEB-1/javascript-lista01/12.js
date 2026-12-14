let nota1 = 7.5;
let nota2 = 6.0;
let nota3 = 5.5;

let media = (nota1 + nota2 + nota3) / 3;

let aprovado = media >= 6;
let recuperacao = media >= 4 && media < 6;
let reprovado = media < 4;

console.log("Média:", media);
console.log("Aprovado:", aprovado);
console.log("Recuperação:", recuperacao);
console.log("Reprovado:", reprovado);