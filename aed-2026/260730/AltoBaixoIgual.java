import java.util.Scanner;

public class AltoBaixoIgual{

    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static double lerDouble(String mensagem){
        double valor;
        System.out.print(mensagem);
        valor = entrada.nextDouble();
        return valor;
    }

    public static void main(String args[]){
        int[] valores;
        valores = new int[5];
        double[] valores2;
        valores2 = new double[5];
        int i;
        int ContadorAlunosMaior = 0;
        int ContadorAlunosMenor = 0;

        for(i = 0; i<valores.length; i++){
            valores[i] = lerInteiro("Digite o aluno: ");
            valores2[i] = lerDouble("Digite a altura: ");
        }

        double maior = valores2[0];
        double menor = valores2[0];
        int alunoMaior = valores[0];
        int alunoMenor = valores[0];

        for(i = 0; i<valores2.length; i++){
            if(valores2[i] > maior){
                maior = valores2[i];
                alunoMaior = valores[i];
            }
            if(valores2[i] < menor){
                menor = valores2[i];
                alunoMenor = valores[i];
            }
        }

        for(i = 0; i<valores.length; i++){
            if(maior == valores2[i]){
                ContadorAlunosMaior++;
            }
            if(menor == valores2[i]){
                ContadorAlunosMenor++;
            }
        }

        if(ContadorAlunosMenor > 1){
            System.out.println(ContadorAlunosMenor + " alunos empatam com a menor altura, de " + menor + "m. São eles:");
            for(i = 0; i<valores.length; i++){
                if(menor == valores2[i]){
                    System.out.println("- aluno " + valores[i]);
                }
            }
        }else{
            System.out.println("O aluno " + alunoMenor + " é o mais baixo da turma, com " + menor + "m de altura.");
        }

        if(ContadorAlunosMaior > 1){
            System.out.println(ContadorAlunosMaior + " alunos empatam com a maior altura, de " + maior + "m. São eles:");
            for(i = 0; i<valores.length; i++){
                if(maior == valores2[i]){
                    System.out.println("- aluno " + valores[i]);
                }
            }
        }else{
            System.out.println("O aluno " + alunoMaior + " é o mais alto da turma, com " + maior + "m de altura.");
        }

    }
}