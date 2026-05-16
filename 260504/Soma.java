import java.util.Scanner;

public class Soma {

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
        int i, numero, positivos, negativos;

        positivos = 0;
        negativos = 0;
        numero = 1;

        while( numero != 0){
            numero = lerInteiro("NUmero: ");

            if(numero > 0){
                positivos = positivos + 1;
            }
            if(numero < 0){
                negativos = negativos + 1;
            }
        }
        System.out.println(positivos + " numeros positivos");
        System.out.println(negativos + " numeros negativos");
    }
}