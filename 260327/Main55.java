//função para identificar o teclado
import java.util.Scanner;

public class Main55{

    public static Scanner teclado = new Scanner(System.in);

    //void variavel vazia
    public static int lerInteiro(){
        int valor;
        System.out.println("Digite um valor inteiro:");
        valor = teclado.nextInt(); //programa espera digitar algo
        return valor;
    }

    public static void main(String[] args){

        //Variaveis
        // NUMERO INTEIRO 4 BYTES
        int numero, numero_quadrado;

        //real double 8 bytes
        double numero_decimal;

        //logico 1 byte
        boolean logico;

        //Sring
        String mensagem;

        //char 2 bytes
        char letra;

        //Entrada
        numero = lerInteiro();
        numero_decimal = 2.22;
        logico = true;
        mensagem = "Mensagem teste";
        letra = 'c';

        //Processamento
        numero_quadrado = numero * numero;

        //Saida
        System.out.println(numero_quadrado);
        System.out.println(numero_decimal);
        System.out.println(logico);
        System.out.println(mensagem);
        System.out.println(letra);
    }
}