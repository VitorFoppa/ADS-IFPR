public class Questao04 {
    public static int soma(int n) {
        if (n == 1) {
            return 1;
        }
        return n + soma(n - 1);
    }

    public static void main(String[] args) {
        System.out.println(soma(5)); // esperado: 15
        System.out.println(soma(1)); // esperado: 1
    }
}
/*
a) Identifique, no código acima:
Qual instrução representa o critério de parada (caso base)? O que ocorreria se esse critério fosse
removido?
R: n == 1. Se tornaria um loop infinito ate dar erro de memoria.

Qual instrução representa o caso recursivo? Como os valores dos parâmetros se modificam a cada
chamada?
R: n + soma(n - 1); toda vez ele soma com o numero abaixo.


b) Trace a execução de soma(5) , listando cada chamada na ordem em que é realizada e o valor retornado por
cada uma ao retornar da pilha:
R: 5 + (5-1 + (4-1 + (3-1 + (2-1 + 1)))) 1+2+3+4+5

c) Assinale V (verdadeiro) ou F (falso) para cada afirmativa abaixo:
( v) Cada chamada recursiva cria um novo registro de ativação na call stack, com suas próprias variáveis locais.
( v) Um método recursivo sem critério de parada válido pode provocar StackOverflowError em Java.
( f) Algoritmos recursivos são sempre mais eficientes do que os iterativos equivalentes.
( v) Todo algoritmo recursivo pode ser reescrito de forma iterativa.
Justifique as afirmativas que julgar falsas:
R: Muitas vezes eles são menos eficientes que interativos equivalentes.


d) Reescreva o método soma de forma iterativa, utilizando um laço for . O comportamento deve ser idêntico
ao da versão recursiva.

public static int somaIterativa(int n) {
// Resposta:for(int n=5; n>=1; n--){
    int soma=0;
    soma = soma + n;
}
}

*/