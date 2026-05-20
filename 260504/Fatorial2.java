import java.util.Scanner;

public class Fatorial2 {

    public static Scanner entrada = new Scanner(System.in);

    public static double lerReal(String mensagem){
        double valor;
        System.out.print(mensagem);
        valor = entrada.nextDouble();
        return valor;
    }

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static void main(String[] args) {
        int i, acumulador;

        i = 1;
        acumulador = 1;
        i = lerInteiro("Digite 1 numero: ");

        while(i >= 1){
            acumulador = acumulador * i;
            i = i - 1;
        }
        System.out.println(acumulador);
    }
}