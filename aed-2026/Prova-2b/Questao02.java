/*
a) Explique, com suas palavras, o que cada operação abaixo representa no contexto de processamento de
dígitos. Utilize o número n = 4821 como exemplo para ilustrar cada caso:

para n = 4821 :
n % 10 :
n % 10 produz 1 — o dígito menos significativo;


n / 10 
n / 10 produz 482 — o número sem o dígito menos significativo.
*/
public class Questao02 {

    public static int somaDigitos(int n) {

    int soma = 0;

    while(n > 0){
        soma = soma + n%10;
        n = n/10;
    }
return soma;
}

    public static void main(String[] args) {
        System.out.println(somaDigitos(4821)); // esperado: 15
        System.out.println(somaDigitos(100)); // esperado: 1
        System.out.println(somaDigitos(7)); // esperado: 7
        System.out.println(divisivelPor10(910));
}
/*
c) Um programador propôs a seguinte modificação: em vez de somar os dígitos, o método deveria retornar
true se a soma dos dígitos de n for divisível por 10, e false caso contrário. Escreva apenas a linha de
retorno que substituiria return soma; no método implementado no item b, aproveitando o método
somaDigitos já existente:
*/

    public static boolean divisivelPor10(int n) {
    int soma = somaDigitos(n);
    return soma%10 == 0;
}

}
