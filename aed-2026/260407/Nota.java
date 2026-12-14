import java.util.Scanner;

public class Nota {
    
    public static Scanner entrada = new Scanner(System.in);

    public static String lerString(String mensagem){
        String frase;

        System.out.print(mensagem);
        frase = entrada.nextLine();

        return frase;
    }

    public static int lerInteiro(String mensagem){
        int frase;

        System.out.print(mensagem);
        frase = entrada.nextInt();

        return frase;
    }

    public static double lerDouble(String mensagem){
        double frase;

        System.out.print(mensagem);
        frase = entrada.nextDouble();

        return frase;
    }

    public static void main(String[] args){
        //variaveis
        String nome;
        int matricula;
        double nota;
        
        //entradas
        nome = lerString("Digite o nome do aluno: ");

        matricula = lerInteiro("Digite a matricula do aluno: ");

        nota = lerDouble("Digite a nota do aluno: ");

        //saida
        System.out.printf("Nome: %s%n", nome);
        System.out.printf("Matricula: %s%n", matricula);
        System.out.printf("Nota: %.1f%n", nota);

        entrada.close();
    }
}
