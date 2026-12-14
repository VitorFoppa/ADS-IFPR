import java.util.Scanner;

public class Reais {

    public static Scanner entrada = new Scanner(System.in);

    public static double lerDouble(String mensagem){
        double frase;

        System.out.print(mensagem);
        frase = entrada.nextDouble();

        return frase;
    }
    
public static void main(String[] args) {

    //variaveis
    Double n1;
    Double n2;
    Double n3;

    //entradas
    n1 = lerDouble("Digite o primeiro numero: ");

    n2 = lerDouble("Digite o segundo numero: ");

    n3 = lerDouble("Digite o terceiro numero: ");

    //Saidas
    System.out.printf("Valor 1: %.3f%n",n1);
    System.out.printf("Valor 2: %.3f%n",n2);
    System.out.printf("Valor 3: %.3f%n",n3);

    entrada.close();
}

}
