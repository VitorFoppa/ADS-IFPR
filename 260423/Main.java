import java.util.Scanner;

public class Main {
    
    public static Scanner entrada = new Scanner(System.in);

    public static double lerDouble(String mensagem){
        double valor_inteiro;
        System.out.print(mensagem);
        valor_inteiro = entrada.nextDouble();
        return valor_inteiro;
    }

    public static char lerCaractere(String mensagem){
        char valor_caractere;
        System.out.print(mensagem);
        valor_caractere = entrada.next().charAt(0);
        return valor_caractere;
    }

    public static void main(String[] args){
        double valor_1, valor_2;
        char operador;

        valor_1 = lerDouble("Valor 1: ");
        valor_2 = lerDouble("Valor 2: ");
        operador = lerCaractere("operador: ");

        switch(operador){

            case '+':
                System.out.printf("%f + %f = %f\n", valor_1, valor_2, valor_1 + valor_2);
                break;
            case '-':
                System.out.printf("%f - %f = %f\n", valor_1, valor_2, valor_1 - valor_2);
                break;
            case '*':
                System.out.printf("%f * %f = %f\n", valor_1, valor_2, valor_1 * valor_2);
                break;
            case '/':
                System.out.printf("%f / %f = %f\n", valor_1, valor_2, valor_1 / valor_2);
                break;
            default:
                System.out.println("Operador invalido");
        }
        
        
    }
}
