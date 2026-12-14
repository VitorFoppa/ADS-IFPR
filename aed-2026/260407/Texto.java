import java.util.Scanner;

public class Texto {

    public static Scanner entrada = new Scanner(System.in);

    public static String lerString(String mensagem){
        String frase;

        System.out.print(mensagem);
        frase = entrada.nextLine();

        return frase;
    }
    
    public static void main(String[] args) {
        
        //variaveis
        String texto1;
        String texto2;

        //entradas
        texto1 = lerString("Digite seu texto: ");

        texto2 = lerString("Digite seu outro texto: ");

        //saidas
        System.out.println(texto1);
        System.out.println("-----------------------------------------");
        System.out.println(texto2);

        entrada.close();

    }
}
