import java.util.Scanner;

public class Ex09 {

    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiroPositivo(String mensagem) {
        int valor;

        do {
            System.out.print(mensagem);
            valor = entrada.nextInt();
        } while (valor <= 0);

        return valor;
    }

    public static void main(String[] args) {

        int a = lerInteiroPositivo("Digite um numero: ");
        int b = lerInteiroPositivo("Digite um numero: ");

        //laço de numeros entra a e b
        while (a <= b) {

            int x = a;
            int i = 1;
            int z = 0;

            //laço para procurar numeros perfeitos
            while (i < x) {

                //regra de numeros perfeitos + acumulador
                if (x % i == 0) {
                    z += i;
                }

                i++;
            }

            //teste se o numero é perfeito
            if (x == z) {
                System.out.println(x);
            }

            a++;
        }
    }
}