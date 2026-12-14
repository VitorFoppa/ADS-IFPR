import java.util.Scanner;

public class Questao01 {
    static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String msg) {
        System.out.print(msg);
        return entrada.nextInt();
    }

    public static void main(String[] args) {
        int n = lerInteiro("Digite um número (0 para encerrar): ");
        int soma = 0;
        int count = 0;
        int maior = n;
        while (n != 0) {
            soma += n;
            count += 1;
            if (n > maior) {
                maior = n;
            }
            n = lerInteiro("Digite um número (0 para encerrar): ");
        }
        if (count > 0) {
            System.out.println("Quantidade: " + count);
            System.out.println("Soma: " + soma);
            System.out.println("Maior: " + maior);
            System.out.printf("Média: %.2f%n", (double) soma / count);
        } else {
            System.out.println("Nenhum número foi digitado.");
        }
    }
}

/*
Considere a seguinte sequência de entrada: 4 , 7 , 2 , 9 , 3 , 0 .

a) Preencha a tabela de rastreamento abaixo, acompanhando o estado das variáveis ao término de cada
iteração do laço:

Iteração                                 n lido      soma      count        maior
Antes do laço (1ª leitura)               4             0         0            4
1ª                                       7             4         1            4
2ª                                       2             11        2            7
3ª                                       9             13        3            7
4ª                                       3             21        4            9
5ª (encerra)                             0             —         —            —


b) O valor lido antes do laço ( n = 4 ) é utilizado para inicializar maior . Explique por que essa estratégia é
adequada. O que poderia ocorrer se maior fosse inicializado com 0 antes da primeira leitura?
R: Sim é adequada, pois ele é o maior numero lido ate o momento. No caso dessa questão não faria diferença pois ela so aceita numeros inteiros positivos.


c) O laço a seguir tem como objetivo calcular a soma dos números ímpares de 1 a 19. Identifique o erro
existente e reescreva o trecho corrigido:
Erro identificado:
Correção:
// Resposta:
int soma = 0;
for (int i = 1; i <= 19; i++) {
    soma += i;
}
System.out.println(soma)

R: Ele não faz a diferenciação de pares e impares para somar.
int soma = 0;
for (int i = 1; i <= 19; i=i+2) {
    soma += i;
}
System.out.println(soma)




*/