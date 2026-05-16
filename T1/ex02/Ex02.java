import java.util.Scanner;

public class Ex02 {
    
    public static Scanner entrada = new Scanner(System.in);

    public static double lerDouble(String mensagem){
        double valor;
        System.out.print(mensagem);
        valor = entrada.nextDouble();
        return valor;
    }

    public static void main(String[] args) {
        double F, T;

        T = lerDouble("Digite a temperatura em C: ");

        F = T * 1.8 + 32;
        
        System.out.println("Fahrenheit: " + F);

        entrada.close();
    }
}
