import java.util.Scanner;

public class Main02 {

    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor_inteiro;

        System.out.print("Digite sua idade: ");
        valor_inteiro = entrada.nextInt(); //lê um inteiro da entrada padrão

        return valor_inteiro;

    }

    public static void main(String[] args) {
        //variáveis
        int idade;
        int ano_nascimento;
        Scanner entrada = new Scanner(System.in);
        
        idade = lerInteiro("Digite sua idade");

        ano_nascimento = lerInteiro("digite sua idade");

        System.out.println("Idade: " + idade);
        System.out.println("Ano de nascimento: " + ano_nascimento);

        entrada.close();
    }
}