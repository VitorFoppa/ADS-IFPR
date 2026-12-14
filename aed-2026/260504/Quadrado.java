import java.util.Scanner;

public class Quadrado {

    public static Scanner entrada = new Scanner(System.in);

    public static double lerInteiro(String mensagem){
        double valor;
        System.out.print(mensagem);
        valor = entrada.nextDouble();
        return valor;
    }

    public static void main(String[] args) {
        double i, x;

        i = 1;
        x = 0;
        x = lerInteiro("Digite um valor: ");

        while( i <= x){
            System.out.println(Math.pow(i,2));
            i = i + 1;
        }

    }
}