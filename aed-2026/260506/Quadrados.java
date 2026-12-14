import java.util.Scanner;

public class Quadrados {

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
        for(i=1; i<=x; i++){
            System.out.println(Math.pow(i,2));
        }
    }
}