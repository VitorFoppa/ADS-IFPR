import java.util.Scanner;

public class Caracter {
    
    public static Scanner entrada = new Scanner(System.in);

    public static String lerString(String mensagem){
        String frase;

        System.out.print(mensagem);
        frase = entrada.nextLine();

        return frase;
    }

    public static void main(String[] args) {

        String palavra;

        palavra = lerString("Digite sua letra: ");

        char letra;
        letra = palavra.charAt(0);
        System.out.println("O caractere digitado é: " + letra);

        entrada.close();
    }

}
