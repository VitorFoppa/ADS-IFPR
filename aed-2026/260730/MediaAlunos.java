import java.util.Scanner;

public class MediaAlunos{

    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static void main(String args[]){

        int quantidadeAlunos = lerInteiro("Digite a quantidade de alunos: ");
        int i;
        double media = 0;
        String status;

        int[] valores;
        valores = new int[quantidadeAlunos];
        double[] valores2;
        valores2 = new double[quantidadeAlunos];
        double[] valores3;
        valores3 = new double[quantidadeAlunos];
        double[] valores4;
        valores4 = new double[quantidadeAlunos];
        double[] valores5;
        valores5 = new double[quantidadeAlunos];

        for(i = 0; i<quantidadeAlunos; i++){
            valores[i] = lerInteiro("Digite o id: ");
            valores2[i] = lerInteiro("Digite a nota: ");
            valores3[i] = lerInteiro("Digite a nota: ");
            valores4[i] = lerInteiro("Digite a nota: ");
            valores5[i] = lerInteiro("Digite a nota: ");
        }

        System.out.println("id  média   status");
        System.out.println("--------------------");
        for(i = 0; i<quantidadeAlunos; i++){
            media = (valores2[i]+valores3[i]+valores4[i]+valores5[i])/4;
            if(media >= 70){
                status = "Aprovado";
            }else{
                status = "Reprovado";
            }
            System.out.println(valores[i] + "   " + media + " " + status);
        }

        
    }
}