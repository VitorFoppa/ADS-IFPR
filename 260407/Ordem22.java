import java.util.Scanner;

public class Ordem22 {

    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int frase;

        System.out.print(mensagem);
        frase = entrada.nextInt();

        return frase;
    }
    
    public static void main(String[] args){

        //entradas
        int primeiro;
        int segundo;

        //variaveis
        primeiro = lerInteiro("Primeiro valor: ");

        segundo = lerInteiro("Segundo valor: ");

        //saidas
        System.out.println("Primeiro valor: " + segundo);
        System.out.println("Segundo valor: " + primeiro);

        entrada.close();
    }
}
