import java.util.Scanner;

public class Funcionario {

    public static Scanner entrada = new Scanner(System.in);

    public static String lerString(String mensagem){
        String frase;

        System.out.print(mensagem);
        frase = entrada.nextLine();

        return frase;
    }

    public static boolean lerboolean(String mensagem){
        boolean decisao;

        System.out.print(mensagem);
        decisao = entrada.nextBoolean();

        return decisao;
    }
    
    public static void main(String[] args){
        
        //variaveis
        String nome;
        boolean situacao;

        //entrada
        nome = lerString("Digite o nome do funcionario: ");

        situacao = lerboolean("Digite a situação (true ou false)");

        //saidas
        System.out.println("Funcionario: " + nome);
        
        if (situacao) {
            System.out.println("Situação: ativo");
        } else {
            System.out.println("Situação: inativo");
        }

        entrada.close();

    }
}
