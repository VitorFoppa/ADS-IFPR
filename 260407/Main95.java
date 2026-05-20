import java.util.Scanner;

public class Main95 {

    public static Scanner entrada = new Scanner(System.in);

    public static String lerString(String mensagem){
        String frase;

        System.out.print(mensagem);
        frase = entrada.nextLine();

        return frase;
    }

    public static void main(String[] args){

        String nome;
        String sobrenome;

        nome = lerString("Digite seu nome: ");
        sobrenome = lerString("Digite seu sobrenome: ");

        System.out.println("Nome completo: " + nome + " " + sobrenome);

        entrada.close();
    }
}