import java.util.Scanner;

public class Numero {

    public static Scanner entrada = new Scanner(System.in);

    public static double lerReal(String mensagem){
        double valor_real;

        System.out.print(mensagem);
        valor_real = entrada.nextDouble();

        return valor_real;
    }

    public static void main(String[] args){

        Double valor_real;

        valor_real = lerReal("Digite o numero: ");

        System.out.printf("%.2f%n", valor_real);

        entrada.close();
    }
}
