import java.util.Scanner;

public class Divisores {

    public static Scanner entrada = new Scanner(System.in);

    public static double lerInteiro(String mensagem){
        double valor;
        System.out.print(mensagem);
        valor = entrada.nextDouble();
        return valor;
    }

    public static void main(String[] args) {
        double x;
        double i;       

        x = lerInteiro("Digite um valor: ");

        for(i=1; i<x; i=i+1){
            if(x % i == 0){
                System.out.println(i);
            }
        }
    }
}