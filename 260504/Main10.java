import java.util.Scanner;

public class Main10 {

    public static Scanner entrada = new Scanner(System.in);

    public static double lerInteiro(String mensagem){
        double valor;
        System.out.print(mensagem);
        valor = entrada.nextDouble();
        return valor;
    }

    public static void main(String[] args) {
        
        double i;
        double numero_digitado;
        double aprovados;
        double reprovados;
        double soma_notas;
        double media_turma;

        i = 0;
        aprovados = 0;
        reprovados = 0;
        soma_notas = 0;

        while( i < 10){
            numero_digitado = lerInteiro("Nota: ");
            soma_notas = soma_notas + numero_digitado;

            if(numero_digitado >= 7){
                aprovados = aprovados + 1;
            }else{
                reprovados = reprovados + 1;
            }
            i = i + 1;
        }
        media_turma = soma_notas / 10;

        System.out.println(aprovados + " alunos aprovados");
        System.out.println(reprovados + " alunos reprovados");
        System.out.println(media_turma + " Media da turma");
    }
}
