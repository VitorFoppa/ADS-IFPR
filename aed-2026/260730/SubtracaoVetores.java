import java.util.Scanner;

public class SubtracaoVetores{

    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static void main(String args[]){
        int[] valores;
        valores = new int[10];
        int[] valores2;
        valores2 = new int[10];
        int[] valores3;
        valores3 = new int[10];
        int i;

        for(i = 0; i<valores.length; i++){
            valores[i] = lerInteiro("Digite o valor: ");
        }

        for(i = 0; i<valores2.length; i++){
            valores2[i] = lerInteiro("Digite o valor: ");
        }

        for(i = 0; i<valores3.length; i++){
            valores3[i] = valores[i] - valores2[i];
        }

        for(i = 0; i<valores3.length; i++){
            System.out.print(valores3[i] + " ");
        }
    }
}