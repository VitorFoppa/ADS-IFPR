public class Questao03 {
    static int resultado = 0;

    public static int dobro(int v) {
        v = v * 2;
        return v;
    }

    public static void acumula(int x, int y) {
        resultado = resultado + x + y;
    }

    public static int troca(int a, int b) {
        int temp = a;
        a = b;
        b = temp;
        return a + b;
    }

    public static void main(String[] args) {
        int a = 5, b = 3;
        int d = dobro(a);
        System.out.println("d = " + d);
        System.out.println("a = " + a);
        acumula(d, b);
        System.out.println("resultado = " + resultado);
        acumula(a, b);
        System.out.println("resultado = " + resultado);
        int r = troca(a, b);
        System.out.println("r = " + r);
        System.out.println("a = " + a + ", b = " + b);
    }
}

/*
a) Preencha a tabela de rastreamento abaixo, acompanhando o valor das variáveis a cada instrução relevante
do main . Use "—" quando a variável não existir no escopo indicado.

Instrução executada     a (local)    b (local)    d (local)     resultado (estática)
int a = 5, b = 3;          5            3             -                0
int d = dobro(a);          5            3             10               0
acumula(d, b);             5            3             10               13
acumula(a, b);             5            3             10               21
int r = troca(a, b);       5            3             10               21


b) O método dobro modifica a variável v internamente (linha v = v * 2 ). Após o retorno de dobro(a) , o
valor de a no main foi alterado? Justifique com base no mecanismo de passagem de parâmetros adotado em
Java.
R: Não ela continua com o mesmo valor inicial, é passado outra variavel.


c) O método troca tenta permutar os valores de a e b . Após a chamada troca(a, b) no main , os valores
de a e b no main foram de fato trocados? Explique por que a troca não se propaga para o método
chamador.
R: Não. ele printa outras variaveis locais, mantendo as originais no mesmo valor.

d) Qual é a saída completa produzida pelo programa? Mostre o valor de cada expressão impressa.
R:
d = 10
a = 5
resultado = 13
resultado = 21
r = 8
a = 5, b = 3

*/
