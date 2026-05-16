import java.util.Scanner;

public class Conceito {
    
    public static Scanner entrada = new Scanner(System.in);

    public static String lerString(String mensagem){
        String frase;

        System.out.print(mensagem);
        frase = entrada.nextLine();

        return frase;
    }

    public static Double lerDouble(String mensagem){
        Double numero;

        System.out.print(mensagem);
        numero = entrada.nextDouble();
        entrada.nextLine(); // LIMPA O BUFFER

        return numero;
    }

    public static void main(String[] args) {
        
        //variaveis
        String nome;
        Double nota;
        String conceito;

        //entradas
        nome = lerString("Digite o nome do aluno: ");

        nota = lerDouble("Digite a nota do aluno: ");

        conceito = lerString("Digite o conceito do aluno: ");

        //Saidas
        System.out.println("Aluno: " + nome);
        System.out.println("Nota: " + nota);
        System.out.println("Conceito: " + conceito);

        entrada.close();
    }
}
