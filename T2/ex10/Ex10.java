import java.util.Scanner;

public class Ex10 {

    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiroNaoNegativo(String mensagem) {
        int valor;

        do {
            System.out.print(mensagem);
            valor = entrada.nextInt();
        } while (valor < 0);

        return valor;
    }

    public static void main(String[] args) {

        int i = lerInteiroNaoNegativo("Digite um número: ");

        while (true) { //looping infinito

            int x = i;
            int soma = 0;
            int divisor = 1;

            while (divisor < x) { //teste de divisores menores

                if (x % divisor == 0) {
                    soma = soma + divisor; //acumulador de divisão
                }

                divisor++;
            }

            if (x == soma) {
                System.out.println(x); //teste de numero perfeito
                break;
            }

            i++;
        }
    }
}