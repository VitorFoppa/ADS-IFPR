import java.util.Scanner;

public class Presenca {
    
    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static void main(String[] args) {
        int aulas, presenca;
        double frequencia;

        aulas = lerInteiro("Digite o numero de aulas: ");
        presenca = lerInteiro("Digite a frequencia do aluno: ");

        frequencia = (presenca*100) / aulas;

        if(frequencia >= 75){
            System.out.println("Aluno aprovado");
        }else {
            System.out.println("Reprovado por faltas");
        }
        entrada.close();
    }
}
