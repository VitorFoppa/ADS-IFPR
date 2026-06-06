import java.util.Scanner;

public class SequenciaNumeros {
    
    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static void main(String[] args) {

        int n = 1;
        int m = 1;

        while (m > 0 || n > 0) {

            m = lerInteiro("");
            n = lerInteiro("");

            if(m <= 0 || n <=0){
                break;
            }

            int inicio, fim;

            if (m < n) {
                inicio = m;
                fim = n;
            } else {
                inicio = n;
                fim = m;
            }

            int soma = 0;

            for (int i = inicio; i <= fim; i++) {
                System.out.print(i + " ");
                soma += i;
            }

            System.out.println("Sum=" + soma);
        }
    }
}
