import java.util.Scanner;

public class ProdutoEscalar{

    public static Scanner entrada = new Scanner(System.in);

    public static double lerInteiro(String mensagem){
        double valor;
        System.out.print(mensagem);
        valor = entrada.nextDouble();
        return valor;
    }

    public static void main(String args[]){
        double[] valores;
        valores = new double[5];
        double[] valores2;
        valores2 = new double[5];
        int i;
        double soma = 0;

        for(i = 0; i<valores.length; i++){
            valores[i] = lerInteiro("Digite o valor: ");
        }

        for(i = 0; i<valores2.length; i++){
            valores2[i] = lerInteiro("Digite o valor: ");
        }

        for(i = 0; i<valores2.length; i++){
            soma = soma + (valores[i] * valores2[i]);
        }

        System.out.println(soma);

    }
}